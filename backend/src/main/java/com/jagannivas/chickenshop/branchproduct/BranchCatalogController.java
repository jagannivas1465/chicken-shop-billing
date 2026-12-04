package com.jagannivas.chickenshop.branchproduct;
import com.jagannivas.chickenshop.inventory.InventoryAdjustmentRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/branches/{branchId}")
public class BranchCatalogController{
 private final BranchCatalogService service;
 public BranchCatalogController(BranchCatalogService service){this.service=service;}
 @GetMapping("/products") public List<BranchCatalogResponse> catalog(@PathVariable Long branchId){return service.findCatalog(branchId);}
 @PutMapping("/products/{productId}") public BranchCatalogResponse upsert(@PathVariable Long branchId,@PathVariable Long productId,@Valid @RequestBody BranchCatalogRequest r){return service.upsert(branchId,productId,r);}
 @PostMapping("/inventory/adjustments") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void adjust(@PathVariable Long branchId,@Valid @RequestBody InventoryAdjustmentRequest r){service.adjustStock(branchId,r.productId(),r.quantityChangeKg(),r.note());}
}