package com.pcy.vo;

import io.swagger.models.auth.In;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderPageQueryVO implements Serializable {

    private Integer userId;

    private String username;

    private String idNumber;

    private String userPhone;

    private String orderNumber;

    private LocalDate timeYuyue;

    private Integer yueStatus;

    private String auditOpinion;
}
