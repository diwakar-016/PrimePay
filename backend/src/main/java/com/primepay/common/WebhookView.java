package com.primepay.common;
import com.primepay.webhook.WebhookInbox;import java.util.UUID;
public record WebhookView(UUID id,String provider,String eventId,String eventType,String status,int attempts,java.time.Instant receivedAt,java.time.Instant processedAt,String lastError){public static WebhookView from(WebhookInbox e){return new WebhookView(e.getId(),e.getProvider(),e.getEventId(),e.getEventType(),e.getStatus(),e.getAttempts(),e.getReceivedAt(),e.getProcessedAt(),e.getLastError());}}
