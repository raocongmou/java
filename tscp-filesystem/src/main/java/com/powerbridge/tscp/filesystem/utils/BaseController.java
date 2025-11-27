package com.powerbridge.tscp.filesystem.utils;

import com.powerbridge.tscp.filesystem.contants.MessageContents;
import com.powerbridge.tscp.filesystem.dto.AjaxResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * @Author: wizard
 * @Time: 2019/9/5 16:55
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public abstract class BaseController {
    protected static final Logger log = LoggerFactory.getLogger(BaseController.class);

    public String getParameter(String name) {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        return request.getParameter(name);
    }

    protected static HttpServletRequest getRequest() {
        try {
            return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    protected AjaxResult json(MessageContents messageContents, Object data, Integer total) {
        return new AjaxResult(messageContents, data, total);
    }

    protected AjaxResult json(MessageContents messageContents) {
        return new AjaxResult(messageContents);
    }

    protected AjaxResult json(Integer code, String mes) {
        return new AjaxResult(code, mes);
    }

}
