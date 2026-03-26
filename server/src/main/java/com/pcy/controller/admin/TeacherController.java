package com.pcy.controller.admin;

import com.pcy.dto.StatusUpdateDTO;
import com.pcy.dto.TeacherDTO;
import com.pcy.entity.Teacher;
import com.pcy.result.Result;
import com.pcy.service.TeacherService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/admin/teacher")
@Slf4j
@Api(tags = "咨询师相关接口")
public class TeacherController {

    @Autowired
    public TeacherService teacherService;
    /**
     * 启用禁用咨询师账号
     * @return
     */
    @PostMapping("/status")
    @ApiOperation("启用禁用咨询师账号")
    public Result startOrStop(@RequestBody StatusUpdateDTO statusUpdateDTO){
        teacherService.startOrStop(statusUpdateDTO);
        return Result.success();
    }

    @PutMapping("/{tId}")
    @ApiOperation("根据id查询咨询师信息")
    public Result<Teacher> getById(@PathVariable Integer tId){

        Teacher teacher= teacherService.getById(tId);
        return Result.success(teacher);
    }

    @PutMapping
    @ApiOperation("编辑咨询师信息")
    public Result update(@RequestBody TeacherDTO teacherDTO){
        teacherService.update(teacherDTO);
        return Result.success();
    }

}
