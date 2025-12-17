package com.sybanh.task_management_api.demo_task_management_api.service;

import java.util.List;

import com.sybanh.task_management_api.demo_task_management_api.dtos.response.NotificationResponse;

public interface NotificationService {
    public void markAsRead(Long notificationId);

    public Long countUnreadNotifications(Long userId);

    public List<NotificationResponse> getNotificationsForUser(Long userId);

    public void deleteNotification(Long notificationId);
}
