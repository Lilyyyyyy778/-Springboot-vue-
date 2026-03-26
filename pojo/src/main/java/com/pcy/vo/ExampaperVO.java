package com.pcy.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExampaperVO {
    /**
     * 试卷id
     */
    @ApiModelProperty("试卷id")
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
//    /**
//     * 题目id集合
//     */
//    @ApiModelProperty("题目id集合")
//    private List<Long> ids;
}
