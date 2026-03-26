package com.pcy.mapper;

import com.github.pagehelper.Page;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Admin;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper {

    /**
     * 根据用户名查询员工
     * @param username
     * @return
     */
    @Select("select * from admin where admin_name = #{username}")
    Admin getByUsername(String username);

    /**
     * 新增管理员
     * @param admin
     */
    @Insert("insert into admin (admin_name,admin_pwd,name,sex,phone,add_time,role)" +
            "values (#{adminName},#{adminPwd},#{name},#{sex},#{phone},#{addTime},#{role})")
    void insert(Admin admin);

    /**
     * 分页查询
     * @param adminPageQueryDTO
     * @return
     */
    Page<Admin> pageQuery(AdminPageQueryDTO adminPageQueryDTO);

    void updateAdmin(Admin admin);
}
