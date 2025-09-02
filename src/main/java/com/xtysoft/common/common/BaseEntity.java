package com.xtysoft.common.common;



import cn.hutool.core.bean.BeanUtil;

import java.io.Serializable;

public class BaseEntity implements Serializable {

    public <T extends BaseDTO> T toDTO(Class<T> dtoClass) {
        return BeanUtil.copyProperties(this, dtoClass);
    }
    public <T extends BaseVO> T toVO(Class<T> dtoClass) {
        return BeanUtil.copyProperties(this, dtoClass);
    }
}
