package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.NotificationRequestDTO;
import com.ubaid.Auth_service.dto.NotificationResponseDTO;
import com.ubaid.Auth_service.entity.Notification;
import com.ubaid.Auth_service.entity.User;
import com.ubaid.Auth_service.repository.NotificationRepository;
import com.ubaid.Auth_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    public NotificationResponseDTO createNotification(NotificationRequestDTO requestDTO) {
        Notification notification = new Notification();
        mapToNotificationEntity(notification, requestDTO);
        notification = notificationRepository.save(notification);
        return mapToNotificationResponseDTO(notification);
    }

    public NotificationResponseDTO getNotification(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        return mapToNotificationResponseDTO(notification);
    }

    public NotificationResponseDTO updateNotification(Long id, NotificationRequestDTO requestDTO) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        mapToNotificationEntity(notification, requestDTO);
        notification = notificationRepository.save(notification);
        return mapToNotificationResponseDTO(notification);
    }

    public void deleteNotification(Long id) {
        if (!notificationRepository.existsById(id)) {
            throw new RuntimeException("Notification not found");
        }
        notificationRepository.deleteById(id);
    }

    public List<NotificationResponseDTO> getAllNotifications() {
        return notificationRepository.findAll().stream()
                .map(this::mapToNotificationResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToNotificationEntity(Notification notification, NotificationRequestDTO requestDTO) {
        notification.setNotificationId(requestDTO.getNotificationId());
        User recipient = userRepository.findById(requestDTO.getRecipientId())
                .orElseThrow(() -> new RuntimeException("Recipient not found"));
        notification.setRecipient(recipient);
        notification.setType(requestDTO.getType());
        notification.setTitle(requestDTO.getTitle());
        notification.setMessage(requestDTO.getMessage());
        notification.setStatus(requestDTO.getStatus());
        notification.setChannel(requestDTO.getChannel());
        notification.setReferenceId(requestDTO.getReferenceId());
        notification.setScheduledTime(requestDTO.getScheduledTime());
        notification.setSentTime(requestDTO.getSentTime());
        notification.setReadTime(requestDTO.getReadTime());
    }

    private NotificationResponseDTO mapToNotificationResponseDTO(Notification notification) {
        NotificationResponseDTO responseDTO = new NotificationResponseDTO();
        responseDTO.setId(notification.getId());
        responseDTO.setNotificationId(notification.getNotificationId());
        responseDTO.setRecipientId(notification.getRecipient().getId());
        responseDTO.setType(notification.getType());
        responseDTO.setTitle(notification.getTitle());
        responseDTO.setMessage(notification.getMessage());
        responseDTO.setStatus(notification.getStatus());
        responseDTO.setChannel(notification.getChannel());
        responseDTO.setReferenceId(notification.getReferenceId());
        responseDTO.setScheduledTime(notification.getScheduledTime());
        responseDTO.setSentTime(notification.getSentTime());
        responseDTO.setReadTime(notification.getReadTime());
        responseDTO.setCreatedAt(notification.getCreatedAt());
        return responseDTO;
    }
}
