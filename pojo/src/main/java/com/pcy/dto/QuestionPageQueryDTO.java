package com.pcy.dto;

import io.swagger.models.auth.In;
import lombok.Data;

import java.io.Serializable;



/**
 * 试题分页查询DTO
 */
@Data
public class QuestionPageQueryDTO implements Serializable {

    //试题名
    private String text;

    //页码
    private int page;

    //每页显示记录数
    private int pageSize;
}
