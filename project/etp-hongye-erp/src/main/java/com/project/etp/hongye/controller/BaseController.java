package com.project.etp.hongye.controller;

import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.exccption.HongYeExceptionCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/7/20 14:41
 * @Description: TODO
 * @Version 1.0
 ***/
public class BaseController {
    protected static Logger logger = LoggerFactory.getLogger(BaseController.class);

    public String getParameter(String name) {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        return request.getParameter(name);
    }

    /***
     *
     *  获取当前用户的基本信息，如果userID,userRole 是空 那么抛出无效用户的异常
     *
     * @return
     */
    protected String getUserNo() {
        HttpServletRequest request = getRequest();
        if (request == null) {

        }
        String userNo = request.getHeader("userNo");
        if (StringUtils.isEmpty(userNo)) {
            throw new BusinessException(HongYeExceptionCode.USER_INVALID);
        }
        return userNo;
    }


    protected HttpServletRequest getRequest() {
        try {
            return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
