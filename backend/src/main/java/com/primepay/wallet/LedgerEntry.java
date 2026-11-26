package com.primepay.wallet;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="wallet_ledger",uniqueConstraints=@UniqueConstraint(name="uq_ledger_business_ref",columnNames={"wallet_id","reference_type","reference_id"}),indexes=@Index(name="idx_ledger_wallet_created",columnList="wallet_id,created_at"))
public class LedgerEntry {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="wallet_id") private Wallet wallet;
 @Column(nullable=false,length=8) private String direction;@Column(nullable=false,precision=19,scale=2) private BigDecimal amount;
 @Column(name="opening_balance",nullable=false,precision=19,scale=2) private BigDecimal openingBalance;@Column(name="closing_balance",nullable=false,precision=19,scale=2) private BigDecimal closingBalance;
 @Column(name="reference_type",nullable=false,length=40) private String referenceType;@Column(name="reference_id",nullable=false,length=100) private String referenceId;
 @Column(nullable=false,length=240) private String description;@Column(nullable=false,length=120) private String actor;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt=Instant.now();
 protected LedgerEntry(){}public LedgerEntry(Wallet wallet,BigDecimal delta,BigDecimal opening,String refType,String refId,String description,String actor){this.wallet=wallet;this.direction=delta.signum()>0?"CREDIT":"DEBIT";this.amount=delta.abs();this.openingBalance=opening;this.closingBalance=opening.add(delta);this.referenceType=refType;this.referenceId=refId;this.description=description;this.actor=actor;}
 public UUID getId(){return id;}public Wallet getWallet(){return wallet;}public String getDirection(){return direction;}public BigDecimal getAmount(){return amount;}public BigDecimal getOpeningBalance(){return openingBalance;}public BigDecimal getClosingBalance(){return closingBalance;}public String getReferenceType(){return referenceType;}public String getReferenceId(){return referenceId;}public String getDescription(){return description;}public Instant getCreatedAt(){return createdAt;}
}
