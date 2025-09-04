package com.xtysoft.common.common;//package com.peitao.com.zddkeyserver.common;


import com.xtysoft.common.constance.IBaseErrorCodeEnum;
import lombok.Data;
import com.xtysoft.common.constance.BaseErrorCodeEnum;

@Data
public class ServiceResult<T> {
    int code;
    String message;
    T data;

    public boolean isSuccess() {
        return code == BaseErrorCodeEnum.SUCCESS.getErrorCode();
    }

    public boolean isError() {
        return !isSuccess();
    }

    public ServiceResult<T> fastResponse(Response<T> Response) {
        if (Response.isError()) {
            return this.error(Response.getCode());
        }
        return this.success(Response.getData());
    }

    public ServiceResult<T> success(T data) {
        this.data = data;
        this.code = BaseErrorCodeEnum.SUCCESS.getErrorCode();
        return this;
    }

    public ServiceResult<T> success() {
        this.code = BaseErrorCodeEnum.SUCCESS.getErrorCode();
        return this;
    }

    public ServiceResult<T> error(int code) {
        this.code = code;
        return this;
    }

    public ServiceResult<T> error(IBaseErrorCodeEnum errorCode) {
        this.code = errorCode.getErrorCode();
        return this;
    }

    public ServiceResult<T> error(IBaseErrorCodeEnum errorCode, T data) {
        this.code = errorCode.getErrorCode();
        this.data = data;
        return this;
    }

}

