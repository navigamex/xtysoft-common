package com.xtysoft.common.common;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xtysoft.common.constance.IBaseErrorCodeEnum;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.xtysoft.common.common.exception.BusinessException;
import com.xtysoft.common.constance.BaseErrorCodeEnum;


import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@Validated
public class BaseController<
        D extends BaseDTO,
        E extends BaseEntity,
        M extends BaseMapper<E>,
        S extends BaseService<D , E, M>

        > {
    public boolean skipDefaultMethod = false;
    @Autowired
    protected  S service;

    @Hidden

    @PostMapping("page")
    protected Response<IPage<D>>  page(@RequestBody @Valid QueryDTO<D> dto) {
        if (skipDefaultMethod) return null;
       return this.success(service.page(dto));

    }
    @Hidden
    @PostMapping("list")
    protected Response<List<D>> list(@RequestBody   D dto) {
        if (skipDefaultMethod) return null;
        return this.success(service.list(dto));
    }
    @Hidden
    @GetMapping("getById")
    protected void getByDTO(String id) {
        if (skipDefaultMethod) return;
        this.success(service.selectById(id));
    }
    @Hidden
    @PostMapping("selectByObject")
    protected void getByDTO(@RequestBody  D dto) {
        if (skipDefaultMethod) return;
        this.success(service.selectByObject(dto));
    }
    @Hidden
    @PostMapping("updateById")
    protected Response<D>  updateById(@RequestBody @Valid D dto) {
        if (skipDefaultMethod) return null;
        return this.success(service.updateById(dto));
    }
    @Hidden
    @DeleteMapping("deleteById")
    protected Response<Integer> deleteById(String id) {
        if (skipDefaultMethod) return null;
        return this.success(service.deleteById(id));
    }
    @Hidden
    @PutMapping("insert")
    protected Response<D> insert(@RequestBody @Valid D dto) {
        if (skipDefaultMethod) return null;
        return this.success(service.insert(dto));
    }


//    protected void success(Object data) {
//        throw new SuccessException(data);
//    }
protected    <T>  Response<T> success(T data) {
    return Response.success(data);
}

    protected void error(IBaseErrorCodeEnum err) {
        throw new BusinessException(err);
    }


    protected void error(String errMsg) {
        throw new BusinessException(-1, errMsg);
    }
    protected void error(Integer code , String errMsg) {
        throw new BusinessException(code, errMsg);
    }


    public boolean hasNull(Object... args) {
        for (Object arg : args) {
            if (Objects.isNull(arg)) {
                return true;
            }
        }
        return false;
    }
    protected Long getUid(){
        return Long.parseLong(StpUtil.getLoginId().toString());
    }


    protected boolean isEmpty(Object obj) {
        return StringUtils.isEmpty(obj);
    }

    protected boolean isNotEmpty(Object obj) {
        return !StringUtils.isEmpty(obj);
    }


}
