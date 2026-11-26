package com.primepay.common;
import com.primepay.wallet.LedgerEntry;import java.util.*;
public record LedgerView(UUID id,String direction,java.math.BigDecimal amount,java.math.BigDecimal openingBalance,java.math.BigDecimal closingBalance,String referenceType,String referenceId,String description,java.time.Instant createdAt){public static LedgerView from(LedgerEntry e){return new LedgerView(e.getId(),e.getDirection(),e.getAmount(),e.getOpeningBalance(),e.getClosingBalance(),e.getReferenceType(),e.getReferenceId(),e.getDescription(),e.getCreatedAt());}}
