package com.pcy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pcy.constant.MessageConstant;
import com.pcy.constant.PasswordConstant;
import com.pcy.dto.AdminLoginDTO;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Admin;
import com.pcy.exception.AccountNotFoundException;
import com.pcy.exception.PasswordErrorException;
import com.pcy.mapper.AdminMapper;
import com.pcy.result.PageResult;
import com.pcy.service.AdminService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    /**
     * 员工登录
     *
     * @param adminLoginDTO
     * @return
     */
    public Admin login(AdminLoginDTO adminLoginDTO) {
        String username = adminLoginDTO.getUsername();
        String password = adminLoginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Admin admin = adminMapper.getByUsername(username);

        //2、处理各种异常情况（用户名不存在、密码不对）
        if (admin == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //密码比对
        // 需要进行md5加密，然后再进行比对
        //password = DigestUtils.md5DigestAsHex(password.getBytes());
        log.info(password);
        if (!password.equals(admin.getAdminPwd())){
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
//        if (admin.getStatus() == StatusConstant.DISABLE) {
//            //账号被锁定
//            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
//        }
        //3、返回实体对象
        return admin;
    }

    /**
     * 新增管理员
     * @param admin
     */
    public void save(Admin admin) {
        //设置默认密码123456并md5加密
//        if(admin.getAdminPwd() == null && admin.getAdminPwd().trim().isEmpty()){
//            admin.setAdminPwd(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
//        }
        String pwd = admin.getAdminPwd();
        if (pwd == null || (pwd.trim().isEmpty())) {
           // admin.setAdminPwd(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
        }else{
           // admin.setAdminPwd(DigestUtils.md5DigestAsHex(admin.getAdminPwd().getBytes()));
        }
        String sex = admin.getSex();
        if(sex.equals("女")||sex.equals("男")){
            if(sex.equals("女")){
                admin.setSex("0");
            }else {
                admin.setSex("1");
            }
        }

        admin.setAddTime(LocalDateTime.now());
        admin.setRole(1);
        adminMapper.insert(admin);
    }

    /**
     * 管理员分页查询
     * @param adminPageQueryDTO
     * @return
     */
    public PageResult pageQuery(AdminPageQueryDTO adminPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(adminPageQueryDTO.getPage(),adminPageQueryDTO.getPageSize());
        Page<Admin> page = adminMapper.pageQuery(adminPageQueryDTO);
        long total = page.getTotal();
        List<Admin> records = page.getResult();
        return new PageResult(total,records);
    }

    /**
     * 更新管理员信息
     * @param admin
     */
    public void updateAdmin(Admin admin) {
        if(admin.getAdminPwd() != null&& !admin.getAdminPwd().trim().isEmpty()){
            //admin.setAdminPwd(DigestUtils.md5DigestAsHex(admin.getAdminPwd().getBytes()));
        }
        String sex = admin.getSex();
        if(sex.equals("女")||sex.equals("男")){
            if(sex.equals("女")){
                admin.setSex("0");
            }else {
                admin.setSex("1");
            }
        }
        adminMapper.updateAdmin(admin);
    }

}
