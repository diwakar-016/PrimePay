package com.primepay.wallet;
import com.primepay.user.*;import org.junit.jupiter.api.Test;import java.math.BigDecimal;import static org.junit.jupiter.api.Assertions.*;
class WalletInvariantTest {
 @Test void creditsAndDebitsPreserveExactOpeningAndClosingBalances(){var owner=new UserAccount("A","a@example.test","hash",Role.CUSTOMER,null,null);var wallet=new Wallet(owner,WalletType.MAIN);assertEquals(new BigDecimal("0.00"),wallet.apply(new BigDecimal("125.50")));assertEquals(new BigDecimal("125.50"),wallet.getAvailableBalance());assertEquals(new BigDecimal("125.50"),wallet.apply(new BigDecimal("-25.25")));assertEquals(new BigDecimal("100.25"),wallet.getAvailableBalance());}
 @Test void walletRejectsNegativeBalance(){var owner=new UserAccount("A","a@example.test","hash",Role.CUSTOMER,null,null);var wallet=new Wallet(owner,WalletType.MAIN);assertThrows(IllegalStateException.class,()->wallet.apply(new BigDecimal("-0.01")));assertEquals(new BigDecimal("0.00"),wallet.getAvailableBalance());}
 @Test void walletRejectsImplicitRounding(){var owner=new UserAccount("A","a@example.test","hash",Role.CUSTOMER,null,null);var wallet=new Wallet(owner,WalletType.MAIN);assertThrows(ArithmeticException.class,()->wallet.apply(new BigDecimal("1.001")));}
}
