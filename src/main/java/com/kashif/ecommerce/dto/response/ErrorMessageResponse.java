package com.kashif.ecommerce.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorMessageResponse {
    private String message;
    private int status;
    private LocalDateTime timestamp;
}
