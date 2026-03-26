package com.pcy.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
* 
* @TableName user_score
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserScoreDTO implements Serializable {

    /**
    * 用户id
    */
    @ApiModelProperty("用户id")
    private Integer userId;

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

}
