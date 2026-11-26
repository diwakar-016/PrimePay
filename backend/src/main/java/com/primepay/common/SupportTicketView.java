package com.primepay.common;
import com.primepay.support.SupportTicket;import java.util.UUID;
public record SupportTicketView(UUID id,String subject,String message,String status,java.time.Instant createdAt){public static SupportTicketView from(SupportTicket t){return new SupportTicketView(t.getId(),t.getSubject(),t.getMessage(),t.getStatus(),t.getCreatedAt());}}
