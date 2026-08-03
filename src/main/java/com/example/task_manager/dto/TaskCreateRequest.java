package com.example.task_manager.dto;

import com.example.task_manager.Entity.TaskStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskCreateRequest(
    @NotBlank(message = "内容を入力してください")
    @Size(max = 50, message = "内容は50文字以内で入力してください")
    String content,

    @NotNull(message = "ステータスを入力してください")
    TaskStatus status
) {
}
