package com.example.springmicroservicesexample.controller;

import com.example.springmicroservicesexample.dto.NotificationCreateDto;
import com.example.springmicroservicesexample.model.Notification;
import com.example.springmicroservicesexample.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationRepository notificationRepository;

    @PostMapping
    public String pushNotification(@RequestBody NotificationCreateDto dto) {
        log.info("Уведомление для пользователя {} было отправлено", dto.getName());
        Notification notification = new Notification();
        notification.setName(dto.getName());
        notification.setMessage(dto.getMessage());
        notification.setCreatedAt(LocalDateTime.now());
        notificationRepository.save(notification);
        return "OK";
    }
}
