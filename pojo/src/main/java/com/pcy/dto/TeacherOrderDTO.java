package com.pcy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

/**
* 
* @TableName teacher_order
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherOrderDTO implements Serializable {


    /**
    * 预约流水号
    */
    @Size(max= 200,message="编码长度不能超过200")
    @ApiModelProperty("预约流水号")
    private String orderNumber;
    /**
    * 老师id
    */
    @ApiModelProperty("咨询师id")
    private Integer teacherId;

    @ApiModelProperty("咨询师姓名")
    private String teacherName;
    /**
    * 用户id
    */
    @ApiModelProperty("用户id")
    private Integer userId;
    /**
    * 预约时间
    */
    @ApiModelProperty("预约时间")
    private LocalDate timeYuyue;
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

}
