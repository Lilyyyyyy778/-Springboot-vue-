package com.pcy.controller.admin;

import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController("AdminUserController")
@RequestMapping("/admin")
@Api(tags = "管理端管理用户相关接口")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户分页查询
     * @param adminPageQueryDTO
     * @return
     */
    @PostMapping("/user/page")
    @ApiOperation("用户分页查询")
    public Result<PageResult> page1(@RequestBody AdminPageQueryDTO adminPageQueryDTO){
        PageResult pageResult = userService.userPageQuery(adminPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 咨询师分页查询
     * @param adminPageQueryDTO
     * @return
     */
    @PostMapping("/teacher/page")
    @ApiOperation("咨询师分页查询")
    public Result<PageResult> page2(@RequestBody AdminPageQueryDTO adminPageQueryDTO){
        PageResult pageResult = userService.teacherPageQuery(adminPageQueryDTO);
        return Result.success(pageResult);
    }

    @DeleteMapping("/user")
    @ApiOperation("批量删除用户")
    public Result deleteUser(@RequestParam List<Long> ids){
        userService.deleteUserBatch(ids);
        return Result.success();
    }
    @DeleteMapping("/teacher")
    @ApiOperation("批量删除咨询师")
    public Result deleteTeacher(@RequestParam List<Long> ids){
        userService.deleteTeacherBatch(ids);
        return Result.success();
    }
    @DeleteMapping("/admin/delete")
    @ApiOperation("批量删除管理员")
    public Result deleteAdmin(@RequestParam List<Long> ids){
        userService.deleteAdminBatch(ids);
        return Result.success();
    }

}
