package com.pcy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.pcy.constant.MessageConstant;
import com.pcy.context.BaseContext;
import com.pcy.dto.OrderPageQueryDTO;
import com.pcy.dto.TeacherOrderDTO;
import com.pcy.dto.UpdateStatusDTO;
import com.pcy.entity.Admin;
import com.pcy.entity.TeacherOrder;
import com.pcy.exception.DeletionNotAllowedException;
import com.pcy.exception.OrderBusinessException;
import com.pcy.mapper.OrderMapper;
import com.pcy.result.PageResult;
import com.pcy.service.OrderService;
import com.pcy.vo.OrderPageQueryVO;
import com.pcy.vo.UserMyOrderVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * @author：Mr.H
 * @date: 2024/3/29
 * @email: 3322506527@qq.com
 **/
@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    /**
     * 创建预约
     * @param teacherOrderDTO
     * @return
     */
    public String createAppointment(TeacherOrderDTO teacherOrderDTO) {
        if(teacherOrderDTO.getTeacherName() == null && teacherOrderDTO.getTeacherId() == null){
            throw new OrderBusinessException(MessageConstant.TEACHER_IS_NULL);
        }
        if(teacherOrderDTO.getTimeYuyue() == null){
            throw new OrderBusinessException(MessageConstant.TIME_IS_NULL);
        }
        //根据咨询师姓名查询对应id
        Integer teacherId = orderMapper.selectByName(teacherOrderDTO.getTeacherName());
        teacherOrderDTO.setTeacherId(teacherId);

        String orderNumber = UUID.randomUUID().toString().replace("-", "");
        log.info("订单号：{}",orderNumber);
        Long currentId = BaseContext.getCurrentId();
        teacherOrderDTO.setUserId(currentId.intValue());
        teacherOrderDTO.setYueStatus(0);
        teacherOrderDTO.setInsertTime(LocalDate.now());
        teacherOrderDTO.setOrderNumber(orderNumber);
        orderMapper.save(teacherOrderDTO);
        return orderNumber;
    }

    /**
     * order分页查询
     * @param orderPageQueryDTO
     * @return
     */
    public PageResult pageQuery(OrderPageQueryDTO orderPageQueryDTO) {
        //PageHelper插件
        orderPageQueryDTO.setTeacherId(BaseContext.getCurrentId().intValue());
        //开始分页查询
        PageHelper.startPage(orderPageQueryDTO.getPage(),orderPageQueryDTO.getPageSize());

        List<OrderPageQueryVO> orderList = orderMapper.pageQuery(orderPageQueryDTO);
        // 使用PageInfo来包装查询结果，PageInfo提供了丰富的分页功能
        PageInfo<OrderPageQueryVO> pageInfo = new PageInfo<>(orderList);

        long total = pageInfo.getTotal();
        //List<TeacherOrder> records = pageInfo.getResult();
        return new PageResult(total,orderList);
    }

    /**
     * 查询预约订单
     * @return
     */
    public List<UserMyOrderVO> selectMyOrder() {
        int userId = BaseContext.getCurrentId().intValue();
        List<UserMyOrderVO> userMyOrderVOList = orderMapper.selectMyOrder(userId);
        return userMyOrderVOList;
    }

    /**
     * 修改订单状态
     * @param updateStatusDTO
     */
    public void updateStatus(UpdateStatusDTO updateStatusDTO) {
        orderMapper.updateStatus(updateStatusDTO);
    }
}
