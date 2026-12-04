package com.jagannivas.chickenshop.branchproduct;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface BranchProductRepository extends JpaRepository<BranchProduct,Long>{
 @EntityGraph(attributePaths="product")
 List<BranchProduct> findByBranchIdAndActiveTrueAndProductActiveTrueOrderByProductNameAsc(Long branchId);
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select bp from BranchProduct bp join fetch bp.product p where bp.branch.id=:branchId and p.id=:productId and bp.active=true and p.active=true")
 Optional<BranchProduct> findLockedForSale(@Param("branchId") Long branchId,@Param("productId") Long productId);
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select bp from BranchProduct bp join fetch bp.product p where bp.branch.id=:branchId and p.id=:productId")
 Optional<BranchProduct> findLockedForAdjustment(@Param("branchId") Long branchId,@Param("productId") Long productId);
}