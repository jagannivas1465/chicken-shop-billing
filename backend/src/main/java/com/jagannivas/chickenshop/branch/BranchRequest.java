package com.jagannivas.chickenshop.branch;
import jakarta.validation.constraints.*;
public record BranchRequest(@NotBlank @Size(max=20) String code,@NotBlank @Size(max=100) String name,
 @Size(max=250) String address,@Size(max=20) String phone,Boolean active) {}