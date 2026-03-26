package com.pcy.controller.user;

import com.pcy.constant.JwtClaimsConstant;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.LoginDTO;
import com.pcy.dto.RegisterDTO;
import com.pcy.entity.Admin;
import com.pcy.entity.Teacher;
import com.pcy.entity.TeacherScore;
import com.pcy.entity.User;
import com.pcy.properties.JwtProperties;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.UserService;
import com.pcy.utils.JwtUtil;
import com.pcy.vo.LoginVO;
import com.pcy.vo.OrderRankVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/user")
@Api(tags = "用户相关接口")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 用户登录
     * @param loginDTO
     * @return
     */
    @ApiOperation("用户登录")
    @PostMapping("/user/login")
    public Result<LoginVO> login(@RequestBody LoginDTO loginDTO) {

        User user = userService.login(loginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, user.getUserId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        LoginVO loginVO = LoginVO.builder()
                .id(user.getUserId())
                .nikeName(user.getUserName())
                .name(user.getName())
                .role(user.getRole())
                .photo(user.getPhoto())
                .token(token)
                .build();

        return Result.success(loginVO);
    }

    /**
     * 咨询师登录
     * @param loginDTO
     * @return
     */
    @ApiOperation("咨询师登录")
    @PostMapping("/teacher/login")
    public Result<LoginVO> teacherLogin(@RequestBody LoginDTO loginDTO) {

        Teacher teacher = userService.teacherLogin(loginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, teacher.getTId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        LoginVO loginVO = LoginVO.builder()
                .id(teacher.getTId().longValue())
                .nikeName(teacher.getTNickname())
                .name(teacher.getTName())
                .role(teacher.getRole())
                .photo(teacher.getTPhoto())
                .token(token)
                .build();

        return Result.success(loginVO);
    }

    /**
     * 注册用户
     * @param registerDTO
     * @return
     */
    @PostMapping("/user/register")
    @ApiOperation("注册用户")
    public Result register(@RequestBody RegisterDTO registerDTO){
        if(userService.queryUserByAccount(registerDTO)!=null){
            return Result.error("用户已存在");
        }
        if(registerDTO.getPassword() == null && registerDTO.getUsername() == null){
            return Result.error("请正确填写用户名和密码");
        }
        userService.userRegister(registerDTO);
        return Result.success("注册成功");
    }

    /**
     * 注册咨询师
     * @param registerDTO
     * @return
     */
    @PostMapping("/teacher/register")
    @ApiOperation("注册咨询师")
    public Result tRegister(@RequestBody RegisterDTO registerDTO){
        if(userService.queryUserByTaccount(registerDTO)!=null){
            return Result.error("用户已存在");
        }
        if(registerDTO.getPassword() == null && registerDTO.getUsername() == null){
            return Result.error("请正确填写用户名和密码");
        }
        userService.teacherRegister(registerDTO);
        return Result.success("注册成功");
    }

    /**
     * 用户信息回显
     * @return
     */
    @GetMapping("/user/byUserId")
    @ApiOperation("用户信息回显")
    public Result<User> getByUserId(){
        User user = userService.getByUserId();
        return Result.success(user);
    }

    /**
     * 咨询师信息回显
     * @return
     */
    @GetMapping("/teacher/byTeacherId")
    @ApiOperation("咨询师信息回显")
    public Result<Teacher> getByTeacherId(){
        Teacher teacher = userService.getByTeacherId();
        return Result.success(teacher);
    }

    /**
     * 更新用户信息
     * @param user
     * @return
     */
    @PutMapping("/update/user")
    @ApiOperation("更新用户信息")
    public Result updateUser(@RequestBody User user){
        userService.updateUser(user);
        return Result.success();
    }

    /**
     * 更新咨询师信息
     * @param teacher
     * @return
     */
    @PutMapping("/update/teacher")
    @ApiOperation("更新咨询师信息")
    public Result updateTeacher(@RequestBody Teacher teacher){
        userService.updateTeacher(teacher);
        return Result.success();
    }

    /**
     * 用户给咨询师评分
     * @param teacherScore
     * @return
     */
    @PutMapping("/update/teacherScore")
    @ApiOperation("用户给咨询师评分")
    public Result updateTeacherScore(@RequestBody TeacherScore teacherScore){
        userService.updateTeacherScore(teacherScore);
        return Result.success();
    }

    @GetMapping("/teacher/teacherRanking")
    @ApiOperation("咨询师排行榜")
    public Result<List<OrderRankVO>> orderScoreRank(){
        List<OrderRankVO> ranking = userService.getTeacherRatingRanking();
        return Result.success(ranking);
    }

    /**
     * 咨询师分页查询(状态为启用)
     * @param adminPageQueryDTO
     * @return
     */
    @PostMapping("/teacher/page")
    @ApiOperation("启用咨询师分页查询")
    public Result<PageResult> selectAllTeacher(AdminPageQueryDTO adminPageQueryDTO){
        PageResult pageResult = userService.selectAllTeacher(adminPageQueryDTO);
        return Result.success(pageResult);
    }

}
