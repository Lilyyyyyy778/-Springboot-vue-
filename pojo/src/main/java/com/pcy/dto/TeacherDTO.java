package com.pcy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@NoArgsConstructor
@AllArgsConstructor
/**
 * 编辑咨询师DTO
 */
public class TeacherDTO implements Serializable {

    @JsonProperty(value = "id")
    private Integer tId;

    @JsonProperty(value = "nickname")
    private String tNickname;

    @JsonProperty(value = "name")
    private String tName;

    @JsonProperty(value = "phone")
    private String tPhone;

    @JsonProperty(value = "sex")
    private Integer tSex;

}
