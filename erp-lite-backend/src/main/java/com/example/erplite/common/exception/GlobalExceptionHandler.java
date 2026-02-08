package com.example.erplite.common.exception;

import com.example.erplite.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        // Log the full stack trace for admins/developers
        log.error("System Error: ", e);

        // Check for specific known exceptions that are safe to expose (like custom
        // BusinessException if it existed)
        // For now, we mask everything else as "System Error" to prevent information
        // leakage

        // If it's a known framework exception that implies bad request, we might want
        // to show it,
        // but for general Exception, we stay safe.
        return Result.error(500, "系统繁忙，请稍后再试或联系管理员");
    }

    @ExceptionHandler(BusinessException.class)
    public Result<String> handleBusinessException(BusinessException e) {
        log.warn("Business Exception: code={}, message={}", e.getCode(), e.getMessage());
        return Result.error(e.getCode(), e.getMessage());
    }

    /**
     * Handle parameter validation errors
     */
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public Result<String> handleValidationException(org.springframework.web.bind.MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getAllErrors().stream()
                .map(org.springframework.validation.ObjectError::getDefaultMessage)
                .collect(java.util.stream.Collectors.joining("; "));
        log.warn("Validation Failed: {}", message);
        return Result.error(SystemErrorCode.PARAM_ERROR.getCode(), message);
    }

    @ExceptionHandler(jakarta.validation.ConstraintViolationException.class)
    public Result<String> handleConstraintViolationException(jakarta.validation.ConstraintViolationException e) {
        String message = e.getConstraintViolations().stream()
                .map(jakarta.validation.ConstraintViolation::getMessage)
                .collect(java.util.stream.Collectors.joining("; "));
        log.warn("Validation Failed: {}", message);
        return Result.error(SystemErrorCode.PARAM_ERROR.getCode(), message);
    }

    /**
     * Handle 404
     */
    @ExceptionHandler(org.springframework.web.servlet.resource.NoResourceFoundException.class)
    public Result<String> handleNoResourceFoundException(
            org.springframework.web.servlet.resource.NoResourceFoundException e) {
        return Result.error(SystemErrorCode.NOT_FOUND.getCode(), "路径不存在: " + e.getResourcePath());
    }

    // Add more specific exception handlers here
}
