package com.jagannivas.chickenshop.branch;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
@Entity @Table(name="branches", uniqueConstraints=@UniqueConstraint(name="uk_branches_code",columnNames="code"))
public class Branch {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=20) private String code;
 @Column(nullable=false,length=100) private String name;
 @Column(length=250) private String address;
 @Column(length=20) private String phone;
 @Column(nullable=false) private boolean active=true;
 @Column(nullable=false) private OffsetDateTime createdAt;
 protected Branch(){}
 public Branch(String code,String name,String address,String phone){this.code=code;this.name=name;this.address=address;this.phone=phone;}
 @PrePersist void onCreate(){createdAt=OffsetDateTime.now();}
 public void update(String name,String address,String phone,boolean active){this.name=name;this.address=address;this.phone=phone;this.active=active;}
 public Long getId(){return id;} public String getCode(){return code;} public String getName(){return name;}
 public String getAddress(){return address;} public String getPhone(){return phone;} public boolean isActive(){return active;}
 public OffsetDateTime getCreatedAt(){return createdAt;}
}