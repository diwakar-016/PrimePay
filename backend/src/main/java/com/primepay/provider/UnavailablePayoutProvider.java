package com.primepay.provider;
import org.springframework.http.HttpStatus;import org.springframework.stereotype.Component;import org.springframework.web.server.ResponseStatusException;import java.math.BigDecimal;
@Component public class UnavailablePayoutProvider implements PayoutProvider {
 private ResponseStatusException unavailable(){return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Payout provider setup required");}
 public BeneficiaryValidation validateBeneficiary(BeneficiaryRequest b){throw unavailable();}public PayoutResult initiate(String key,String beneficiary,BigDecimal amount,String currency){throw unavailable();}public PayoutStatus status(String reference){throw unavailable();}public boolean verifyWebhook(byte[] raw,String signature){return false;}public PayoutResult reverse(String reference,String reason){throw unavailable();}
}
