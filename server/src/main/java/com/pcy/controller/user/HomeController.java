package com.pcy.controller.user;

import com.pcy.entity.Exampaper;
import com.pcy.entity.Teacher;
import com.pcy.entity.User;
import com.pcy.result.Result;
import com.pcy.service.HomeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/user/data")
@Api(tags = "用户端主页面")
public class HomeController {

    @Autowired
    private HomeService homeService;

    @GetMapping("/user/home")
    @ResponseBody
    @ApiOperation("查询用户home界面数据")
    public Result goToUserHome(){
        List<Teacher> Teachers = homeService.queryAllTeacher();
        List<Exampaper> Exampapers = homeService.queryExampaper();
        User user = homeService.queryUserById();
        Map<String,Object> data=new HashMap<>();
        data.put("Teachers",Teachers);
        data.put("Exampapers",Exampapers);
        data.put("user",user);
//        data.put("usersNum",users.size());
//        data.put("articlesNum",articles.size());
//        data.put("orderNum",orders.size());
//        data.put("total",systemMessages.size());
        return Result.success(data);
    }
//
//    @GetMapping("/teacher/home")
//    @ResponseBody
//    @ApiOperation("查询咨询师home界面数据")
//    public Result goToTeacherHome(){
        //咨询师个人信息，预约信息（只展示今天和之后的），


//        List<Teacher> Teachers = homeService.queryAllTeacher();
//        List<Exampaper> Exampapers = homeService.queryExampaper();
//        User user = homeService.queryUserById();
//        Map<String,Object> data=new HashMap<>();
//        data.put("Teachers",Teachers);
//        data.put("Exampapers",Exampapers);
//        data.put("user",user);
//        return Result.success(data);
//    }
}
