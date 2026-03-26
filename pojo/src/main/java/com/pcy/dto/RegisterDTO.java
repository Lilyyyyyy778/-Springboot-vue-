package com.pcy.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;


@Data
public class RegisterDTO implements Serializable {

    private String username;

    private String password;

    private LocalDate createTime;
}
