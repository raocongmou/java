package com.powerbridge.tscp.filesystem.contants;

/**
 * @Author: wizard
 * @Time: 2019/9/5 17:13
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark: 数据返回的枚举类型
 */
public enum MessageContents {
    CODE_FAIL(0, "失败"),

    CODE_SUCCESS(1, "成功");

    private Integer code;
    private String message;

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    private MessageContents(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

}
