package com.sybanh.task_management_api.demo_task_management_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sybanh.task_management_api.demo_task_management_api.dtos.response.NotificationResponse;
import com.sybanh.task_management_api.demo_task_management_api.entity.Notifications;
import com.sybanh.task_management_api.demo_task_management_api.repository.NotificationRepository;
import com.sybanh.task_management_api.demo_task_management_api.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    public void markAsRead(Long notificationId) {
        Notifications notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        notification.setRead(true);
        notificationRepository.save(notification);
    }

    @Override
    public Long countUnreadNotifications(Long userId) {
        return notificationRepository.countByRecipientIdAndIsReadFalse(userId);
    }

    @Override
    public List<NotificationResponse> getNotificationsForUser(Long userId) {
        List<Notifications> notifications = notificationRepository.findByRecipientIdOrderByCreatedAtDesc(userId);
        return notifications.stream()
                .map(notification -> NotificationResponse.builder()
                        .id(notification.getId())
                        .message(notification.getMessage())
                        .isRead(notification.isRead())
                        .createdAt(notification.getCreatedAt())
                        .userId(userId)
                        .build())
                .toList();
    }

    @Override
    public void deleteNotification(Long notificationId) {
        notificationRepository.deleteById(notificationId);
    }

}
