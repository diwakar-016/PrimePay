package com.primepay.common;
import org.springframework.stereotype.Service;
@Service public class AuditService {
 private final AuditLogRepository repository;
 public AuditService(AuditLogRepository repository){this.repository=repository;}
 public void record(String actor,String action,String type,String id,String safeMetadata){repository.save(new AuditLog(actor,action,type,id,safeMetadata));}
}
