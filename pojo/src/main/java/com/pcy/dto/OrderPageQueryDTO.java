package com.pcy.dto;

import lombok.Data;

import java.io.Serializable;



/**
 * order分页查询DTO（咨询师）
 */
@Data
public class OrderPageQueryDTO implements Serializable {

    //咨询师id，通过登录用户获取
    private Integer teacherId;
    //页码
    private int page;

    //每页显示记录数
    private int pageSize;
}
