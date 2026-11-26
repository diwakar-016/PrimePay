package com.primepay.wallet;
import org.springframework.data.domain.PageRequest;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/wallets/me") public class WalletController {
 private final WalletRepository wallets;private final LedgerRepository ledger;public WalletController(WalletRepository wallets,LedgerRepository ledger){this.wallets=wallets;this.ledger=ledger;}
 @GetMapping public List<?> balances(Authentication auth){UUID id=UUID.fromString(auth.getName());return wallets.findByOwnerId(id).stream().map(w->Map.of("walletId",w.getId(),"type",w.getWalletType(),"currency",w.getCurrency(),"balance",w.getAvailableBalance(),"status",w.getStatus())).toList();}
 @GetMapping("/ledger") public Object entries(Authentication auth,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="25") int size,@RequestParam(required=false) WalletType type){UUID id=UUID.fromString(auth.getName());var wallet=wallets.findByOwnerIdAndWalletType(id,type==null?WalletType.MAIN:type).orElseThrow();return ledger.findByWalletIdOrderByCreatedAtDesc(wallet.getId(),PageRequest.of(Math.max(0,page),Math.min(100,Math.max(1,size)))).map(com.primepay.common.LedgerView::from);}
}
