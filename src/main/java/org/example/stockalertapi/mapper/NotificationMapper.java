package org.example.stockalertapi.mapper;

import org.example.stockalertapi.dto.NotificationDTO;
import org.example.stockalertapi.entity.Notification;

public class NotificationMapper {

    public static Notification toEntity(NotificationDTO dto) {

        Notification notification = new Notification();

        notification.setNewsId(dto.getNewsId());
        notification.setMessage(dto.getMessage());
        notification.setSent(dto.getSent());
        notification.setSentAt(dto.getSentAt());

        return notification;
    }

    public static NotificationDTO toDTO(Notification notification) {

        NotificationDTO dto = new NotificationDTO();

        dto.setNewsId(notification.getNewsId());
        dto.setMessage(notification.getMessage());
        dto.setSent(notification.getSent());
        dto.setSentAt(notification.getSentAt());

        return dto;
    }
}