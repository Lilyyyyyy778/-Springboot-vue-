package com.pcy.service;

import com.pcy.dto.OrderPageQueryDTO;
import com.pcy.dto.TeacherOrderDTO;
import com.pcy.dto.UpdateStatusDTO;
import com.pcy.result.PageResult;
import com.pcy.vo.UserMyOrderVO;

import java.util.List;

public interface OrderService {
    /**
     * 创建预约
     * @param teacherOrderDTO
     * @return
     */
    String createAppointment(TeacherOrderDTO teacherOrderDTO);

    /**
     * order分页查询
     * @param orderPageQueryDTO
     * @return
     */
    PageResult pageQuery(OrderPageQueryDTO orderPageQueryDTO);

    /**
     * 查询预约订单
     * @return
     */
    List<UserMyOrderVO> selectMyOrder();

    /**
     * 修改订单状态
     * @param updateStatusDTO
     */
    void updateStatus(UpdateStatusDTO updateStatusDTO);
}
