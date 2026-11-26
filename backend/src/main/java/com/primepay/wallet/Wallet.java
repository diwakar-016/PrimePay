package com.primepay.wallet;
import com.primepay.user.UserAccount;import jakarta.persistence.*;import java.math.*;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="wallets",uniqueConstraints=@UniqueConstraint(name="uq_wallet_owner_type",columnNames={"owner_id","wallet_type"}))
public class Wallet {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="owner_id") private UserAccount owner;
 @Enumerated(EnumType.STRING) @Column(name="wallet_type",nullable=false,length=16) private WalletType walletType;
 @Column(nullable=false,length=3,columnDefinition="CHAR(3)") private String currency="INR";
 @Column(name="available_balance",nullable=false,precision=19,scale=2) private BigDecimal availableBalance=BigDecimal.ZERO.setScale(2);
 @Column(nullable=false,length=16) private String status="ACTIVE";@Version @Column(nullable=false) private long version;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt=Instant.now();
 protected Wallet(){}public Wallet(UserAccount owner,WalletType type){this.owner=owner;this.walletType=type;}
 public UUID getId(){return id;}public UserAccount getOwner(){return owner;}public WalletType getWalletType(){return walletType;}public String getCurrency(){return currency;}public BigDecimal getAvailableBalance(){return availableBalance;}public String getStatus(){return status;}
 public BigDecimal apply(BigDecimal delta){BigDecimal opening=availableBalance;BigDecimal closing=opening.add(delta).setScale(2,RoundingMode.UNNECESSARY);if(closing.signum()<0)throw new IllegalStateException("Insufficient wallet balance");availableBalance=closing;return opening;}
}
