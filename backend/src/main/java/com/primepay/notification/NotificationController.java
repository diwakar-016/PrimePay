package com.primepay.notification;
import org.springframework.data.domain.PageRequest;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/notifications") public class NotificationController {
 private final NotificationRepository notifications;public NotificationController(NotificationRepository n){notifications=n;}
 @GetMapping public Object list(Authentication auth,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="25") int size){return notifications.findByUserIdOrderByCreatedAtDesc(UUID.fromString(auth.getName()),PageRequest.of(Math.max(page,0),Math.min(100,Math.max(size,1)))).map(com.primepay.common.NotificationView::from);}
 @PostMapping("/{id}/read") public Object read(@PathVariable UUID id,Authentication auth){var n=notifications.findByIdAndUserId(id,UUID.fromString(auth.getName())).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND,"Notification not found"));n.markRead();return Map.of("id",id,"read",true);}
}
