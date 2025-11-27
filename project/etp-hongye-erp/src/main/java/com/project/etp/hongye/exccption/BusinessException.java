package com.project.etp.hongye.exccption;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/6/10 12:30
 * @Description: TODO
 * @Version 1.0
 ***/
public class BusinessException extends RuntimeException {
    private static final long serialVersionUID = 20220610123756869L;

    private int errorCode;
    private String errorMessage;
    private Object errorData;

    public BusinessException(String errorMessage) {
        this(-10000, errorMessage);
    }

    public BusinessException(int errorCode, String errorMessage) {
        this(errorCode, errorMessage, null);
    }

    public BusinessException(IExceptionStatusCode iStatusCode) {
        this(iStatusCode.getCode(), iStatusCode.getMessage());
    }

    public BusinessException(IExceptionStatusCode iStatusCode, String errorMes) {
        this(iStatusCode.getCode(), iStatusCode.getMessage() + errorMes);
    }


    public BusinessException(IExceptionStatusCode iStatusCode, Object data) {
        this(iStatusCode.getCode(), iStatusCode.getMessage(), data);
    }


    public BusinessException(Integer errorCode, String errorMessage, Object data) {
        this(errorCode, errorMessage, null, data);
    }

    public BusinessException(Integer errorCode, String errorMessage, Throwable cause) {
        super(errorMessage, cause);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public BusinessException(Integer errorCode, String errorMessage, Throwable cause, Object errorData) {
        super(errorMessage, cause);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.errorData = errorData;
    }

    public BusinessException() {

    }


    @Override
    public String toString() {
        return "BusinessException{" +
                "errorCode=" + errorCode +
                ", errorMessage='" + errorMessage + '\'' +
                ", errorData=" + errorData +
                '}';
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Object getErrorData() {
        return errorData;
    }

    public void setErrorData(Object errorData) {
        this.errorData = errorData;
    }
}
