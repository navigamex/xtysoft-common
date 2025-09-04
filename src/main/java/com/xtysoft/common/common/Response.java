package com.xtysoft.common.common;//package com.peitao.com.zddkeyserver.common;


import com.xtysoft.common.constance.IBaseErrorCodeEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.xtysoft.common.constance.BaseErrorCodeEnum;

@Data
@NoArgsConstructor
//@ApiModel(description = "基础返回类型")
public class Response<T> {

//    @ApiModelProperty(value = "错误码，0为成功，失败参考错误码", required = true)
    int code;

//    @ApiModelProperty(value = "动态数据，类型为{}，如果是列表则常用{\"list\":[], \"count\":0}", required = true)
    T data;

//    @ApiModelProperty(value = "返回的错误信息，注意该信息未国际化", required = true)
    String message;

    public static <T> Response<T> success(T data) {
        return new Response<>(BaseErrorCodeEnum.SUCCESS.getErrorCode(), data, BaseErrorCodeEnum.SUCCESS.getMessage());

    }

    public Response<T> success() {
        return this;
    }

    public Response<T> error(IBaseErrorCodeEnum err) {
        this.setCode(err.getErrorCode());
        this.setMessage(err.getMessage());
        return this;
    }

    public Response<T> error(String errmsg) {
        this.setCode(999);
        this.setMessage(errmsg);
        return this;
    }

    public Response<T> error(int err) {
        BaseErrorCodeEnum baseErrorCodeEnum = BaseErrorCodeEnum.getErrorCodeEnum(err);
        this.setCode(baseErrorCodeEnum.getErrorCode());
        this.setMessage(baseErrorCodeEnum.getMessage());
        return this;
    }
    public static <T> Response<T> error(int err, String message) {
        BaseErrorCodeEnum baseErrorCodeEnum = BaseErrorCodeEnum.getErrorCodeEnum(err);
        return new Response<>(err, null,message);

    }

    public Response(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public Response(int i) {
        this.code = i;
        this.message = BaseErrorCodeEnum.getErrorMessage(i);
    }

    public boolean isSuccess() {
        return this.code == BaseErrorCodeEnum.SUCCESS.getErrorCode();
    }

    public boolean isError() {
        return !this.isSuccess();
    }


    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}

