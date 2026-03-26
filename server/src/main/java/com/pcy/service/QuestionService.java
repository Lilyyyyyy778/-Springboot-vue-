package com.pcy.service;

import com.pcy.dto.QuestionPageQueryDTO;
import com.pcy.entity.Question;
import com.pcy.result.PageResult;

import java.util.List;

public interface QuestionService {

    void inquestion(Question question);

    PageResult pageQuery(QuestionPageQueryDTO questionPageQueryDTO);

    void deleteTM(List<Long> ids);
}
