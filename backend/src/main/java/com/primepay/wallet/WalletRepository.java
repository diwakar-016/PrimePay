package com.primepay.wallet;
import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;import jakarta.persistence.LockModeType;import java.util.*;
public interface WalletRepository extends JpaRepository<Wallet,UUID>{Optional<Wallet> findByOwnerIdAndWalletType(UUID ownerId,WalletType type);List<Wallet> findByOwnerId(UUID ownerId);@Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select w from Wallet w where w.owner.id=:owner and w.walletType=:type") Optional<Wallet> lockByOwnerAndType(@Param("owner") UUID owner,@Param("type") WalletType type);}
