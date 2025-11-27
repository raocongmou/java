package com.powerbridge.tscp.filesystem.dto;

import com.powerbridge.tscp.filesystem.contants.MessageContents;

/**
 * @Author: wizard
 * @Time: 2019/9/5 17:10
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class AjaxResult {
    private int code;
    private String message;
    private Object data;
    private int total;
    private Object data1;

    public AjaxResult(MessageContents messageContents) {
        this.code = messageContents.getCode();
        this.message = messageContents.getMessage();
    }

    public AjaxResult(MessageContents messageContents, Object data) {
        this.code = messageContents.getCode();
        this.message = messageContents.getMessage();
        this.data = data;
    }

    public AjaxResult(MessageContents messageContents, Object data, Integer total) {
        this.code = messageContents.getCode();
        this.message = messageContents.getMessage();
        this.data = data;
        this.total = total;
    }

    public AjaxResult(MessageContents messageContents, Object data, int total, Object data1) {
        this.code = messageContents.getCode();
        this.message = messageContents.getMessage();
        this.data = data;
        this.total = total;
        this.data1 = data1;
    }

    public AjaxResult(Integer code, String message) {
        this.code = code;
        this.message = message;
    }


    public AjaxResult(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public AjaxResult(Integer code, String message, Object data, Integer total) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.total = total;
    }

    public AjaxResult() {
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public Object getData1() {
        return data1;
    }

    public void setData1(Object data1) {
        this.data1 = data1;
    }
}
