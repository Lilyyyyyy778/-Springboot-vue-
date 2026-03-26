package com.pcy.controller.admin;

import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.QuestionPageQueryDTO;
import com.pcy.entity.Question;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.QuestionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/admin/question")
@Api(tags ="试题相关")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    /**
     * 添加试题
     * @param question
     * @return
     */
    @PostMapping("/insert")
    @ApiOperation("新增试题")
    public Result inquestion(@RequestBody Question question){
        questionService.inquestion(question);
        return Result.success();
    }

    /**
     * 试题分页查询
     * @param questionPageQueryDTO
     * @return
     */
    @PostMapping
    @ApiOperation("试题分页查询")
    public Result<PageResult> page(@RequestBody QuestionPageQueryDTO questionPageQueryDTO){
        PageResult pageResult = questionService.pageQuery(questionPageQueryDTO);
        return Result.success(pageResult);
    }

    @DeleteMapping("/deleteTM")
    @ApiOperation("批量删除题目")
    public Result deleteTM(@RequestParam List<Long> ids){
        questionService.deleteTM(ids);
        return Result.success();
    }
}
