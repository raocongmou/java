package com.project.etp.hongye.controller;

import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.util.AjaxResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @Author
 * @email it.wizard@foxmail.com
 * @Date 2021-05-07 14:16
 * @remark 系统异常拦截
 **/
@ControllerAdvice
public class MyExceptionHandler {

    private static Logger logger = LoggerFactory.getLogger(MyExceptionHandler.class);

    @ExceptionHandler(value = BusinessException.class)
    public @ResponseBody
    AjaxResult jsonBusinessHandler(BusinessException e) {

        e.printStackTrace();
        logger.error("异常拦截:{}", e.getErrorMessage());
        return AjaxResult.error(e.getErrorCode(), e.getErrorMessage());
    }

    @ExceptionHandler(value = Exception.class)
    public @ResponseBody
    AjaxResult jsonHandler(Exception e) {
        if (!(e instanceof BusinessException)) {
            e.printStackTrace();
            logger.error("异常拦截:{}", e.getMessage());
        }
        return AjaxResult.error("ERROR 系统异常,请联系技术人员! -throw Exception");
    }

}
