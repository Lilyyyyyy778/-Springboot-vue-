package com.pcy.controller.user;

import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.ExampaperPageQueryDTO;
import com.pcy.dto.UserScoreDTO;
import com.pcy.entity.UserScore;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.UserScoreService;
import com.pcy.vo.UserCoreVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user/score")
@Api(tags = "用户档案接口")
public class UserScoreController {

    @Autowired
    private UserScoreService userScoreService;

    //教师给用户等级
    @ApiOperation("评等级")
    @PostMapping("/insert")
    public Result userInScore(@RequestBody UserScoreDTO userScoreDTO){
        return userScoreService.userInScore(userScoreDTO);
    }
    //分页查询所有
    @PostMapping("/pageList")
    @ApiOperation("试卷分页查询")
    public Result<PageResult> pageList(@RequestBody AdminPageQueryDTO adminPageQueryDTO){
        PageResult pageResult = userScoreService.pageQuery(adminPageQueryDTO);
        return Result.success(pageResult);
    }
    //根据id删除

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除")
    public Result delete(@PathVariable Integer id){
        userScoreService.deleteById(id);
        return Result.success();
    }
    //根据id查详细
    @GetMapping("/{id}")
    @ApiOperation("查询")
    public Result<UserCoreVO> getById(@PathVariable Integer id){
        UserCoreVO userCoreVO = userScoreService.getById(id);
        return Result.success(userCoreVO);
    }


}
