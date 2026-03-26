package com.pcy.mapper;

import com.pcy.entity.Teacher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface TeacherMapper {

    /**
     * 根据主键动态修改属性
     * @param teacher
     */
    void update(Teacher teacher);
    /**
     * 根据id查询咨询师信息
     * @param tId
     * @return
     */
    @Select("select * from teacher where t_id = #{tId}")
    Teacher getById(Integer tId);

    @Update("update teacher set status = #{status} where t_id = #{tId}")
    void updateById(Integer status, Integer tId);
}
