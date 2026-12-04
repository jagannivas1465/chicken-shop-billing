package com.jagannivas.chickenshop.branchproduct;
import com.jagannivas.chickenshop.branch.*;
import com.jagannivas.chickenshop.common.ResourceNotFoundException;
import com.jagannivas.chickenshop.inventory.*;
import com.jagannivas.chickenshop.product.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
@Service @Transactional
public class BranchCatalogService{
 private final BranchService branches; private final BranchProductRepository branchProducts;
 private final ProductRepository products; private final StockMovementRepository movements;
 public BranchCatalogService(BranchService b,BranchProductRepository bp,ProductRepository p,StockMovementRepository m){branches=b;branchProducts=bp;products=p;movements=m;}
 @Transactional(readOnly=true) public List<BranchCatalogResponse> findCatalog(Long branchId){
  branches.get(branchId);
  return branchProducts.findByBranchIdAndActiveTrueAndProductActiveTrueOrderByProductNameAsc(branchId).stream().map(BranchCatalogResponse::from).toList();
 }
 public BranchCatalogResponse upsert(Long branchId,Long productId,BranchCatalogRequest r){
  Branch branch=branches.get(branchId);
  Product product=products.findById(productId).filter(Product::isActive).orElseThrow(()->new ResourceNotFoundException("Active product not found: "+productId));
  BigDecimal delta=r.stockAdjustmentKg();
  BranchProduct bp=branchProducts.findLockedForAdjustment(branchId,productId).orElse(null);
  if(bp==null){
   if(delta.signum()<0)throw new IllegalArgumentException("Opening stock cannot be negative");
   bp=branchProducts.save(new BranchProduct(branch,product,r.pricePerKg(),delta));
   bp.setActive(r.active()==null||r.active());
   if(delta.signum()>0)movements.save(new StockMovement(bp,delta,"OPENING",null,"Opening stock"));
  }else{
   bp.updatePrice(r.pricePerKg()); bp.setActive(r.active()==null||r.active());
   if(delta.signum()!=0){bp.adjustStock(delta);movements.save(new StockMovement(bp,delta,"ADJUSTMENT",null,"Catalog stock adjustment"));}
  }
  return BranchCatalogResponse.from(bp);
 }
 public void adjustStock(Long branchId,Long productId,BigDecimal delta,String note){
  branches.get(branchId);
  if(delta==null||delta.signum()==0)throw new IllegalArgumentException("Stock change cannot be zero");
  BranchProduct bp=branchProducts.findLockedForAdjustment(branchId,productId).orElseThrow(()->new ResourceNotFoundException("Product is not configured for this branch"));
  bp.adjustStock(delta); movements.save(new StockMovement(bp,delta,"ADJUSTMENT",null,note));
 }
}