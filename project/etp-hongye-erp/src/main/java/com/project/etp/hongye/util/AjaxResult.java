package com.project.etp.hongye.util;


import com.project.etp.hongye.exccption.IExceptionStatusCode;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/6/10 11:35
 * @Description: TODO
 * @Version 1.0
 ***/
public class AjaxResult<T> {
    /**
     * 数据对象  --- class 对象  list<class>
     */
    private T data;

    /**
     * 状态码
     */
    private int code;

    /**
     * 返回内容
     */
    private String msg;

    /**
     * 总记录数
     */
    private long total;


    /**
     * 初始化一个新创建的 AjaxResult 对象，使其表示一个空消息。
     */
    public AjaxResult() {

    }

    public AjaxResult(int code, String msg, T data, long total) {
        this.data = data;
        this.msg = msg;
        this.code = code;
        this.total = total;
    }


    private AjaxResult(int code, String msg) {
        this(code, msg, null, 0);
    }

    private AjaxResult(int code, String msg, T data) {
        this(code, msg, data, 0);
    }


    private AjaxResult(IExceptionStatusCode exceptionStatusCode) {
        this(exceptionStatusCode.getCode(), exceptionStatusCode.getMessage());
    }


    public static AjaxResult error(String msg) {
        return new AjaxResult(-1, msg);
    }

    public static AjaxResult error(int code, String msg) {
        return new AjaxResult(code, msg);
    }

    public static AjaxResult error(IExceptionStatusCode responseCodeEnum) {
        return new AjaxResult(responseCodeEnum);
    }

    public static AjaxResult error(IExceptionStatusCode iExceptionStatusCode, String message) {

        return error(iExceptionStatusCode.getCode(),
                iExceptionStatusCode.getMessage() + message,
                null);
    }

    public static <T> AjaxResult<T> error(int code, String msg, T data) {
        return new AjaxResult(code, msg, data);
    }

    /**
     * 返回成功消息
     *
     * @return 成功消息
     */
    public static AjaxResult<String> success() {
        return AjaxResult.success("操作成功", null);
    }

    /**
     * 返回成功数据
     *
     * @return 成功消息
     */
    public static <T> AjaxResult<T> success(T data) {
        return AjaxResult.success("操作成功", data);
    }

    /**
     * 返回成功消息
     *
     * @param msg  返回内容
     * @param data 数据对象
     * @return 成功消息
     */
    public static <T> AjaxResult<T> success(String msg, T data) {

        return new AjaxResult<T>(0, msg, data);
    }

    /**
     * 返回成功消息
     *
     * @param total 返回的条数
     * @param data  数据对象
     * @return 成功消息
     */
    public static <T> AjaxResult<T> success(Long total, T data) {

        return new AjaxResult<T>(0, "操作成功", data, total);
    }

    /**
     * 返回成功消息
     *
     * @param total 返回的条数
     * @param data  数据对象
     * @return 成功消息
     */
    public static <T> AjaxResult<T> success(Integer total, T data) {

        return new AjaxResult<T>(0, "操作成功", data, total);
    }

    @Override
    public String toString() {
        return "AjaxResult{" +
                "data=" + data +
                ", code=" + code +
                ", msg='" + msg + '\'' +
                ", total=" + total +
                '}';
    }


    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

}
