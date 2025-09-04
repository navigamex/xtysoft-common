package com.xtysoft.common.common;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xtysoft.common.constance.IBaseErrorCodeEnum;
import io.netty.util.internal.StringUtil;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;
import com.xtysoft.common.annotations.FieldOperation;
import com.xtysoft.common.common.exception.BusinessException;
import com.xtysoft.common.common.exception.SuccessException;
import com.xtysoft.common.constance.BaseErrorCodeEnum;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Collectors;
@Transactional(noRollbackFor = SuccessException.class) // SuccessException 不会触发回滚

public abstract class BaseService<
        D extends BaseDTO,
        E extends BaseEntity,
        M extends BaseMapper<E>
        >  extends ServiceImpl<M, E> {


    public D selectById(Serializable id) {
        return convertToDTO(baseMapper.selectById(id));
    }

    public D selectByObject(D dto) {
        QueryWrapper<E> queryWrapper = buildQueryWrapper(dto);

        List<E> es = baseMapper.selectList(queryWrapper);
        if (es.isEmpty()) {
            return null;
        }
        return convertToDTO(es.get(0));
    }

    protected void successAndReturn(Object data) {
        throw new SuccessException(data);
    }


    protected void error(IBaseErrorCodeEnum err) {
        throw new BusinessException(err);
    }


    protected void error(String errMsg) {
        throw new BusinessException(-1, errMsg);
    }

    public IPage<D> page(QueryDTO<D> queryDTO) {
        // 创建分页对象，MyBatis-Plus 分页是基于 IPage 的
        IPage<E> pageRequest = new Page<>(queryDTO.getPage(), queryDTO.getSize());
        IPage<D> pageResult = new Page<>(queryDTO.getPage(), queryDTO.getSize());

        // 创建查询条件（Wrapper），从 DTO 中获取筛选条件
        QueryWrapper<E> queryWrapper = buildQueryWrapper(queryDTO.getDTO());
        if (!StringUtil.isNullOrEmpty(queryDTO.getOrderBy())){
            if (queryDTO.getOrderBy().startsWith("-")) {
                queryWrapper.orderByAsc(queryDTO.getOrderBy());
            } else {
                queryWrapper.orderByDesc(queryDTO.getOrderBy());
            }
        }
        // 执行分页查询
        IPage<E> entityPage = baseMapper.selectPage(pageRequest, queryWrapper);

        // 将查询结果转换为 DTO
        List<D> dtoList = entityPage.getRecords().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        // 封装分页信息到 PageDTO
        pageResult.setRecords(dtoList);
        pageResult.setTotal(entityPage.getTotal());
        pageResult.setPages((int) entityPage.getPages());
        pageResult.setCurrent((int) entityPage.getCurrent());

        return pageResult;
    }

    public List<D> list(D dto) {
        // 创建查询条件（Wrapper），从 DTO 中获取筛选条件
        QueryWrapper<E> queryWrapper = buildQueryWrapper(dto);

        // 执行分页查询
        List<E> entityPage = baseMapper.selectList(queryWrapper);

        // 将查询结果转换为 DTO

        return entityPage.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 构建查询条件（Wrapper），从 DTO 中提取查询条件

    protected QueryWrapper<E> buildQueryWrapper(D dto) {
        QueryWrapper<E> queryWrapper = new QueryWrapper<>();
        if (dto != null) {
            // 获取 DTO 类的所有字段
            Field[] fields = dto.getClass().getDeclaredFields();

            // 遍历所有字段
            for (Field field : fields) {
                field.setAccessible(true);  // 允许访问私有字段
                try {
                    // 获取字段值
                    Object value = field.get(dto);
                    String fieldName = field.getName();
                    if (!field.getName().contains("`")) {
                        fieldName  = "`" +  field.getName() + "`";  // 加上反引号
                    }
                    // 如果字段值不为 null，构建查询条件
                    if (value != null) {
                        // 获取字段上的自定义注解
                        FieldOperation fieldOperation = field.getAnnotation(FieldOperation.class);

                        if (fieldOperation != null) {
                            // 判断操作符是否为 "link"（即 LIKE 查询）
                            if (FieldOperation.LIKE.equals(fieldOperation.operator())) {
                                queryWrapper.like(toCamelCase(fieldName), value);
                            } else if (FieldOperation.LIKE_RIGHT.equals(fieldOperation.operator())) {
                                queryWrapper.likeRight(toCamelCase(fieldName), value);
                            } else if (FieldOperation.LIKE_LEFT.equals(fieldOperation.operator())) {
                                queryWrapper.likeLeft(toCamelCase(fieldName), value);
                            } else  {
                                // 默认操作符为 eq
                                queryWrapper.eq(toCamelCase(fieldName), value);
                            }
                        } else {
                            // 如果没有注解，默认使用 eq
                            queryWrapper.eq(toCamelCase(fieldName), value);
                        }
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return queryWrapper;
    }


    // 将驼峰命名转换为数据库列名（假设数据库列名使用下划线分隔）
    private String toCamelCase(String fieldName) {
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(fieldName.charAt(0)));

        for (int i = 1; i < fieldName.length(); i++) {
            char c = fieldName.charAt(i);
            if (Character.isUpperCase(c)) {
                sb.append("_").append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }


    public D insert(D dto) {
        E entity = convertToEntity(dto);
        baseMapper.insert(entity);
        return convertToDTO(entity);
    }

    public int deleteById(E id) {
        return baseMapper.deleteById(id);
    }

    public int deleteById(Serializable id) {
        return baseMapper.deleteById(id);
    }

    public D updateById(D dto) {
        E entity = convertToEntity(dto);
        baseMapper.updateById(entity);
        return dto;
    }

    public D update(D dto, @Param("ew") Wrapper<E> updateWrapper) {
        E entity = convertToEntity(dto);
        baseMapper.update(entity, updateWrapper);
        return dto;
    }

    public D findById(Long id) {
        E entity = baseMapper.selectById(id);
        return convertToDTO(entity);
    }

    public D convertToDTO(E entity) {
        // 使用 Hutool 的 BeanUtil 进行属性复制
        D dto = BeanUtil.copyProperties(entity, getDTOClass());
        return dto;
    }

    // 获取 DTO 类型（可以通过反射获取）
    private Class<D> getDTOClass() {
        // 假设 D 是泛型类型
        return (Class<D>) ((java.lang.reflect.ParameterizedType) getClass().getGenericSuperclass())
                .getActualTypeArguments()[0];
    }
    protected Long getUserId(){
        return Long.parseLong(StpUtil.getLoginId().toString());
    }



    public E convertToEntity(D dto) {
        // 使用 Hutool 的 BeanUtil 进行属性复制
        E entity = BeanUtil.copyProperties(dto, getEntityClass());
        return entity;
    }

    protected    <T>  Response<T> success(T data) {
        return new Response<T>().success(data);

    }



//    public AdminEntity checkAdmin(){
//        if (StpUtil.getLoginId() == null || StringUtil.isNullOrEmpty(StpUtil.getLoginId().toString())){
//            this.error(ErrorCodeEnum.USER_NOT_LOGGED_IN);
//        }
//        if (StpUtil.getLoginId() == null) {
//            this.error(ErrorCodeEnum.USER_NOT_LOGGED_IN);
//        }
//        if (StpUtil.getSession() == null) {
//            this.error(ErrorCodeEnum.USER_NOT_LOGGED_IN);
//        }
//        if (StpUtil.getSession().get("role") == null || StringUtil.isNullOrEmpty(StpUtil.getSession().get("role").toString())) {
//            this.error(ErrorCodeEnum.USER_NOT_LOGGED_IN);
//        }
//        AdminEntity adminEntities = (AdminEntity) baseMapper.selectById(StpUtil.getLoginId().toString());
//        return adminEntities;
//    }

//    // 获取 Entity 类型（通过反射获取）
//    private Class<E> getEntityClass2() {
//        // 假设 E 是泛型类型
//        return (Class<E>) ((java.lang.reflect.ParameterizedType) getClass().getGenericSuperclass())
//                .getActualTypeArguments()[1];
//    }
}
