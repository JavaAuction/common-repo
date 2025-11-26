package com.javaauction.global.presentation.exception;

import com.javaauction.global.infrastructure.code.ResponseCode;
import lombok.Getter;

@Getter
public class BussinessException extends RuntimeException {

    private final ResponseCode responseCode;

    public BussinessException(ResponseCode responseCode) {
        super(responseCode.getMessage());
        this.responseCode = responseCode;
    }
}
