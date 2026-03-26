package com.pcy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pcy.constant.MessageConstant;
import com.pcy.constant.StatusConstant;
import com.pcy.context.BaseContext;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.LoginDTO;
import com.pcy.dto.RegisterDTO;
import com.pcy.entity.Admin;
import com.pcy.entity.Teacher;
import com.pcy.entity.TeacherScore;
import com.pcy.entity.User;
import com.pcy.exception.AccountNotFoundException;
import com.pcy.exception.BaseException;
import com.pcy.exception.DeletionNotAllowedException;
import com.pcy.exception.PasswordErrorException;
import com.pcy.mapper.UserMapper;
import com.pcy.result.PageResult;
import com.pcy.service.UserService;
import com.pcy.vo.OrderRankVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(LoginDTO loginDTO) {
        String username = loginDTO.getUsername();
        String password = loginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        User user = userMapper.getByUsername(username);

        //2、处理各种异常情况（用户名不存在、密码不对）
        if (user == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //密码比对
        //需要进行md5加密，然后再进行比对
       // password = DigestUtils.md5DigestAsHex(password.getBytes());
        log.info(password);
        if (!password.equals(user.getPassword())){
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        //3、返回实体对象
        return user;
    }

    @Override
    public Teacher teacherLogin(LoginDTO loginDTO) {
        String username = loginDTO.getUsername();
        String password = loginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Teacher teacher = userMapper.getByTusername(username);

        //2、处理各种异常情况（用户名不存在、密码不对）
        if (teacher == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //密码比对
        //需要进行md5加密，然后再进行比对
       // password = DigestUtils.md5DigestAsHex(password.getBytes());
        log.info(password);
        if (!password.equals(teacher.getTPassword())){
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        //3、返回实体对象
        return teacher;
    }

    /**
     * 用户注册
     * @param registerDTO
     */
    public void userRegister(RegisterDTO registerDTO) {
        registerDTO.setCreateTime(LocalDate.now());
      //  registerDTO.setPassword(DigestUtils.md5DigestAsHex(registerDTO.getPassword().getBytes()));
        userMapper.userRegister(registerDTO);
    }

    @Override
    public void teacherRegister(RegisterDTO registerDTO) {
        registerDTO.setCreateTime(LocalDate.now());
       // registerDTO.setPassword(DigestUtils.md5DigestAsHex(registerDTO.getPassword().getBytes()));
        userMapper.teacherRegister(registerDTO);
    }

    /**
     * 用户分页查询
     * @param adminPageQueryDTO
     * @return
     */
    public PageResult userPageQuery(AdminPageQueryDTO adminPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(adminPageQueryDTO.getPage(),adminPageQueryDTO.getPageSize());
        Page<User> page = userMapper.pageQuery1(adminPageQueryDTO);
        long total = page.getTotal();
        List<User> records = page.getResult();
        return new PageResult(total,records);
    }

    /**
     * 咨询师分页查询
     * @param adminPageQueryDTO
     * @return
     */
    public PageResult teacherPageQuery(AdminPageQueryDTO adminPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(adminPageQueryDTO.getPage(),adminPageQueryDTO.getPageSize());
        Page<Teacher> page = userMapper.pageQuery2(adminPageQueryDTO);
        long total = page.getTotal();
        List<Teacher> records = page.getResult();
        return new PageResult(total,records);
    }

    /**
     * 批量删除用户
     * @param ids
     */
    public void deleteUserBatch(List<Long> ids) {

        //删除用户表中的数据
        for (Long id : ids) {
            userMapper.deleteByUserId(id);
        }
    }

    /**
     * 批量删除咨询师
     * @param ids
     */
    public void deleteTeacherBatch(List<Long> ids) {
        //判断当前咨询师状态是否启用---status启用（状态为1）禁止删除
        for (Long id : ids) {
            Teacher teacher = userMapper.getById(id);
            if(teacher.getStatus() == StatusConstant.ENABLE){
                throw new DeletionNotAllowedException(MessageConstant.TEACHER_ON_ENABLE);
            }
        }
        //删除咨询师表中的数据
        for (Long id : ids) {
            userMapper.deleteByTeacherId(id);
        }
    }

    /**
     * 批量删除管理员
     * @param ids
     */
    public void deleteAdminBatch(List<Long> ids) {
        //判断当前账户是否是超级管理员，超级管理员禁止删除
        for (Long id : ids) {
            Admin admin = userMapper.getByIdAdmin(id);
            if(admin.getRole() == StatusConstant.Admin){
                throw new DeletionNotAllowedException(MessageConstant.ACCOUNT_ADMIN);
            }
        }
        //删除管理员表中的数据
        for (Long id : ids) {
            userMapper.deleteByAdminId(id);
        }
    }


    @Override
    public User getByUserId() {
        int id = BaseContext.getCurrentId().intValue();
        User user = userMapper.getByUserId(id);
        // 使用replace方法将双反斜杠替换为单反斜杠
//        String photo= user.getPhoto().replace("\\\\", "\\");
//        user.setPhoto(photo);
        return user;
    }

    @Override
    public Teacher getByTeacherId() {
        int id = BaseContext.getCurrentId().intValue();
        Teacher teacher = userMapper.getByTeacherId(id);
        // 使用replace方法将双反斜杠替换为单反斜杠
       // String photo= teacher.getTPhoto().replace("\\\\", "\\");
    //    teacher.setTPhoto(photo);
        return teacher;
    }

    /**
     * 更新用户信息
     * @param user
     */
    public void updateUser(User user) {
        Long currentId = BaseContext.getCurrentId();
        String username = userMapper.selectById(currentId);
        if(!username.equals(user.getUserName())) {
            if (user.getUserName() != null && !user.getUserName().trim().isEmpty()) {
                if (userMapper.queryUsername(user.getUserName()) != null) {
                    throw new BaseException(MessageConstant.USERNAME_IS_USE);
                }
            }
        }
        if(user.getPassword() != null&& !user.getPassword().trim().isEmpty()){
           // user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        }
        String sex = user.getSex();
        if(sex != null && !sex.isEmpty()) {
            if (sex.equals("女") || sex.equals("男")) {
                if (sex.equals("女")) {
                    user.setSex("0");
                } else {
                    user.setSex("1");
                }
            }
        }
        user.setUserId(BaseContext.getCurrentId());
        userMapper.updateUser(user);
    }

    /**
     * 更新咨询师信息
     * @param teacher
     */
    public void updateTeacher(Teacher teacher) {

        Long currentId = BaseContext.getCurrentId();
        String username = userMapper.selectByteaId(currentId);
        if(!username.equals(teacher.getTNickname())) {
            if (teacher.getTNickname() != null && !teacher.getTNickname().trim().isEmpty()) {
                if (userMapper.queryTnickname(teacher.getTNickname()) != null) {
                    throw new BaseException(MessageConstant.USERNAME_IS_USE);
                }
            }
        }

        if(teacher.getTPassword() != null&& !teacher.getTPassword().trim().isEmpty()){
           // teacher.setTPassword(DigestUtils.md5DigestAsHex(teacher.getTPassword().getBytes()));
        }
        String sex = teacher.getTSex();
        if(sex != null && !sex.isEmpty()) {
            if (sex.equals("女") || sex.equals("男")) {
                if (sex.equals("女")) {
                    teacher.setTSex("0");
                } else {
                    teacher.setTSex("1");
                }
            }
        }
        teacher.setTId(BaseContext.getCurrentId().intValue());
        userMapper.updateTeacher(teacher);
    }

    /**
     * 用户给咨询师评分
     * @param teacherScore
     */
    public void updateTeacherScore(TeacherScore teacherScore) {
        double score = teacherScore.getScore();
        if (score < 0 || score > 10) {
            throw new BaseException(MessageConstant.ZERO_TO_TEN);
        }
        int status = userMapper.getStatus(teacherScore.getOrderNumber());
        if(status != 1){
            throw new BaseException(MessageConstant.STATUS_FALSE);
        }
        if(userMapper.getScore(teacherScore.getOrderNumber())!=null){
            throw new BaseException(MessageConstant.SCORE_IS_EXIST);
        }
        teacherScore.setUserId(BaseContext.getCurrentId().intValue());
        userMapper.updateTeacherScore(teacherScore);
    }

    /**
     * 查询咨询师排行榜
     * @return
     */
    public List<OrderRankVO> getTeacherRatingRanking() {
        List<Map<String, Object>> results = userMapper.findTeacherAverageRatings();
        List<OrderRankVO> ranking = new ArrayList<>();

        for (Map<String, Object> result : results) {
            String teacherName = (String) result.get("teacherName");
            Double score = (Double) result.get("score");
            OrderRankVO orderRankVO = new OrderRankVO();
            orderRankVO.setTeacherName(teacherName);
            orderRankVO.setScore(score);
            ranking.add(orderRankVO);
        }

        return ranking;
    }

    /**
     * 启用咨询师分页查询
     * @param adminPageQueryDTO
     * @return
     */
    public PageResult selectAllTeacher(AdminPageQueryDTO adminPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(adminPageQueryDTO.getPage(),adminPageQueryDTO.getPageSize());
        Page<Teacher> page = userMapper.selectAllTeacher(adminPageQueryDTO);
        long total = page.getTotal();
        List<Teacher> records = page.getResult();
        return new PageResult(total,records);
    }

    /**
     * 查询用户是否存在
     * @param registerDTO
     * @return
     */
    public Object queryUserByAccount(RegisterDTO registerDTO) {
        return userMapper.queryUserByAccount(registerDTO);
    }

    @Override
    public Object queryUserByTaccount(RegisterDTO registerDTO) {
        return userMapper.queryUserByTaccount(registerDTO);
    }


}
