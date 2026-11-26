package com.primepay.common;
import java.math.*;
public final class Money {
 private Money(){}
 public static long toPaise(BigDecimal amount){if(amount==null||amount.scale()>2)throw new IllegalArgumentException("INR amount must have at most two decimal places");return amount.movePointRight(2).longValueExact();}
 public static BigDecimal fromPaise(long paise){return BigDecimal.valueOf(paise,2);}
}
