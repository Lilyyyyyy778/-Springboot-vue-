package com.pcy.service;

import com.pcy.dto.ExamPaperSubmitDTO;
import com.pcy.dto.ExampaperPageQueryDTO;
import com.pcy.entity.Exampaper;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.vo.AnswerRecordVO;
import com.pcy.vo.ExampaperQuestionVO;

import java.util.List;
import java.util.Map;

public interface ExampaperService {
    /**
     * 新增试题卷
     * @param exampaper
     */
    void exampaperEdit(Exampaper exampaper);

    /**
     * 试卷分页查询
     * @param exampaperPageQueryDTO
     * @return
     */
    PageResult pageQuery(ExampaperPageQueryDTO exampaperPageQueryDTO);

    /**
     * 试卷详细查询
     * @param exampaperId
     * @return
     */
    ExampaperQuestionVO getExampaper(Integer exampaperId);

    /**
     * 提交试卷
     * @param questionIds
     */
    void answerSubmit(Integer exampaperId, List<String> questionIds, Map<String, String> userAnswers);

    void deleteSJ(List<Long> ids);

    Result<AnswerRecordVO> getAnswerDetails(Integer exampaperId);

}
