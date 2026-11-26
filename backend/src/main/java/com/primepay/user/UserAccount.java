package com.primepay.user;
import jakarta.persistence.*;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="users")
public class UserAccount {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(name="full_name",nullable=false,length=120) private String fullName;
 @Column(nullable=false,unique=true,length=254) private String email;
 @Column(name="password_hash",nullable=false,length=100) private String passwordHash;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=24) private Role role;
 @Column(nullable=false,length=16) private String status="ACTIVE";
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="parent_id") private UserAccount parent;
 @Column(name="business_name",length=160) private String businessName;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt=Instant.now();
 @Column(name="updated_at",nullable=false) private Instant updatedAt=Instant.now();
 protected UserAccount(){}
 public UserAccount(String name,String email,String hash,Role role,UserAccount parent,String business){this.fullName=name;this.email=email.toLowerCase(java.util.Locale.ROOT).trim();this.passwordHash=hash;this.role=role;this.parent=parent;this.businessName=business;}
 @PreUpdate void updateTimestamp(){updatedAt=Instant.now();}
 public UUID getId(){return id;}public String getFullName(){return fullName;}public String getEmail(){return email;}public String getPasswordHash(){return passwordHash;}public Role getRole(){return role;}public String getStatus(){return status;}public UserAccount getParent(){return parent;}public String getBusinessName(){return businessName;}public Instant getCreatedAt(){return createdAt;}
 public void setRole(Role v){role=v;}public void setStatus(String v){status=v;}public void setFullName(String v){fullName=v;}public void setBusinessName(String v){businessName=v;}
}
