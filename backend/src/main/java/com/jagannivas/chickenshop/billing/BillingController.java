package com.jagannivas.chickenshop.billing;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/branches/{branchId}/bills")
public class BillingController{
 private final BillingService service;
 public BillingController(BillingService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public BillResponse create(@PathVariable Long branchId,@Valid @RequestBody CreateBillRequest r){return service.create(branchId,r);}
 @GetMapping public List<BillResponse> findAll(@PathVariable Long branchId){return service.findAll(branchId);}
 @GetMapping("/{billId}") public BillResponse findById(@PathVariable Long branchId,@PathVariable Long billId){return service.findById(branchId,billId);}
}