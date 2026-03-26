package com.pcy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class StatusUpdateDTO implements Serializable {
    private Integer status;

    @JsonProperty(value = "tId")
    private Integer tId;
}
