package com.primepay.provider;
import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;
class PayoutStateMachineTest {
 @Test void makerCheckerAndProviderTransitionsAreExplicit(){assertEquals(PayoutState.PENDING_APPROVAL,PayoutStateMachine.transition(PayoutState.REQUESTED,PayoutState.PENDING_APPROVAL));assertEquals(PayoutState.APPROVED,PayoutStateMachine.transition(PayoutState.PENDING_APPROVAL,PayoutState.APPROVED));assertThrows(IllegalStateException.class,()->PayoutStateMachine.transition(PayoutState.REQUESTED,PayoutState.PROCESSED));assertThrows(IllegalStateException.class,()->PayoutStateMachine.transition(PayoutState.PROCESSED,PayoutState.FAILED));}
}
