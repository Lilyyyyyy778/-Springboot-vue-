package com.pcy.controller.user;

import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.OrderPageQueryDTO;
import com.pcy.dto.TeacherOrderDTO;
import com.pcy.dto.UpdateStatusDTO;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.OrderService;
import com.pcy.vo.UserMyOrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user/order")
@Api(tags ="预约相关接口")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 创建预约
     * @param teacherOrderDTO
     * @return
     */
    @ApiOperation("创建预约")
    @PostMapping("/appointment")
    public Result<String> createAppointment(@RequestBody TeacherOrderDTO teacherOrderDTO) {
        String uuid = orderService.createAppointment(teacherOrderDTO);
        return Result.success(uuid);
    }

    /**
     * order分页查询（咨询师）
     * @param orderPageQueryDTO
     * @return
     */
    @PostMapping
    @ApiOperation("order分页查询")
    public Result<PageResult> page(@RequestBody OrderPageQueryDTO orderPageQueryDTO){
        PageResult pageResult = orderService.pageQuery(orderPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 用户查询预约订单
     * @return
     */
    @ApiOperation("用户查询预约订单")
    @GetMapping("/selectMyOrder")
    public Result<List<UserMyOrderVO>> selectMyOrder() {
        List<UserMyOrderVO> userMyOrderVOList = orderService.selectMyOrder();
        return Result.success(userMyOrderVOList);
    }

    @ApiOperation("修改订单状态")
    @PutMapping("/updateStatus")
    public Result updateStatus(@RequestBody UpdateStatusDTO updateStatusDTO){
        orderService.updateStatus(updateStatusDTO);
        return Result.success();
    }

}
