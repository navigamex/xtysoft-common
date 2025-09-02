package com.xtysoft.common.annotations;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD) // 作用于字段
@Retention(RetentionPolicy.RUNTIME) // 运行时可访问
public @interface FieldOperation {
    String EQ = "1";      // 默认等于操作符
    String LIKE = "2";  // LIKE 操作符
    String LIKE_RIGHT = "3";  // LIKE 操作符
    String LIKE_LEFT = "4";  // LIKE 操作符
    String operator() default EQ;  // 默认是 "eq" 操作符
}
