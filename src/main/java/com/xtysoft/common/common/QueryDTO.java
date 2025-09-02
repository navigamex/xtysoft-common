package com.xtysoft.common.common;


import lombok.Data;

@Data
public class QueryDTO<D extends BaseDTO> {

    D DTO;
    int page = 1;
    int size = 20;
    String orderBy  ;


}
