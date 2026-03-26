package com.pcy.mapper;

import com.pcy.entity.Exampaper;
import com.pcy.entity.Teacher;
import com.pcy.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HomeMapper {
    List<Teacher> queryAllTeacher();

    List<Exampaper> queryExampaper();

    User queryUserById(int userId);

}
