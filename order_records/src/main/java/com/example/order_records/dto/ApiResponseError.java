package com.example.order_records.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ApiResponseError {
    private int status;
    private String message;
    private LocalDateTime timestamp;
}