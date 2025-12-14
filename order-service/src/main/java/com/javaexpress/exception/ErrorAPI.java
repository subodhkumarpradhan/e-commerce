package com.javaexpress.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorAPI {
    private LocalDateTime localDateTime;
    private String message;
    private String error;
    private String status;
}
