package com.pcy.vo;

import io.swagger.annotations.ApiModel;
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
@ApiModel(description = "试卷查询返回的数据格式")
public class ExampaperQuestionVO {
    private ExampaperVO exampaper; // 试卷对象
    private List<QuestionVO> questions; // 题目列表

}
