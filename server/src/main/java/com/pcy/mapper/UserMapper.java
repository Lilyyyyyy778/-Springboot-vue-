package com.pcy.mapper;

import com.github.pagehelper.Page;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.LoginDTO;
import com.pcy.dto.RegisterDTO;
import com.pcy.entity.Admin;
import com.pcy.entity.Teacher;
import com.pcy.entity.TeacherScore;
import com.pcy.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {

    @Select("select * from `user` where username = #{username}")
    User getByUsername(String username);

    @Select("select * from `teacher` where t_nickname = #{username}")
    Teacher getByTusername(String username);

    @Insert("INSERT INTO `user` (`username`, `password`, `create_time`, `role`) VALUES (#{username}, #{password}, #{createTime}, 3)")
    void userRegister(RegisterDTO registerDTO);

    @Insert("INSERT INTO `teacher` (`t_nickname`, `t_password`, `create_time`, `role`,status) VALUES (#{username}, #{password}, #{createTime}, 2,1)")
    void teacherRegister(RegisterDTO registerDTO);

    @Select("select * from `user` where username = #{username}")
    Object queryUserByAccount(RegisterDTO registerDTO);

    @Select("select * from `teacher` where t_nickname = #{username}")
    Object queryUserByTaccount(RegisterDTO registerDTO);

    Page<User> pageQuery1(AdminPageQueryDTO adminPageQueryDTO);

    Page<Teacher> pageQuery2(AdminPageQueryDTO adminPageQueryDTO);

    @Select("select * from `teacher` where t_id = #{id}")
    Teacher getById(Long id);

    @Delete("delete from `teacher` where t_id = #{id}")
    void deleteByTeacherId(Long id);

    @Delete("delete from `user` where user_id = #{id}")
    void deleteByUserId(Long id);

    @Delete("delete from `admin` where admin_id = #{id}")
    void deleteByAdminId(Long id);

    @Select("select * from `user` where user_id = #{id}")
    User getByUserId(int id);

    @Select("select * from `teacher` where t_id = #{id}")
    Teacher getByTeacherId(int id);

    void updateUser(User user);

    void updateTeacher(Teacher teacher);

    @Select("select * from `teacher` where t_nickname = #{username}")
    Object queryTnickname(String tNickname);

    @Select("select * from `user` where username = #{userName}")
    Object queryUsername(String userName);

    @Select("select yue_status from teacher_order where order_number = #{orderNumber}")
    int getStatus(String orderNumber);

    void updateTeacherScore(TeacherScore teacherScore);

    @Select("select score from teacher_score where order_number = #{orderNumber}")
    Object getScore(String orderNumber);

    List<Map<String, Object>> findTeacherAverageRatings();

    Page<Teacher> selectAllTeacher(AdminPageQueryDTO adminPageQueryDTO);

    @Select("select * from `admin` where admin_id = #{id}")
    Admin getByIdAdmin(Long id);

    @Select("select username from user where user_id = #{currentId}")
    String selectById(Long currentId);

    @Select("select t_nickname from teacher where `t_id`= #{currentId}")
    String selectByteaId(Long currentId);
}
