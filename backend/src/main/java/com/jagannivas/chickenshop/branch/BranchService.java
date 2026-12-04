package com.jagannivas.chickenshop.branch;
import com.jagannivas.chickenshop.common.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class BranchService{
 private final BranchRepository repository;
 public BranchService(BranchRepository repository){this.repository=repository;}
 public BranchResponse create(BranchRequest r){
  String code=r.code().trim().toUpperCase();
  if(repository.existsByCodeIgnoreCase(code))throw new DuplicateResourceException("Branch code already exists: "+code);
  return BranchResponse.from(repository.save(new Branch(code,r.name().trim(),r.address(),r.phone())));
 }
 @Transactional(readOnly=true) public List<BranchResponse> findAll(){return repository.findAllByOrderByNameAsc().stream().map(BranchResponse::from).toList();}
 public BranchResponse update(Long id,BranchRequest r){
  Branch b=get(id); String code=r.code().trim().toUpperCase();
  if(!b.getCode().equals(code))throw new IllegalArgumentException("Branch code cannot be changed after creation");
  b.update(r.name().trim(),r.address(),r.phone(),r.active()==null||r.active()); return BranchResponse.from(b);
 }
 public Branch get(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Branch not found: "+id));}
}