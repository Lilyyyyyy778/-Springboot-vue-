package com.pcy.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
/**
* 
* @TableName teacher
*/
public class Teacher implements Serializable {

    /**
    * 主键
    */
    @ApiModelProperty("主键")
    private Integer tId;
    /**
    * 账户
    */
    @ApiModelProperty("账户")
    private String tNickname;
    /**
    * 密码
    */
    @ApiModelProperty("密码")
    private String tPassword;
    /**
    * 老师姓名
    */
    @ApiModelProperty("老师姓名")
    private String tName;
    /**
    * 电话
    */
    @ApiModelProperty("电话")
    private String tPhone;
    /**
    * 头像
    */

    @ApiModelProperty("头像")
    private String tPhoto;
    /**
    * 性别
    */
    @ApiModelProperty("性别")
    @JsonProperty(value = "tSex")
    private String tSex;
    /**
    * 擅长
    */
    @ApiModelProperty("擅长")
    private String tAdvantage;
    /**
    * 履历
    */

    @ApiModelProperty("履历")
    private String tRecord;
    /**
    * 老师详细介绍
    */
    @ApiModelProperty("老师详细介绍")
    private String tContent;
    /**
    * 创建时间
    */
    @ApiModelProperty("创建时间")
    private LocalDate createTime;

    private Integer status;

    private int role;
}
