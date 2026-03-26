package com.pcy.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;


//用户查询自己的预约订单
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserMyOrderVO implements Serializable {

    private String orderNumber;

//    @JsonProperty(value = "")
    private String teacherName;

    private LocalDate timeYuyue;

    private String auditOpinion;

    private Integer yueStatus;

    @JsonProperty(value = "tId")
    private Integer tId;
}
