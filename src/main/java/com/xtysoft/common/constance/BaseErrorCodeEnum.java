package com.xtysoft.common.constance;

import lombok.Getter;
import lombok.Setter;


@Getter
public enum BaseErrorCodeEnum implements IBaseErrorCodeEnum{
    SYSTEM_UNKNOW_ERROR(1001, "未知系统错误,请联系管理员"),
    USER_NOT_LOGIN(1101, "请先登录您的账户,再进行操作"),
    NO_DATA(1102, "没有相关数据"),
    PARAM_ERROR(1103, "参数出错"),


    SUCCESS(0, "成功"),


    Placeholder(-9999999, "如果你想使用,自定义错误如this.error(Error.NOT_LOGIN), 直接复制本文件到你的相应目录. 添加相应的枚举即可. "),
    Placeholder2(-9999999, "If you wish to utilize the custom error handling such as this.error(Error.NOT_LOGIN), simply copy this file to your corresponding directory and add the appropriate enumeration.");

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

}
