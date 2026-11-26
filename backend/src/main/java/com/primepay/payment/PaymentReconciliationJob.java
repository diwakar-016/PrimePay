package com.primepay.payment;
import com.fasterxml.jackson.databind.JsonNode;import org.slf4j.Logger;import org.slf4j.LoggerFactory;import org.springframework.scheduling.annotation.Scheduled;import org.springframework.stereotype.Component;
@Component public class PaymentReconciliationJob {
 private static final Logger log=LoggerFactory.getLogger(PaymentReconciliationJob.class);private final PaymentRepository payments;private final RazorpayClient gateway;private final PaymentService service;
 public PaymentReconciliationJob(PaymentRepository p,RazorpayClient g,PaymentService s){payments=p;gateway=g;service=s;}
 @Scheduled(fixedDelay=60000) public void reconcilePending(){if(!gateway.configured())return;for(Payment p:payments.findTop100ByStatusInOrderByCreatedAtAsc(java.util.List.of(PaymentStatus.PENDING,PaymentStatus.AUTHORIZED))){try{JsonNode result=gateway.orderPayments(p.getGatewayOrderId());JsonNode items=result==null?null:result.path("items");if(items!=null&&items.isArray())for(JsonNode detail:items)service.captureFromReconciliation(p.getGatewayOrderId(),detail);}catch(Exception ex){log.warn("Payment reconciliation deferred reference={} errorType={}",p.getInternalReference(),ex.getClass().getSimpleName());}}
 }
}
