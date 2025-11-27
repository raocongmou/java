package com.project.ftcsp.dec.server.util;

import org.apache.commons.lang.StringUtils;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 15:10
 * @Description: TODO
 * @Version 1.0
 ***/
public class DoubleUtil {
    public static Double str2Double(String s) {
        try {
            return  Double.valueOf(StringUtils.trim(s));
        } catch (Exception e) {
            return null;
        }
    }


}
