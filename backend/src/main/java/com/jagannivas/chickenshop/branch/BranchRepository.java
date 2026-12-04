package com.jagannivas.chickenshop.branch;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BranchRepository extends JpaRepository<Branch,Long>{
 boolean existsByCodeIgnoreCase(String code);
 boolean existsByCodeIgnoreCaseAndIdNot(String code,Long id);
 List<Branch> findAllByOrderByNameAsc();
}