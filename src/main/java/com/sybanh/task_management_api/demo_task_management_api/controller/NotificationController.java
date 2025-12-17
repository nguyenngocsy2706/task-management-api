package com.sybanh.task_management_api.demo_task_management_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ApiResponse;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.NotificationResponse;
import com.sybanh.task_management_api.demo_task_management_api.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping("/user/{userId}")
    public ApiResponse<List<NotificationResponse>> getNotifications(@PathVariable Long userId) {
        List<NotificationResponse> notificationResponse = notificationService.getNotificationsForUser(userId);
        return ApiResponse.<List<NotificationResponse>>builder()
                .code(HttpStatus.OK.value())
                .message("Notifications fetched successfully.")
                .result(notificationResponse)
                .build();
    }

    @GetMapping("/unread-count/{userId}")
    public ApiResponse<Long> getUnreadNotificationCount(@PathVariable Long userId) {
        Long unreadCount = notificationService.countUnreadNotifications(userId);
        return ApiResponse.<Long>builder()
                .code(HttpStatus.OK.value())
                .message("Unread notification count fetched successfully.")
                .result(unreadCount)
                .build();
    }

    @PatchMapping("/{notificationId}/read")
    public ApiResponse<Void> updateNotification(
            @PathVariable Long notificationId) {
        notificationService.markAsRead(notificationId);
        return ApiResponse.<Void>builder()
                .code(HttpStatus.OK.value())
                .message("Notification updated successfully.")
                .build();
    }

    @DeleteMapping("/{notificationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ApiResponse<Void> deleteNotificationById(@PathVariable Long notificationId) {
        notificationService.deleteNotification(notificationId);
        return ApiResponse.<Void>builder()
                .code(HttpStatus.NO_CONTENT.value()) // 204
                .message("Notification deleted successfully.")
                .build();
    }

}
