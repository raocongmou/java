package com.powerbridge.tscp.filesystem.exception;

/**
 * @Author: wizard
 * @Time: 2019/9/9 19:50
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class BussinessException extends Exception {
    public BussinessException(String msg) {
        super(msg);
    }

    public BussinessException() {
        super();
    }

    public BussinessException(String resCode, Throwable e) {
        super(resCode, e);
    }

}
