package com.pcy.service;

import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.LoginDTO;
import com.pcy.dto.RegisterDTO;
import com.pcy.entity.Admin;
import com.pcy.entity.Teacher;
import com.pcy.entity.TeacherScore;
import com.pcy.entity.User;
import com.pcy.result.PageResult;
import com.pcy.vo.OrderRankVO;

import java.util.List;

public interface UserService {
    User login(LoginDTO loginDTO);

    Teacher teacherLogin(LoginDTO loginDTO);

    void userRegister(RegisterDTO registerDTO);

    Object queryUserByAccount(RegisterDTO registerDTO);

    Object queryUserByTaccount(RegisterDTO registerDTO);

    void teacherRegister(RegisterDTO registerDTO);

    PageResult userPageQuery(AdminPageQueryDTO adminPageQueryDTO);

    PageResult teacherPageQuery(AdminPageQueryDTO adminPageQueryDTO);

    void deleteUserBatch(List<Long> ids);

    void deleteTeacherBatch(List<Long> ids);

    void deleteAdminBatch(List<Long> ids);

    User getByUserId();

    Teacher getByTeacherId();

    void updateUser(User user);

    void updateTeacher(Teacher teacher);

    void updateTeacherScore(TeacherScore teacherScore);

    List<OrderRankVO> getTeacherRatingRanking();

    PageResult selectAllTeacher(AdminPageQueryDTO adminPageQueryDTO);
}
