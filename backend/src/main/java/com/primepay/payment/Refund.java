package com.primepay.payment;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="refunds",uniqueConstraints=@UniqueConstraint(name="uq_refund_payment_idempotency",columnNames={"payment_id","idempotency_key"})) public class Refund {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="payment_id") private Payment payment;
 @Column(name="idempotency_key",nullable=false,length=100) private String idempotencyKey;@Column(name="gateway_refund_id",unique=true,length=80) private String gatewayRefundId;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal amount;@Column(nullable=false,length=240) private String reason;@Column(nullable=false,length=20) private String status;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt=Instant.now();protected Refund(){}
 public Refund(Payment p,String key,BigDecimal amount,String reason){payment=p;idempotencyKey=key;this.amount=amount;this.reason=reason;status="PENDING";}public void gatewayCreated(String id){gatewayRefundId=id;status="PENDING";}public void processed(){status="PROCESSED";}public void failed(){status="FAILED";}public UUID getId(){return id;}public Payment getPayment(){return payment;}public BigDecimal getAmount(){return amount;}public String getGatewayRefundId(){return gatewayRefundId;}public String getStatus(){return status;}public String getIdempotencyKey(){return idempotencyKey;}
}
