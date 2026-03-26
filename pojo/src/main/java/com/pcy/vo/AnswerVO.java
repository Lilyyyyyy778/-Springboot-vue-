package com.pcy.vo;

import lombok.Data;

import java.io.Serializable;


@Data
public class AnswerVO implements Serializable {

    private String text;

    private String choiceA;

    private String choiceB;

    private String choiceC;

    private String choiceD;

    private String correctChoice;

    private String userAnswer;

    private Integer defen;
}
