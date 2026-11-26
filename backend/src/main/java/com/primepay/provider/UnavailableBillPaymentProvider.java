package com.primepay.provider;
import org.springframework.http.HttpStatus;import org.springframework.stereotype.Component;import org.springframework.web.server.ResponseStatusException;import java.util.List;import java.util.Map;
@Component public class UnavailableBillPaymentProvider implements BillPaymentProvider {
 private ResponseStatusException unavailable(){return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Bill payment provider setup required");}
 public List<Biller> discover(String category){throw unavailable();}public BillQuote fetchBill(String biller,Map<String,String> customer){throw unavailable();}public Validation validate(String quote){throw unavailable();}public PaymentResult pay(String quote,String key){throw unavailable();}public ProviderStatus status(String reference){throw unavailable();}public ReversalResult reverse(String reference,String reason){throw unavailable();}
}
