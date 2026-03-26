package com.pcy.controller.admin;

import com.pcy.dto.AdminLoginDTO;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Admin;
import com.pcy.properties.JwtProperties;
import com.pcy.constant.JwtClaimsConstant;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.AdminService;
import com.pcy.utils.JwtUtil;
import com.pcy.vo.AdminLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 人员管理
 */
@RestController
@RequestMapping("/admin")
@Slf4j
@Api(tags = "管理员相关接口")
//@CrossOrigin(origins = "*",allowedHeaders = "*",exposedHeaders = "*",methods ={RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT},allowCredentials = "true")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param adminLoginDTO
     * @return
     */
    @ApiOperation("管理员登录")
    @PostMapping("/login")
    public Result<AdminLoginVO> login(@RequestBody AdminLoginDTO adminLoginDTO) {
        log.info("管理员登录：{}", adminLoginDTO);

        Admin admin = adminService.login(adminLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, admin.getAdminId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        AdminLoginVO adminLoginVO = AdminLoginVO.builder()
                .adminId(admin.getAdminId())
                .adminName(admin.getAdminName())
                .name(admin.getName())
                .role(admin.getRole())
                .token(token)
                .build();

        return Result.success(adminLoginVO);
    }

    /**
     * 退出
     *
     * @return
     */
    @ApiOperation("管理员退出")
    @PostMapping("/logout")
    public Result<String> logout() {
        return Result.success();
    }

    /**
     * 新增管理员
     * @param admin
     * @return
     */
    @PostMapping("/admin")
    @ApiOperation("新增管理员")
    public Result save(@RequestBody Admin admin){
        adminService.save(admin);
        return Result.success();
    }

    /**
     * 管理员分页查询
     * @param adminPageQueryDTO
     * @return
     */
    @PostMapping("/admin/page")
    @ApiOperation("管理员分页查询")
    public Result<PageResult> page(@RequestBody AdminPageQueryDTO adminPageQueryDTO){
        PageResult pageResult = adminService.pageQuery(adminPageQueryDTO);
        return Result.success(pageResult);
    }

    @PutMapping("/update/admin")
    @ApiOperation("更新管理员信息")
    public Result updateAdmin(@RequestBody Admin admin){
        adminService.updateAdmin(admin);
        return Result.success("更新成功");
    }

}
