package com.primepay.api;
import com.primepay.user.UserAccount;import jakarta.persistence.*;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="api_credentials",indexes=@Index(name="idx_api_credential_user",columnList="user_id,status")) public class ApiCredential {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id") private UserAccount user;
 @Column(nullable=false,length=100) private String name;@Column(name="key_prefix",nullable=false,length=20) private String keyPrefix;@Column(name="key_hash",nullable=false,unique=true,length=64,columnDefinition="CHAR(64)") private String keyHash;
 @Column(nullable=false,length=16) private String status="ACTIVE";@Column(name="created_at",nullable=false,updatable=false) private Instant createdAt=Instant.now();@Column(name="revoked_at") private Instant revokedAt;
 protected ApiCredential(){}public ApiCredential(UserAccount u,String name,String prefix,String hash){user=u;this.name=name;keyPrefix=prefix;keyHash=hash;}public UUID getId(){return id;}public String getName(){return name;}public String getKeyPrefix(){return keyPrefix;}public String getStatus(){return status;}public Instant getCreatedAt(){return createdAt;}public void revoke(){status="REVOKED";revokedAt=Instant.now();}
}
