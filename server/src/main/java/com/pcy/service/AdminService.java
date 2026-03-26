package com.pcy.service;

import com.pcy.dto.AdminLoginDTO;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Admin;
import com.pcy.result.PageResult;


public interface AdminService {

    /**
     * 管理员登录
     * @param
     * @return
     */
    Admin login(AdminLoginDTO adminLoginDTO);

    /**
     * 新增管理员
     * @param admin
     */
    void save(Admin admin);

    /**
     * 管理员分页查询
     * @param adminPageQueryDTO
     * @return
     */
    PageResult pageQuery(AdminPageQueryDTO adminPageQueryDTO);

    void updateAdmin(Admin admin);
}
