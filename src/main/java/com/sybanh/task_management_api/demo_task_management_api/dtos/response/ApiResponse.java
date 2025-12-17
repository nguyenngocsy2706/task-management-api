package com.sybanh.task_management_api.demo_task_management_api.dtos.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ApiResponse<T> {
    private int code;
    private String message;
    private T result;
}
