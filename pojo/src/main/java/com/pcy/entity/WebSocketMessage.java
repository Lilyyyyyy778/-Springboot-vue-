package com.pcy.entity;

import lombok.Data;

import java.time.LocalDate;

@Data
public class WebSocketMessage {


    /**
     * 用户ID
     */
    private String fromId;

    /**
     * 对方ID
     */
    private String toOtherId;
    //消息内容
    private String message;

    //发送时间
   // @JSONField(format="yyyy-MM-dd HH:mm:ss")
//    public LocalDate date;

}
