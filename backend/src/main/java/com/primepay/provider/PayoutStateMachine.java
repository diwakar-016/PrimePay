package com.primepay.provider;
import java.util.Map;import java.util.Set;
public final class PayoutStateMachine {
 private static final Map<PayoutState,Set<PayoutState>> ALLOWED=Map.of(
  PayoutState.REQUESTED,Set.of(PayoutState.PENDING_APPROVAL,PayoutState.CANCELLED),
  PayoutState.PENDING_APPROVAL,Set.of(PayoutState.APPROVED,PayoutState.CANCELLED),
  PayoutState.APPROVED,Set.of(PayoutState.SUBMITTED,PayoutState.CANCELLED),
  PayoutState.SUBMITTED,Set.of(PayoutState.PROCESSING,PayoutState.PROCESSED,PayoutState.FAILED),
  PayoutState.PROCESSING,Set.of(PayoutState.PROCESSED,PayoutState.FAILED),
  PayoutState.PROCESSED,Set.of(PayoutState.REVERSED),
  PayoutState.FAILED,Set.of(PayoutState.CANCELLED),PayoutState.REVERSED,Set.of(),PayoutState.CANCELLED,Set.of());
 private PayoutStateMachine(){}
 public static PayoutState transition(PayoutState current,PayoutState next){if(!ALLOWED.getOrDefault(current,Set.of()).contains(next))throw new IllegalStateException("Invalid payout transition: "+current+" -> "+next);return next;}
}
