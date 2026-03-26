package com.pcy.service.impl;

import com.pcy.dto.StatusUpdateDTO;
import com.pcy.dto.TeacherDTO;
import com.pcy.entity.Teacher;
import com.pcy.mapper.TeacherMapper;
import com.pcy.service.TeacherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
@Slf4j
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    public TeacherMapper teacherMapper;

    /**
     * 启用禁用咨询师账号
     */
    public void startOrStop(StatusUpdateDTO statusUpdateDTO) {
//
//        Teacher teacher = new Teacher();
//        teacher.setStatus(statusUpdateDTO.getStatus());
//        teacher.setTId(statusUpdateDTO.getTId());
        Integer status = statusUpdateDTO.getStatus();
        Integer tId = statusUpdateDTO.getTId();

        teacherMapper.updateById(status,tId);
//        teacherMapper.update(status,tId);
    }

    /**
     *
     * 根据id查询咨询师信息
     * @param tId
     * @return
     */
    public Teacher getById(Integer tId) {
        Teacher teacher = teacherMapper.getById(tId);
        teacher.setTPassword("*****");
        return teacher;
    }

    /**
     * 编辑咨询师信息
     * @param teacherDTO
     */
    public void update(TeacherDTO teacherDTO) {
        Teacher teacher = new Teacher();
        BeanUtils.copyProperties(teacherDTO,teacher);
        teacherMapper.update(teacher);
    }
}
