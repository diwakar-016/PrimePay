package com.primepay.notification;
import org.springframework.data.domain.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface NotificationRepository extends JpaRepository<Notification,UUID>{Page<Notification> findByUserIdOrderByCreatedAtDesc(UUID userId,Pageable p);Optional<Notification> findByIdAndUserId(UUID id,UUID user);}
