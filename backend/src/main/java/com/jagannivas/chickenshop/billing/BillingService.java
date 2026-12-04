package com.jagannivas.chickenshop.billing;
import com.jagannivas.chickenshop.branch.*;
import com.jagannivas.chickenshop.branchproduct.*;
import com.jagannivas.chickenshop.common.ResourceNotFoundException;
import com.jagannivas.chickenshop.inventory.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
@Service @Transactional
public class BillingService{
 private final BranchService branches; private final BranchProductRepository branchProducts;
 private final BillRepository bills; private final StockMovementRepository movements;
 public BillingService(BranchService b,BranchProductRepository bp,BillRepository bills,StockMovementRepository m){branches=b;branchProducts=bp;this.bills=bills;movements=m;}
 public BillResponse create(Long branchId,CreateBillRequest request){
  Branch branch=branches.get(branchId); if(!branch.isActive())throw new IllegalArgumentException("Branch is inactive");
  Set<Long> ids=new HashSet<>();
  for(var line:request.items())if(!ids.add(line.productId()))throw new IllegalArgumentException("A product can appear only once in a bill");
  List<CreateBillRequest.BillLineRequest> lines=request.items().stream().sorted(Comparator.comparing(CreateBillRequest.BillLineRequest::productId)).toList();
  List<BranchProduct> locked=new ArrayList<>(); List<BigDecimal> lineTotals=new ArrayList<>(); BigDecimal sub=BigDecimal.ZERO;
  for(var line:lines){
   BranchProduct bp=branchProducts.findLockedForSale(branchId,line.productId()).orElseThrow(
    ()->new ResourceNotFoundException("Product "+line.productId()+" is not active in branch "+branchId));
   if(bp.getAvailableKg().compareTo(line.weightKg())<0)throw new IllegalArgumentException("Insufficient stock for "+bp.getProduct().getName()+". Available: "+bp.getAvailableKg()+" KG");
   BigDecimal lineTotal=bp.getPricePerKg().multiply(line.weightKg()).setScale(2,RoundingMode.HALF_UP);
   sub=sub.add(lineTotal); locked.add(bp); lineTotals.add(lineTotal);
  }
  BigDecimal discount=request.discountAmount();
  if(discount.compareTo(sub)>0)throw new IllegalArgumentException("Discount cannot exceed subtotal");
  BigDecimal total=sub.subtract(discount).setScale(2,RoundingMode.HALF_UP);
  String invoice=branch.getCode()+"-"+LocalDate.now(ZoneOffset.UTC).format(DateTimeFormatter.BASIC_ISO_DATE)+"-"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
  Bill bill=new Bill(branch,invoice,sub.setScale(2,RoundingMode.HALF_UP),discount,total,request.paymentMethod());
  for(int i=0;i<locked.size();i++){
   BranchProduct bp=locked.get(i); var line=lines.get(i);
   bill.addItem(new BillItem(bp.getProduct(),line.weightKg(),bp.getPricePerKg(),lineTotals.get(i)));
   bp.adjustStock(line.weightKg().negate());
  }
  Bill saved=bills.save(bill);
  for(int i=0;i<locked.size();i++){
   BranchProduct bp=locked.get(i); var line=lines.get(i);
   movements.save(new StockMovement(bp,line.weightKg().negate(),"SALE",saved.getId(),"Sale "+invoice));
  }
  return BillResponse.from(saved);
 }
 @Transactional(readOnly=true) public List<BillResponse> findAll(Long branchId){branches.get(branchId);return bills.findByBranchIdOrderByCreatedAtDesc(branchId).stream().map(BillResponse::from).toList();}
 @Transactional(readOnly=true) public BillResponse findById(Long branchId,Long billId){
  return BillResponse.from(bills.findDetails(branchId,billId).orElseThrow(()->new ResourceNotFoundException("Bill not found: "+billId)));
 }
}