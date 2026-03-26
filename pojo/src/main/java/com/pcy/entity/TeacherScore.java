package com.pcy.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.models.auth.In;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherScore implements Serializable {

    private Integer id;

    private Integer userId;

    @JsonProperty(value = "tId")
    private Integer tId;

    private String orderNumber;

    private Double score;

    private LocalDate createTime;
}
