package com.pcy.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* 试卷表
* @TableName exampaper
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Exampaper implements Serializable {

    /**
    * 主键
    */
    @ApiModelProperty("主键")
    private Integer exampaperId;
    /**
    * 试卷名称
    */
    @ApiModelProperty("试卷名称")
    private String exampaperName;
    /**
    * 试卷总分数
    */
    @ApiModelProperty("试卷总分数")
    private Integer exampaperMyscore;
    /**
    * 创建时间 
    */
    @ApiModelProperty("创建时间 ")
    private LocalDateTime createTime;
    /**
    * 题目数量
    */
    @ApiModelProperty("题目数量")
    private Integer questionCount;
    /**
    * 题目id集合
    */
    @ApiModelProperty("题目id集合")
    private List<Long> ids;

}
