package com.javaauction.global.presentation.exception;

import com.javaauction.global.infrastructure.code.BaseErrorCode;
import com.javaauction.global.presentation.response.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 비즈니스 로직에서 직접 던진 예외 처리
    @ExceptionHandler(BussinessException.class)
    public ResponseEntity<ApiResponse<?>> handleBizError(BussinessException exception) {
        return ResponseEntity
                .status(exception.getResponseCode().getStatus())
                .body(ApiResponse.error(exception.getResponseCode()));
    }

    // @Valid 실패 시 발생 (DTO의 필드 제약 조건 위반 등)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidationError(MethodArgumentNotValidException exception) {
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(BaseErrorCode.INVALID_INPUT_VALUE, exception.getBindingResult()));
    }

    // @RequestParam 등에서 필수 파라미터가 누락된 경우
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<?>> handleMissingServletRequestParameter(MissingServletRequestParameterException exception) {
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(BaseErrorCode.MISSING_PARAMETER));
    }

    // JSON 파싱 실패 시 (예: 잘못된 형식의 요청 본문)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<?>> handleHttpMessageNotReadable(HttpMessageNotReadableException exception) {
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(BaseErrorCode.INVALID_JSON_FORMAT));
    }

    // 유효성 검사 실패 시 (ex. PathVariable, RequestParam에 대한 제약 조건 위반)
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<?>> handleConstraintViolation(ConstraintViolationException exception) {
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(BaseErrorCode.INVALID_INPUT_VALUE));
    }

    // 허용되지 않은 HTTP Method 호출 (예: GET만 허용되는데 POST 요청)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse<?>> handleMethodNotSupported(HttpRequestMethodNotSupportedException exception) {
        return ResponseEntity
                .status(BaseErrorCode.METHOD_NOT_ALLOWED.getStatus())
                .body(ApiResponse.error(BaseErrorCode.METHOD_NOT_ALLOWED));
    }

    // 예상치 못한 모든 예외
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleUnexpectedException(Exception exception) {
        // 로깅 필수
        exception.printStackTrace();
        return ResponseEntity
                .internalServerError()
                .body(ApiResponse.error(BaseErrorCode.INTERNAL_SERVER_ERROR));
    }
}