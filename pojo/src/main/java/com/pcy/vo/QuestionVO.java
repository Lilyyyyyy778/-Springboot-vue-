package com.pcy.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionVO {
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

    private String choose;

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
    @ApiModelProperty("正确选项")
    private String correctChoice;
    /**
     * 该题分数
     */
    @ApiModelProperty("该题分数")
    private Integer score;

    /**
     * 试卷id
     */
    @ApiModelProperty("试卷id")
    private Integer exampaperId;
}
