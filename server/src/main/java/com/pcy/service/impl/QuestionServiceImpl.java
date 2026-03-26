package com.pcy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pcy.context.BaseContext;
import com.pcy.dto.QuestionPageQueryDTO;
import com.pcy.entity.Question;
import com.pcy.mapper.QuestionMapper;
import com.pcy.result.PageResult;
import com.pcy.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionMapper questionMapper;

    /**
     * 添加试题
     * @param question
     */

    public void inquestion(Question question) {
        Long currentId = BaseContext.getCurrentId();
        question.setCreateUser(currentId.intValue());
        question.setCreateTime(LocalDateTime.now());
        questionMapper.inquestion(question);
    }

    /**
     * 试题分页查询
     * @param questionPageQueryDTO
     * @return
     */
    public PageResult pageQuery(QuestionPageQueryDTO questionPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(questionPageQueryDTO.getPage(),questionPageQueryDTO.getPageSize());
        Page<Question> page = questionMapper.pageQuery(questionPageQueryDTO);
        long total = page.getTotal();
        List<Question> records = page.getResult();
        return new PageResult(total,records);
    }

    @Override
    public void deleteTM(List<Long> ids) {
        //删除题目表中的数据
        for (Long id : ids) {
            questionMapper.deleteByTmId(id);
        }
    }
}
