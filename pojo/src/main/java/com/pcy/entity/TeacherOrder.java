package com.pcy.entity;


import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.time.LocalDate;
import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
* 
* @TableName teacher_order
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherOrder implements Serializable {

    /**
    * 主键
    */
    @NotNull(message="[主键]不能为空")
    @ApiModelProperty("主键")
    private Integer id;
    /**
    * 预约流水号
    */
    @ApiModelProperty("预约流水号")
    private String orderNumber;
    /**
    * 老师id
    */
    @ApiModelProperty("老师id")
    private Integer tId;
    /**
    * 用户id
    */
    @ApiModelProperty("用户id")
    private Integer userId;
    /**
    * 预约时间
    */
    @ApiModelProperty("预约时间")
    private Date timeYuyue;
    /**
    * 预约状态
    */
    @ApiModelProperty("预约状态")
    private Integer yueStatus;
    /**
    * 申请时间
    */
    @ApiModelProperty("申请时间")
    private LocalDate insertTime;
    /**
    * 审核意见
    */
    @ApiModelProperty("审核意见")
    private String auditOpinion;

}
