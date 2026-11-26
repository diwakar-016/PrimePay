package com.primepay.payment;
import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;import java.util.*;import java.math.BigDecimal;
public interface RefundRepository extends JpaRepository<Refund,UUID>{
 boolean existsByPaymentIdAndIdempotencyKey(UUID paymentId,String idempotency);
 Optional<Refund> findByGatewayRefundId(String id);
 Optional<Refund> findByPaymentIdAndIdempotencyKey(UUID paymentId,String idempotency);
 boolean existsByPaymentIdAndStatus(UUID paymentId,String status);
 @Query("select coalesce(sum(r.amount),0) from Refund r where r.payment.id=:id and r.status in :statuses")
 BigDecimal sumAmountByPaymentIdAndStatusIn(@Param("id") UUID paymentId,@Param("statuses") Collection<String> statuses);
}
