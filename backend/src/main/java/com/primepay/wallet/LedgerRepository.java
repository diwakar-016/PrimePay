package com.primepay.wallet;
import org.springframework.data.domain.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface LedgerRepository extends JpaRepository<LedgerEntry,UUID>{Page<LedgerEntry> findByWalletIdOrderByCreatedAtDesc(UUID walletId,Pageable pageable);Optional<LedgerEntry> findByWalletIdAndReferenceTypeAndReferenceId(UUID walletId,String type,String reference);boolean existsByWalletIdAndReferenceTypeAndReferenceId(UUID walletId,String type,String reference);}
