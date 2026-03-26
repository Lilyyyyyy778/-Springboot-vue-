package com.pcy.result;

import lombok.Data;


@Data
public class MessageResult {

    private boolean system;

    private Object message;

    private String fromName;
}
