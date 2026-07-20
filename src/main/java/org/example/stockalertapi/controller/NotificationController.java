package org.example.stockalertapi.controller;

import jakarta.validation.Valid;
import org.example.stockalertapi.dto.NotificationDTO;
import org.example.stockalertapi.entity.Notification;
import org.example.stockalertapi.mapper.NotificationMapper;
import org.example.stockalertapi.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public Notification saveNotification(@Valid @RequestBody NotificationDTO dto) {

        Notification notification = NotificationMapper.toEntity(dto);

        return notificationService.saveNotification(notification);
    }

    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    @GetMapping("/{id}")
    public Notification getNotificationById(@PathVariable Long id) {
        return notificationService.getNotificationById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNotification(@PathVariable Long id) {

        notificationService.deleteNotification(id);

        return "Notification Deleted Successfully";
    }
}