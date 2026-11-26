package com.primepay.common;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/admin/audit") @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
public class AdminController {
 private final AuditLogRepository audit;
 public AdminController(AuditLogRepository audit){this.audit=audit;}
 @GetMapping public Object list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="25") int size){return audit.findAllByOrderByCreatedAtDesc(PageRequest.of(Math.max(0,page),Math.min(100,Math.max(1,size)))).map(AuditView::from);}
}
