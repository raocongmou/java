package com.project.etp.hongye.util;

import org.apache.commons.lang.StringUtils;

import java.util.UUID;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/7/20 14:50
 * @Description: TODO
 * @Version 1.0
 ***/
public class StringUtil {
    public static String uuid() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 19);
    }

    /**
     * 当前字符串不为空
     *
     * @param str
     * @return
     */
    public static boolean notEmpty(String str) {
        return StringUtils.isNotEmpty(str);
    }
}
