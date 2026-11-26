package com.primepay.wallet;
import com.primepay.user.UserAccount;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import org.springframework.http.HttpStatus;import org.springframework.web.server.ResponseStatusException;import java.math.*;import java.util.*;
@Service public class WalletService {
 private final WalletRepository wallets;private final LedgerRepository ledger;
 public WalletService(WalletRepository wallets,LedgerRepository ledger){this.wallets=wallets;this.ledger=ledger;}
 @Transactional public void ensureWallets(UserAccount owner){for(WalletType type:WalletType.values())wallets.findByOwnerIdAndWalletType(owner.getId(),type).orElseGet(()->wallets.save(new Wallet(owner,type)));}
 @Transactional(readOnly=true) public List<Wallet> forOwner(UUID userId){return wallets.findByOwnerId(userId);}
 @Transactional public LedgerEntry post(UUID ownerId,WalletType type,BigDecimal delta,String refType,String refId,String description,String actor){
  if(delta==null||delta.signum()==0||delta.scale()>2)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Amount must be non-zero with at most two decimals");
  Wallet w=wallets.lockByOwnerAndType(ownerId,type).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Wallet not found"));
  if(!"ACTIVE".equals(w.getStatus()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Wallet is not active");
  var existing=ledger.findByWalletIdAndReferenceTypeAndReferenceId(w.getId(),refType,refId);if(existing.isPresent()){var row=existing.get();if(row.getAmount().compareTo(delta.abs())!=0||!row.getDirection().equals(delta.signum()>0?"CREDIT":"DEBIT"))throw new ResponseStatusException(HttpStatus.CONFLICT,"Business reference was already posted with a different amount");return row;}
  BigDecimal opening;try{opening=w.apply(delta);}catch(IllegalStateException ex){throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient wallet balance");}
  return ledger.save(new LedgerEntry(w,delta,opening,refType,refId,description,actor));
 }
}
