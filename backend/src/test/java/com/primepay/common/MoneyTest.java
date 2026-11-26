package com.primepay.common;
import org.junit.jupiter.api.Test;import java.math.BigDecimal;import static org.junit.jupiter.api.Assertions.*;
class MoneyTest {
 @Test void convertsRupeesToPaiseExactly(){assertEquals(12345,Money.toPaise(new BigDecimal("123.45")));assertEquals(new BigDecimal("123.45"),Money.fromPaise(12345));}
 @Test void rejectsFractionsBelowPaiseAndOverflow(){assertThrows(IllegalArgumentException.class,()->Money.toPaise(new BigDecimal("1.001")));assertThrows(ArithmeticException.class,()->Money.toPaise(new BigDecimal("999999999999999999999999.00")));}
}
