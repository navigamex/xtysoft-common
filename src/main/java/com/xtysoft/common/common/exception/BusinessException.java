package com.xtysoft.common.common.exception;

import com.xtysoft.common.constance.BaseErrorCodeEnum;

public class BusinessException extends RuntimeException {
    private int errorCode;
    private Object data;

    public BusinessException(Object data) {
        this.data = data;
    }
    public BusinessException(BaseErrorCodeEnum baseErrorCodeEnum) {
        super(baseErrorCodeEnum.getMessage());
        this.errorCode = baseErrorCodeEnum.getCode();
    }
    public BusinessException(int errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return errorCode;
    }
}
