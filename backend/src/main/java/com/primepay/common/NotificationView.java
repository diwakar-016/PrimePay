package com.primepay.common;
import com.primepay.notification.Notification;import java.util.UUID;
public record NotificationView(UUID id,String title,String message,java.time.Instant readAt,java.time.Instant createdAt){public static NotificationView from(Notification n){return new NotificationView(n.getId(),n.getTitle(),n.getMessage(),n.getReadAt(),n.getCreatedAt());}}
