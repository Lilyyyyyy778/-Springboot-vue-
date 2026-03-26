package com.pcy.dto;

import io.swagger.models.auth.In;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnswerDetailWithScoreDTO implements Serializable {

    private Integer exampaperId;//试卷id

    private String queId;//问题id

    private String userAnswer;//用户答案

    private String correctChoice;//问题准确答案

    private Integer userId;//用户id

    private Integer score;//成绩

    private LocalDateTime createTime;//创建时间
}
