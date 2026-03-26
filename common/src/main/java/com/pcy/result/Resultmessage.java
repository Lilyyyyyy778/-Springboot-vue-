package com.pcy.result;

import lombok.Data;

/**

 * 用来封装http请求的响应数据
 **/
@Data
public class Resultmessage {

    private boolean flag;

    private String message;
}
