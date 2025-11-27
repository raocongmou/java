package com.powerbridge.tscp.filesystem.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

/**
 * @Author: wizard
 * @Time: 2019/10/14 22:06
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class DateUtil {
    //private static Logger logger = LoggerFactory.getLogger(DateUtil.class);


    public static final String YYYYMMDD = "yyyyMMdd";

    public static String getToday(String format) {
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return localDateTime.format(formatter);
//        DateTimeException
    }

    /**
     * @param date 传入一个 yyyy-mm-dd hh:mm:ss 格式的数据 yyyy-mm-dd
     * @return
     */
    public static String str2StrDate(String date) {
//        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//        try {
//            return dateFormat.format(dateFormat.parse(date));
//        } catch (ParseException e) {
//            //e.printStackTrace();
//            logger.info("处理日期失败-{}", date);
//            return "";
//}
        return date;
    }

    /**
     * @param date 传入一个 yyyy-mm-dd 格式的数据 返回英文格式
     * @return
     */
    public static String str2StrDateE(String date) {
//        DateFormat dateFormat = new SimpleDateFormat("MMM d, yyyy", Locale.ENGLISH);
//        try {
//            return dateFormat.format(new SimpleDateFormat("yyyy-MM-dd").parse(date));
//        } catch (ParseException e) {
//            e.printStackTrace();
//            logger.info("处理日期英文格式失败-{}", date);
//            return "";
//        }
        return date;
    }

}
