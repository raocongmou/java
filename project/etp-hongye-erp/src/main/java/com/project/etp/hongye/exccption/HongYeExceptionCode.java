package com.project.etp.hongye.exccption;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 11:38
 * @Description: TODO
 * @Version 1.0
 ***/
public enum HongYeExceptionCode implements IExceptionStatusCode {

    /**
     * 9001,"无效的用户"
     */
    USER_INVALID(9001, "无效的用户"),
    QUERY_LIST_PAGE_ORDER(9011, "请求列表的参数无效，无法分页!"),
    ;
    private final int code;
    private final String message;

    HongYeExceptionCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public int getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
