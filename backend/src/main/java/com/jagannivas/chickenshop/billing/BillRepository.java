package com.jagannivas.chickenshop.billing;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface BillRepository extends JpaRepository<Bill,Long>{
 @EntityGraph(attributePaths={"branch","items","items.product"})
 List<Bill> findByBranchIdOrderByCreatedAtDesc(Long branchId);
 @EntityGraph(attributePaths={"branch","items","items.product"})
 @Query("select b from Bill b where b.id=:billId and b.branch.id=:branchId")
 Optional<Bill> findDetails(@Param("branchId") Long branchId,@Param("billId") Long billId);
}