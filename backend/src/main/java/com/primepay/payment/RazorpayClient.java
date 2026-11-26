package com.primepay.payment;
import com.fasterxml.jackson.databind.JsonNode;import org.springframework.beans.factory.annotation.Value;import org.springframework.http.client.SimpleClientHttpRequestFactory;import java.time.Duration;import org.springframework.http.MediaType;import org.springframework.stereotype.Component;import org.springframework.web.client.RestClient;import java.util.Map;
@Component public class RazorpayClient {
 private final RestClient client;private final String keyId,keySecret;
 public RazorpayClient(RestClient.Builder builder,@Value("${app.razorpay.key-id}") String keyId,@Value("${app.razorpay.key-secret}") String keySecret){this.keyId=keyId;this.keySecret=keySecret;var factory=new SimpleClientHttpRequestFactory();factory.setConnectTimeout(Duration.ofSeconds(5));factory.setReadTimeout(Duration.ofSeconds(10));this.client=builder.requestFactory(factory).baseUrl("https://api.razorpay.com/v1").defaultHeaders(h->{if(!keyId.isBlank()&&!keySecret.isBlank())h.setBasicAuth(keyId,keySecret);}).build();}
 public boolean configured(){return !keyId.isBlank()&&!keySecret.isBlank();}public String keyId(){return keyId;}
 public JsonNode createOrder(long amountPaise,String receipt){return client.post().uri("/orders").contentType(MediaType.APPLICATION_JSON).body(Map.of("amount",amountPaise,"currency","INR","receipt",receipt,"payment_capture",1)).retrieve().body(JsonNode.class);}
 public JsonNode payment(String id){return client.get().uri("/payments/{id}",id).retrieve().body(JsonNode.class);}public JsonNode orderPayments(String orderId){return client.get().uri("/orders/{id}/payments",orderId).retrieve().body(JsonNode.class);}
 public JsonNode createRefund(String paymentId,long amountPaise,String receipt,String reason){return client.post().uri("/payments/{id}/refund",paymentId).contentType(MediaType.APPLICATION_JSON).body(Map.of("amount",amountPaise,"receipt",receipt,"notes",Map.of("reason",reason))).retrieve().body(JsonNode.class);}
}
