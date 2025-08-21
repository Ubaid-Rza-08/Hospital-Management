package com.ubaid.Auth_service.dto;
import lombok.*;

import java.security.Timestamp;
import java.time.LocalDate;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationRequestDTO {

    private String notificationId;

    private Long recipientId;

    private String type;

    private String title;

    private String message;

    private String status;

    private String channel;

    private String referenceId;

    private Timestamp scheduledTime;

    private Timestamp sentTime;

    private Timestamp readTime;
}
