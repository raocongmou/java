package com.project.etp.hongye.exccption;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/6/10 12:32
 * @Description:
 *  ResultStatusCode         0-1  基本错误
 *  BaseExceptionStatusCode  1001-1100   祖先类core 的异常
 *  GateWayStatusCode        1101-1200   网关的错误
 *  UserExceptionStatusCode  1201-1300   用户信息的错误
 *  OrderExceptionStatusCode 1301-1400   单据的相关错误
 *  FileExceptionStatusCode  1401-1500   文件的错误         14 开头的就是文件的错误
 *
 * @Version 1.0
 ***/
public interface IExceptionStatusCode {
    /**
     * 返回错误代码
     *
     * @return
     */
    int getCode();

    /**
     * 返回错误信息
     *
     * @return
     */
    String getMessage();
}
