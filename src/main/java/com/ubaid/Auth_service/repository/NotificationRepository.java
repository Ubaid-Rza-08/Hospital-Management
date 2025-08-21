package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
}
