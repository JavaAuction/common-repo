package com.javaauction.global.infrastructure.code;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum BaseSuccessCode implements ResponseCode {
    // [HTTP Status, 커스텀 코드, 기본 메시지]
    OK(HttpStatus.OK, "SERV-200", "요청이 성공적으로 처리되었습니다."),
    CREATED(HttpStatus.CREATED, "SERV-201", "성공적으로 생성되었습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;

}
