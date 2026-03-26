package com.pcy.service;

import com.pcy.entity.Exampaper;
import com.pcy.entity.Teacher;
import com.pcy.entity.User;

import java.util.List;

public interface HomeService {
    List<Teacher> queryAllTeacher();

    List<Exampaper> queryExampaper();

    User queryUserById();
}
