package com.pcy.mapper;

import com.github.pagehelper.Page;
import com.pcy.dto.QuestionPageQueryDTO;
import com.pcy.entity.Admin;
import com.pcy.entity.Question;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface QuestionMapper {

    void inquestion(Question question);

    Page<Question> pageQuery(QuestionPageQueryDTO questionPageQueryDTO);

    void setExampaperId(int maxid, List<Long> ids);

    @Delete("delete from question where que_id = #{id}")
    void deleteByTmId(Long id);
}
