package com.pcy.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStatusDTO implements Serializable {

    /**
     * 订单号
     */
    private String orderNumber;

    /**
     * 订单状态
     */
    private Integer yueStatus;

    /**
     * 审核批注
     */
    private String auditOpinion;
}
