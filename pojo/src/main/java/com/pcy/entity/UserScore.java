package com.pcy.entity;


import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* 
* @TableName user_score
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserScore implements Serializable {

    /**
    * 
    */
    @ApiModelProperty("id")
    private Integer id;
    /**
    * 用户id
    */
    @ApiModelProperty("用户id")
    private Integer userId;
    /**
    * 老师id
    */
    @ApiModelProperty("老师id")
    private Integer teId;
    /**
    * 心理等级1-5
    */
    @ApiModelProperty("心理等级1-5")
    private Integer score;
    /**
    * 订单号
    */
    @ApiModelProperty("订单号")
    private String orderNumber;
    /**
    * 评定详细
    */
    @ApiModelProperty("评定详细")
    private String detail;

    private LocalDateTime time;

}
