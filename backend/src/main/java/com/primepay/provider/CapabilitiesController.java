package com.primepay.provider;
import com.primepay.payment.RazorpayClient;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/public/capabilities") public class CapabilitiesController {
 private static final List<String> CATEGORIES=List.of("Credit Card","Electricity","FASTag","Water","Education","Broadband","Insurance","Landline/Postpaid","Recharge","DTH","Municipal Tax","Donation","Cable TV","Piped Gas","Loan Repayment","Subscriptions","Housing Society","Hospital & Pathology","Recurring Deposits","Clubs & Associations");
 private final RazorpayClient razorpay;public CapabilitiesController(RazorpayClient razorpay){this.razorpay=razorpay;}
 @GetMapping public Object all(){return Map.of("collection",Map.of("provider","RAZORPAY","configured",razorpay.configured(),"mode",razorpay.configured()?(razorpay.keyId().startsWith("rzp_test_")?"TEST":"LIVE_REQUIRES_GO_LIVE_REVIEW"):"PROVIDER_SETUP_REQUIRED"),"payouts",Map.of("available",false,"status","Provider setup required"),"billPayments",CATEGORIES.stream().map(name->Map.of("category",name,"available",false,"status","Provider setup required")).toList(),"qrPayments",Map.of("available",false,"status","Provider setup required"));}
}
