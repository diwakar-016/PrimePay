package com.primepay.webhook;
import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface WebhookRepository extends JpaRepository<WebhookInbox,UUID>{org.springframework.data.domain.Page<WebhookInbox> findAllByOrderByReceivedAtDesc(org.springframework.data.domain.Pageable p);boolean existsByProviderAndEventId(String provider,String eventId);List<WebhookInbox> findTop100ByStatusInAndAttemptsLessThanOrderByReceivedAtAsc(Collection<String> statuses,int maxAttempts);}
