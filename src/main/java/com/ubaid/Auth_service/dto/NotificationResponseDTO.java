package com.ubaid.Auth_service.dto;
import lombok.*;

import java.security.Timestamp;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationResponseDTO {

    private Long id;

    private String notificationId;

    private Long recipientId; // or UserResponseDTO

    private String type;

    private String title;

    private String message;

    private String status;

    private String channel;

    private String referenceId;

    private Timestamp scheduledTime;

    private Timestamp sentTime;

    private Timestamp readTime;

    private Timestamp createdAt;
}
