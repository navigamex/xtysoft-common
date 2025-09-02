package com.xtysoft.common.handler;

import com.xtysoft.common.common.Response;
import com.xtysoft.common.common.exception.BusinessException;
import com.xtysoft.common.common.exception.SuccessException;
import com.xtysoft.common.config.FuckMessageSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private MessageSource messageSource;

    // 处理通用异常
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)  // 设置HTTP状态码
    public Response<Object> handleException(Exception ex) {
        ex.printStackTrace();  // 打印异常信息，便于调试
        return new Response<Object>().error("服务器内部错误，请稍后再试！");
    }

    // 处理验证异常（例如，参数绑定错误）
    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<Object> handleValidationException(BindException ex) {
        StringBuilder errorMessage = new StringBuilder();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            errorMessage.append(error.getDefaultMessage()).append("; ");
        });
        return new Response<Object>().error(errorMessage.toString());
    }

    // 处理自定义的业务逻辑异常
    // 添加跨域头的方法
    private void addCorsHeaders(HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        response.setHeader("Access-Control-Allow-Credentials", "true");
    }

    // 处理自定义业务逻辑异常
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> handleBusinessException(BusinessException ex, HttpServletResponse response) {
        addCorsHeaders(response); // 添加跨域头
        return new Response<Object>().error(ex.getErrorCode(), ex.getMessage());
    }

    // 处理自定义成功逻辑异常
    @ExceptionHandler(SuccessException.class)
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> handleSuccessException(SuccessException ex, HttpServletResponse response) {
        addCorsHeaders(response); // 添加跨域头
        return new Response<Object>().success(ex.getData());
    }



    // 处理方法参数校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<Object> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletResponse response) {
        addCorsHeaders(response); // 添加跨域头

        BindingResult bindingResult = ex.getBindingResult();
        List<ObjectError> allErrors = bindingResult.getAllErrors();
        StringBuilder errors = new StringBuilder();

        for (ObjectError error : allErrors) {

            String message=  FuckMessageSource.getMessage(error.getDefaultMessage());
            errors.append(message).append(";");
        }
        log.info(errors.toString());

        return new Response<>().error(400, errors.toString());
    }



}
