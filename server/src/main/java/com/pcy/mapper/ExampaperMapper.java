package com.pcy.mapper;

import com.github.pagehelper.Page;
import com.pcy.dto.AnswerDetailWithScoreDTO;
import com.pcy.dto.ExampaperPageQueryDTO;
import com.pcy.entity.Exampaper;
import com.pcy.entity.Question;
import com.pcy.vo.AnswerVO;
import com.pcy.vo.ExampaperQuestionVO;
import com.pcy.vo.ExampaperVO;
import com.pcy.vo.QuestionVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ExampaperMapper {
    /**
     * 新增试题卷
     * @param exampaper
     */
    void exampaperEdit(Exampaper exampaper);

    @Select("select sum(score) from question where que_id = #{id}")
    int sum(Long id);

    @Select("select max(exampaper_id) from exampaper")
    int maxid();

    /**
     * 试卷分页查询
     * @param exampaperPageQueryDTO
     * @return
     */
    Page<Exampaper> pageQuery(ExampaperPageQueryDTO exampaperPageQueryDTO);

    /**
     * 试卷详细查询
     * @param exampaperId
     * @return
     */
//    ExampaperQuestionVO getExampaper(Integer exampaperId);
    ExampaperVO selectOne(Integer exampaperId);


    List<QuestionVO> selectList(Integer exampaperId);

    Question findById(Object queId);

    void insertAnswerDetailWithScore(AnswerDetailWithScoreDTO answerDetailWithScore);

    @Delete("delete from exampaper where exampaper_id = #{id}")
    void deleteBySjId(Long id);

    List<AnswerVO> getAnswerDetails(Long currentId, Integer exampaperId);

    @Select("select exampaper_name,exampaper_myscore from exampaper where exampaper_id =#{exampaperId}")
    Exampaper getExampaperText(Integer exampaperId);

    List<Integer> getOrNo(Integer exampaperId, Long currentId);

    @Delete("delete from exam_questions where exampaper_id = #{id}")
    void deleteEx_Que(Integer id);

    @Select("select sum(score) from examdetails where exampaper_id = #{exampaperId} and user_id = #{currentId}")
    int userScore(Integer exampaperId, Long currentId);
}
