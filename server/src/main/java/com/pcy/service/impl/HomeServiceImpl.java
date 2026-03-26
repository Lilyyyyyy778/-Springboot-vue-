package com.pcy.service.impl;

import com.pcy.context.BaseContext;
import com.pcy.entity.Exampaper;
import com.pcy.entity.Teacher;
import com.pcy.entity.User;
import com.pcy.mapper.HomeMapper;
import com.pcy.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author：Mr.H
 * @date: 2024/4/1
 * @email: 3322506527@qq.com
 **/
@Service
public class HomeServiceImpl implements HomeService {

    @Autowired
    private HomeMapper homeMapper;

    @Override
    public List<Teacher> queryAllTeacher() {
        return homeMapper.queryAllTeacher();
    }

    @Override
    public List<Exampaper> queryExampaper() {
        return homeMapper.queryExampaper();
    }

    @Override
    public User queryUserById() {
        int userId = BaseContext.getCurrentId().intValue();
        return homeMapper.queryUserById(userId);
    }
}
