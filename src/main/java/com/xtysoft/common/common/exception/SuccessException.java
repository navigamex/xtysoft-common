package com.xtysoft.common.common.exception;

import lombok.Getter;

public class SuccessException extends RuntimeException {
    private int errorCode;
    @Getter
    private Object data;

    public SuccessException(Object data) {
        this.data = data;
    }
}
