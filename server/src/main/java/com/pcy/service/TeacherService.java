package com.pcy.service;

import com.pcy.dto.StatusUpdateDTO;
import com.pcy.dto.TeacherDTO;
import com.pcy.entity.Teacher;

public interface TeacherService {

    /**
     * 启用禁用咨询师账号
     */
    void startOrStop(StatusUpdateDTO statusUpdateDTO);

    /**
     * 根据id查询咨询师信息
     * @param tId
     * @return
     */
    Teacher getById(Integer tId);

    /**
     * 编辑咨询师信息
     * @param teacherDTO
     */
    void update(TeacherDTO teacherDTO);
}
