package com.project.ftcsp.dec.server.util;

import org.apache.commons.lang.StringUtils;

import java.math.BigDecimal;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 13:09
 * @Description: TODO
 * @Version 1.0
 ***/
public class BigDecimalUtil {
    public static BigDecimal str2BidDec(String s) {
        try {
            return new BigDecimal(StringUtils.trim(s));
        } catch (Exception e) {
            return null;
        }
    }
}
