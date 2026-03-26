package com.pcy.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.time.LocalDate;
import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* 文章表
* @TableName article
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article implements Serializable {

    /**
    * 文章ID
    */
    @ApiModelProperty("文章ID")
    private Integer articleId;
    /**
    * 标题
    */
    @ApiModelProperty("标题")
    private String articleTitle;
    /**
    * 发布时间
    */
    @ApiModelProperty("发布时间")
    private LocalDate publishTime;
    /**
    * 内容
    */

    @ApiModelProperty("内容")
    private String text;

    /**
    * 发布人id
    */
    @ApiModelProperty("发布人id")
    private Integer publisherId;

}
