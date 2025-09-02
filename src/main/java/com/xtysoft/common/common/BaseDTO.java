package com.xtysoft.common.common;


import cn.hutool.core.bean.BeanUtil;

import java.io.Serializable;

public class BaseDTO implements Serializable {

    public <T extends BaseEntity> T toBean(Class<T> entityClass) {
        return BeanUtil.copyProperties(this, entityClass);
    }



}
