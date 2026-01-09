package com.example.springmicroservicesexample.repository;

import com.example.springmicroservicesexample.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
