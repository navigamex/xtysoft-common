package com.xtysoft.common.constance;

public enum BaseErrorCodeEnum {
    SYSTEM_UNKNOW_ERROR(1001, "未知系统错误,请联系管理员"),
    USER_NOT_LOGIN(1101, "请先登录您的账户,再进行操作"),
    NO_DATA(1102, "没有相关数据"),
    PARAM_ERROR(1103, "参数出错"),


    SUCCESS(0, "成功");

    private int errorCode;
    private String message;

    BaseErrorCodeEnum(int errorCode, String message) {
        this.errorCode = errorCode;
        this.message = message;
    }

    public static BaseErrorCodeEnum getErrorCodeEnum(int err) {
        for (int i = 0; i < BaseErrorCodeEnum.values().length; i++) {
            if (BaseErrorCodeEnum.values()[i].getErrorCode() == err) {
                return BaseErrorCodeEnum.values()[i];
            }
        }
        return SYSTEM_UNKNOW_ERROR;
    }

    public static String getErrorMessage(int errorCode) {
        BaseErrorCodeEnum[] values = values();
        for (BaseErrorCodeEnum error : values) {
            if (error.getErrorCode() == errorCode) {
                return error.getMessage();
            }
        }
        return "系统错误!参考错误码" + errorCode;
    }

    public int getCode() {
        return this.errorCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
