package com.pcy.controller.admin;

import com.pcy.dto.ExampaperPageQueryDTO;
import com.pcy.dto.QuestionPageQueryDTO;
import com.pcy.entity.Exampaper;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.ExampaperService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController("adminExampaperController")
@RequestMapping("/admin/exampaper")
@Api(tags ="试卷相关接口")
public class ExampaperController {

    @Autowired
    private ExampaperService exampaperService;

    /**
     * 新增试题卷
     * @param exampaper
     * @return
     */
    @ApiOperation("新增试卷")
    @PostMapping("/edit")
    public Result exampaperEdit(@RequestBody Exampaper exampaper){
        exampaperService.exampaperEdit(exampaper);
        return Result.success();
    }

    /**
     * 试卷分页查询
     * @param exampaperPageQueryDTO
     * @return
     */
    @PostMapping
    @ApiOperation("试卷分页查询")
    public Result<PageResult> page(@RequestBody ExampaperPageQueryDTO exampaperPageQueryDTO){
        PageResult pageResult = exampaperService.pageQuery(exampaperPageQueryDTO);
        return Result.success(pageResult);
    }

    @DeleteMapping("/deleteSJ")
    @ApiOperation("批量删除试卷")
    public Result deleteSJ(@RequestParam List<Long> ids){
        exampaperService.deleteSJ(ids);
        return Result.success();
    }
}
