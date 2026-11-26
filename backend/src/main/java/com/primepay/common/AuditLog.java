package com.primepay.common;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity @Table(name="audit_log", indexes=@Index(name="idx_audit_created", columnList="created_at"))
public class AuditLog {
    @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
    @Column(nullable=false,length=120) private String actor;
    @Column(nullable=false,length=80) private String action;
    @Column(nullable=false,length=80) private String entityType;
    @Column(length=100) private String entityId;
    @Column(length=500) private String safeMetadata;
    @Column(nullable=false) private Instant createdAt=Instant.now();
    protected AuditLog() {}
    public AuditLog(String actor,String action,String entityType,String entityId,String safeMetadata){this.actor=actor;this.action=action;this.entityType=entityType;this.entityId=entityId;this.safeMetadata=safeMetadata;}
    public UUID getId(){return id;} public String getActor(){return actor;} public String getAction(){return action;} public String getEntityType(){return entityType;} public String getEntityId(){return entityId;} public String getSafeMetadata(){return safeMetadata;} public Instant getCreatedAt(){return createdAt;}
}
