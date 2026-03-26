package com.pcy.entity;


import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* 
* @TableName question
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question implements Serializable {

    /**
    * 问题id
    */
    @ApiModelProperty("问题id")
    private Integer queId;
    /**
    * 题目名
    */
    @ApiModelProperty("题目名")
    private String text;
    /**
    * A
    */

    @ApiModelProperty("A")
    private String choiceA;
    /**
    * 创建时间
    */
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;
    /**
    * 创建人
    */
    @ApiModelProperty("创建人")
    private Integer createUser;
    /**
    * B
    */
    @ApiModelProperty("B")
    private String choiceB;
    /**
    * C
    */
    @ApiModelProperty("C")
    private String choiceC;
    /**
    * D
    */
    @ApiModelProperty("D")
    private String choiceD;
    /**
    * 正确选项 1为A,2为B以此类推
    */
    @ApiModelProperty("正确选项 1为A,2为B以此类推")
    private String correctChoice;
    /**
    * 该题分数
    */
    @ApiModelProperty("该题分数")
    private Integer score;

}
