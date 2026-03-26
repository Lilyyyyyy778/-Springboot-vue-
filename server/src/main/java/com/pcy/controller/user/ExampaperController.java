package com.pcy.controller.user;

import com.pcy.context.BaseContext;
import com.pcy.dto.ExamPaperSubmitDTO;
import com.pcy.result.Result;
import com.pcy.service.ExampaperService;
import com.pcy.vo.AnswerRecordVO;
import com.pcy.vo.ExampaperQuestionVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;


@RestController("userExampaperController")
@RequestMapping("/user/exampaper")
@Api(tags ="试卷相关接口")
public class ExampaperController {

    @Autowired
    private ExampaperService exampaperService;

    /**
     * 试卷详细查询
     * @param exampaperId
     * @return
     */
    @GetMapping("/{exampaperId}")
    @ApiOperation("试卷详细查询")
    public Result<ExampaperQuestionVO> getExampaper(@PathVariable Integer exampaperId){
        ExampaperQuestionVO exampaperQuestionVO = exampaperService.getExampaper(exampaperId);
        return Result.success(exampaperQuestionVO);
    }

    @ApiOperation("提交答案")
    @PostMapping("/answerSubmit/{exampaperId}")
    public Result answerSubmit(@PathVariable Integer exampaperId,
                               //@PathVariable String queId,
                               @RequestBody Map<String, String> userAnswers) {
        //User user = getCurrentUser();
      //  Long currentId = BaseContext.getCurrentId();

        // 假设userAnswers的键是题目ID
        List<String> questionIds = new ArrayList<>(userAnswers.keySet());
        exampaperService.answerSubmit(exampaperId,questionIds,userAnswers);
        return Result.success();
    }

    @GetMapping("/AnswerDetail/{exampaperId}")
    @ApiOperation("答题记录查询")
    public Result<AnswerRecordVO> getAnswerDetails(@PathVariable Integer exampaperId){

        return exampaperService.getAnswerDetails(exampaperId);
    }

}
