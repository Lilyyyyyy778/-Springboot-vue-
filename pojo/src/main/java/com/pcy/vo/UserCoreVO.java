package com.pcy.vo;

import com.pcy.entity.UserScore;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCoreVO extends UserScore {
    @ApiModelProperty("学生姓名")
    private String name;
    @ApiModelProperty("老师姓名")
    private String tName;
}
