package com.pcy.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerRecordVO implements Serializable {

    @ApiModelProperty("试卷名称")
    private String exampaperName;
    /**
     * 试卷总分数
     */
    @ApiModelProperty("试卷总分数")
    private Integer exampaperMyscore;

    @ApiModelProperty("用户得分")
    private Integer userScore;

    private List<AnswerVO> answerVOList;
}
