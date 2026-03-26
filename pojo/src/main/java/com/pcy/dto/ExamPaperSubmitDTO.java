package com.pcy.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamPaperSubmitDTO implements Serializable {

    private Integer exampaperId;//试卷id

    private Integer queId;//题目id

    private Integer userAnswer;//用户答案
}
