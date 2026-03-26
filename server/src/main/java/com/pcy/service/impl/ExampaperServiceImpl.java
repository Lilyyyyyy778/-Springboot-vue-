package com.pcy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pcy.constant.MessageConstant;
import com.pcy.context.BaseContext;
import com.pcy.dto.AnswerDetailWithScoreDTO;
import com.pcy.dto.ExamPaperSubmitDTO;
import com.pcy.dto.ExampaperPageQueryDTO;
import com.pcy.entity.Exampaper;
import com.pcy.entity.Question;
import com.pcy.exception.OrderBusinessException;
import com.pcy.mapper.ExampaperMapper;
import com.pcy.mapper.QuestionMapper;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.ExampaperService;
import com.pcy.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


@Service
@Slf4j
public class ExampaperServiceImpl implements ExampaperService {

    @Autowired
    private ExampaperMapper exampaperMapper;

    @Autowired
    private QuestionMapper questionMapper;

    /**
     * 新增试题卷
     * @param exampaper
     * @return
     */
    public void exampaperEdit(Exampaper exampaper) {
        exampaper.setCreateTime(LocalDateTime.now());
        List<Long> ids = exampaper.getIds();
        int count = 0;
        int sum = 0;
        for (Long id :ids) {
            count ++;  //计算题目数
            sum = sum + exampaperMapper.sum(id);  //计算试卷总分
        }
        exampaper.setExampaperMyscore(sum);
        exampaper.setQuestionCount(count);
        exampaperMapper.exampaperEdit(exampaper);
        int maxid = exampaperMapper.maxid();
        log.info("试卷id：{}",maxid);
        questionMapper.setExampaperId(maxid,ids);
    }

    /**
     * 试卷分页查询
     * @param exampaperPageQueryDTO
     * @return
     */
    public PageResult pageQuery(ExampaperPageQueryDTO exampaperPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(exampaperPageQueryDTO.getPage(),exampaperPageQueryDTO.getPageSize());
        Page<Exampaper> page = exampaperMapper.pageQuery(exampaperPageQueryDTO);
        long total = page.getTotal();
        List<Exampaper> records = page.getResult();
        return new PageResult(total,records);
    }

    /**
     * 试卷详细查询
     * @param exampaperId
     * @return
     */
    public ExampaperQuestionVO getExampaper(Integer exampaperId) {
        // 获取试卷详情
        ExampaperVO exampaper = exampaperMapper.selectOne(exampaperId);
        if (exampaper == null) {
            throw new RuntimeException("试卷不存在");
        }

        // 获取试卷的所有题目
        List<QuestionVO> questions = exampaperMapper.selectList(exampaperId);

        // 组装最终的ExampaperQuestionVO对象
        ExampaperQuestionVO exampaperQuestionVO = new ExampaperQuestionVO();
        exampaperQuestionVO.setExampaper(exampaper); // 假设ExampaperQuestionVO有一个setExampaper方法
        exampaperQuestionVO.setQuestions(questions); // 假设ExampaperQuestionVO有一个setQuestions方法

        return exampaperQuestionVO;
    }

    /**
     * 提交试卷
     * @param exampaperId
     */
    public void answerSubmit(Integer exampaperId, List<String> questionIds, Map<String, String> userAnswers) {

        //不能重复答题判断
        List<Integer> orNo = exampaperMapper.getOrNo(exampaperId, BaseContext.getCurrentId());
        if(!orNo.isEmpty()){
            throw new OrderBusinessException(MessageConstant.IS_OK);
        }

        //计算总分
        for (String queId : questionIds) {
            // 从数据库中查询题目信息
            Question question = exampaperMapper.findById(queId);
//            if (question == null) {
//                throw new NotFoundException("Question not found with ID: " + questionId);
//            }

            // 获取用户针对此题目的答案
            String userAnswer = userAnswers.getOrDefault(queId, "");

            // 比对答案，并计算分数
            boolean isCorrect = userAnswer.equals(question.getCorrectChoice().toString());
            int score = isCorrect ? question.getScore() : 0;


            // 创建答案详情DTO对象，并设置分数
            AnswerDetailWithScoreDTO answerDetailWithScore = new AnswerDetailWithScoreDTO();
            answerDetailWithScore.setQueId(queId);
            answerDetailWithScore.setUserAnswer(userAnswer);
            answerDetailWithScore.setCorrectChoice(question.getCorrectChoice());
            answerDetailWithScore.setScore(score);
            answerDetailWithScore.setExampaperId(exampaperId);
            answerDetailWithScore.setCreateTime(LocalDateTime.now());
            answerDetailWithScore.setUserId(BaseContext.getCurrentId().intValue());
            // 定义插入answerDetailWithScore的方法
            try {
                exampaperMapper.insertAnswerDetailWithScore(answerDetailWithScore);
            }catch (Exception e){
                e.printStackTrace();
            }
            // 添加到结果列表中
            //answerDetailsWithScores.add(answerDetailWithScore);

        }
    }

    @Transactional
    public void deleteSJ(List<Long> ids) {
        //删除试卷表中的数据
        for (Long id : ids) {
            exampaperMapper.deleteBySjId(id);//删除试卷表中数据
            exampaperMapper.deleteEx_Que(id.intValue());//删除试卷题目关联表数据
        }


    }

    //用户查询答题记录
    public Result<AnswerRecordVO> getAnswerDetails(Integer exampaperId) {
        Long currentId = BaseContext.getCurrentId();
        List<Integer> aa = exampaperMapper.getOrNo(exampaperId,currentId);
        if(aa.isEmpty()){
            throw new OrderBusinessException(MessageConstant.NOT_IS_EXIST);
        }
        List<AnswerVO> answerVOList = exampaperMapper.getAnswerDetails(currentId,exampaperId);
        Exampaper exampaper = exampaperMapper.getExampaperText(exampaperId);
        int userScore = exampaperMapper.userScore(exampaperId,currentId);
        AnswerRecordVO answerRecordVO = new AnswerRecordVO();
        answerRecordVO.setUserScore(userScore);
        answerRecordVO.setExampaperName(exampaper.getExampaperName());
        answerRecordVO.setExampaperMyscore(exampaper.getExampaperMyscore());
        answerRecordVO.setAnswerVOList(answerVOList);
        return Result.success(answerRecordVO);
    }


}
