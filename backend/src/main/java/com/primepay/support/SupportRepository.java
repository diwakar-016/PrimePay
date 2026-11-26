package com.primepay.support;
import org.springframework.data.domain.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface SupportRepository extends JpaRepository<SupportTicket,UUID>{Page<SupportTicket> findByUserIdOrderByCreatedAtDesc(UUID id,Pageable p);}
