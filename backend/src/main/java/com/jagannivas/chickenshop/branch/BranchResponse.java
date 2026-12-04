package com.jagannivas.chickenshop.branch;
import java.time.OffsetDateTime;
public record BranchResponse(Long id,String code,String name,String address,String phone,boolean active,OffsetDateTime createdAt){
 public static BranchResponse from(Branch b){return new BranchResponse(b.getId(),b.getCode(),b.getName(),b.getAddress(),b.getPhone(),b.isActive(),b.getCreatedAt());}
}