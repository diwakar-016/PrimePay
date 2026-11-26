package com.primepay.common;
import java.time.Instant;import java.util.UUID;
public record AuditView(UUID id,String actor,String action,String entityType,String entityId,String safeMetadata,Instant createdAt){public static AuditView from(AuditLog a){return new AuditView(a.getId(),a.getActor(),a.getAction(),a.getEntityType(),a.getEntityId(),a.getSafeMetadata(),a.getCreatedAt());}}
