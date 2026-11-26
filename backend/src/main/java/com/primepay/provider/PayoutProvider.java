package com.primepay.provider;
import java.math.BigDecimal;
public interface PayoutProvider {
 BeneficiaryValidation validateBeneficiary(BeneficiaryRequest beneficiary);
 PayoutResult initiate(String idempotencyKey,String beneficiaryReference,BigDecimal amount,String currency);
 PayoutStatus status(String providerReference);
 boolean verifyWebhook(byte[] rawPayload,String signature);
 PayoutResult reverse(String providerReference,String reason);
 record BeneficiaryRequest(String displayName,String accountToken,String routingCode){}
 record BeneficiaryValidation(boolean valid,String providerReference,String safeMessage){}
 record PayoutResult(String providerReference,PayoutState state,String safeMessage){}
 record PayoutStatus(String providerReference,PayoutState state,String safeMessage){}
}
