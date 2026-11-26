package com.primepay.api;
import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface ApiCredentialRepository extends JpaRepository<ApiCredential,UUID>{List<ApiCredential> findByUserIdOrderByCreatedAtDesc(UUID user);Optional<ApiCredential> findByIdAndUserId(UUID id,UUID user);}
