package com.pcy.mapper;

import com.github.pagehelper.Page;
import com.pcy.dto.OrderPageQueryDTO;
import com.pcy.dto.TeacherOrderDTO;
import com.pcy.dto.UpdateStatusDTO;
import com.pcy.entity.TeacherOrder;
import com.pcy.vo.OrderPageQueryVO;
import com.pcy.vo.UserMyOrderVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OrderMapper {
    /**
     * 创建预约
     * @param teacherOrderDTO
     * @return
     */
    void save(TeacherOrderDTO teacherOrderDTO);

    List<OrderPageQueryVO> pageQuery(OrderPageQueryDTO orderPageQueryDTO);

    @Select("select t_id from teacher where t_name = #{teacherName}")
    Integer selectByName(String teacherName);

    List<UserMyOrderVO> selectMyOrder(int userId);

    /**
     * 修改订单状态
     * @param updateStatusDTO
     */
    void updateStatus(UpdateStatusDTO updateStatusDTO);
}
