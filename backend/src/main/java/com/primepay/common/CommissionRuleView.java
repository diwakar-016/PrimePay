package com.primepay.common;
import com.primepay.commission.CommissionRule;import java.util.UUID;import java.math.BigDecimal;
public record CommissionRuleView(UUID id,int version,String beneficiaryRole,String transactionType,String ruleType,BigDecimal value,java.time.Instant effectiveFrom,java.time.Instant effectiveTo,boolean active){public static CommissionRuleView from(CommissionRule r){return new CommissionRuleView(r.getId(),r.getVersion(),r.getBeneficiaryRole(),r.getTransactionType(),r.getRuleType(),r.getValue(),r.getEffectiveFrom(),r.getEffectiveTo(),r.isActive());}}
