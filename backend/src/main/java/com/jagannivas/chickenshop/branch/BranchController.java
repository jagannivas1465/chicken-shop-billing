package com.jagannivas.chickenshop.branch;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/branches")
public class BranchController{
 private final BranchService service;
 public BranchController(BranchService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public BranchResponse create(@Valid @RequestBody BranchRequest r){return service.create(r);}
 @GetMapping public List<BranchResponse> findAll(){return service.findAll();}
 @PutMapping("/{id}") public BranchResponse update(@PathVariable Long id,@Valid @RequestBody BranchRequest r){return service.update(id,r);}
}