package com.pcy.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Admin implements Serializable {

    //  变量serialVersionUID称为序列化版本号
    private static final long serialVersionUID = 1L;

    private Long adminId;

    private String adminName;

    private String adminPwd;

    private String name;

    private String sex;

    private String phone;

    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime addTime;

    private int role;


}
