package com.primepay.provider;
import java.math.BigDecimal;import java.util.List;import java.util.Map;
public interface BillPaymentProvider {
 List<Biller> discover(String category);
 BillQuote fetchBill(String billerReference,Map<String,String> customerParameters);
 Validation validate(String quoteReference);
 PaymentResult pay(String quoteReference,String idempotencyKey);
 ProviderStatus status(String providerReference);
 ReversalResult reverse(String providerReference,String reason);
 record Biller(String reference,String name,String category){}
 record BillQuote(String reference,String currency,BigDecimal amount,Map<String,String> displayFields){}
 record Validation(boolean valid,String message){}
 record PaymentResult(String providerReference,String status,BigDecimal amount,String currency){}
 record ProviderStatus(String providerReference,String status,String safeMessage){}
 record ReversalResult(String providerReference,String status){}
}
