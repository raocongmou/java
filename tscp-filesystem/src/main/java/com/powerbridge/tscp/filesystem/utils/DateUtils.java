/**
 * Copyright &copy; 2012-2016 <a href="https://github.com/thinkgem/jeesite">JeeSite</a> All rights reserved.
 */
package com.powerbridge.tscp.filesystem.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang3.time.DateFormatUtils;

/**
 * 日期工具类, 继承org.apache.commons.lang.time.DateUtils类
 * @author simon.xie
 * @date 2017-4-29 下午1:25:40
 */
public class DateUtils extends org.apache.commons.lang3.time.DateUtils {

    private static String[] parsePatterns = {
            "yyyy-MM-dd", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", "yyyy-MM",
            "yyyy/MM/dd", "yyyy/MM/dd HH:mm:ss", "yyyy/MM/dd HH:mm", "yyyy/MM",
            "yyyy.MM.dd", "yyyy.MM.dd HH:mm:ss", "yyyy.MM.dd HH:mm", "yyyy.MM"};

    /**
     * 得到当前日期字符串 格式（yyyy-MM-dd）
     */
    public static String getDate() {
        return getDate("yyyy-MM-dd");
    }

    /**
     * 得到当前日期字符串 格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
     */
    public static String getDate(String pattern) {
        return DateFormatUtils.format(new Date(), pattern);
    }
    /**
     * 得到当前日期字符串 格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
     */
    public static String getDate(Date date, String pattern) {
        return DateFormatUtils.format(date, pattern);
    }
    /**
     * 得到当前日期字符串 格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
     */
    public static String getDate(Date date) {
        return DateFormatUtils.format(date, parsePatterns[0]);
    }

    /**
     * 得到日期字符串 默认格式（yyyy-MM-dd） pattern可以为："yyyy-MM-dd" "HH:mm:ss" "E"
     */
    public static String formatDate(Date date, Object... pattern) {
        String formatDate = null;
        if (pattern != null && pattern.length > 0) {
            formatDate = DateFormatUtils.format(date, pattern[0].toString());
        } else {
            formatDate = DateFormatUtils.format(date, "yyyy-MM-dd");
        }
        return formatDate;
    }

    /**
     * 得到日期时间字符串，转换格式（yyyy-MM-dd HH:mm:ss）
     */
    public static String formatDateTime(Date date) {
        return formatDate(date, "yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 得到当前时间字符串 格式（HH:mm:ss）
     */
    public static String getTime() {
        return formatDate(new Date(), "HH:mm:ss");
    }

    /**
     * 得到当前日期和时间字符串 格式（yyyy-MM-dd HH:mm:ss）
     */
    public static String getDateTime() {
        return formatDate(new Date(), "yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 得到当前日期和时间字符串 格式（yyyyMMddHHmmss）
     */
    public static String getDateTimeStamp() {
        return formatDate(new Date(), "yyyyMMddHHmmss");
    }


    /**
     * 得到当前年份字符串 格式（yyyy）
     */
    public static String getYear() {
        return formatDate(new Date(), "yyyy");
    }

    /**
     * 得到当前月份字符串 格式（MM）
     */
    public static String getMonth() {
        return formatDate(new Date(), "MM");
    }

    /**
     * 得到当天字符串 格式（dd）
     */
    public static String getDay() {
        return formatDate(new Date(), "dd");
    }

    /**
     * 得到当前星期字符串 格式（E）星期几
     */
    public static String getWeek() {
        return formatDate(new Date(), "E");
    }

    /**
     * 日期型字符串转化为日期 格式
     * { "yyyy-MM-dd", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm",
     *   "yyyy/MM/dd", "yyyy/MM/dd HH:mm:ss", "yyyy/MM/dd HH:mm",
     *   "yyyy.MM.dd", "yyyy.MM.dd HH:mm:ss", "yyyy.MM.dd HH:mm" }
     */
    public static Date parseDate(Object str) {
        if (str == null){
            return null;
        }
        try {
            return parseDate(str.toString(), parsePatterns);
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * 获取过去的天数
     * @param date
     * @return
     */
    public static long pastDays(Date date) {
        long t = new Date().getTime()-date.getTime();
        return t/(24*60*60*1000);
    }

    /**
     * 获取过去的小时
     * @param date
     * @return
     */
    public static long pastHour(Date date) {
        long t = new Date().getTime()-date.getTime();
        return t/(60*60*1000);
    }

    /**
     * 获取过去的分钟
     * @param date
     * @return
     */
    public static long pastMinutes(Date date) {
        long t = new Date().getTime()-date.getTime();
        return t/(60*1000);
    }

    /**
     * 转换为时间（天,时:分:秒.毫秒）
     * @param timeMillis
     * @return
     */
    public static String formatDateTime(long timeMillis){
        long day = timeMillis/(24*60*60*1000);
        long hour = (timeMillis/(60*60*1000)-day*24);
        long min = ((timeMillis/(60*1000))-day*24*60-hour*60);
        long s = (timeMillis/1000-day*24*60*60-hour*60*60-min*60);
        long sss = (timeMillis-day*24*60*60*1000-hour*60*60*1000-min*60*1000-s*1000);
        return (day>0?day+",":"")+hour+":"+min+":"+s+"."+sss;
    }

    /**
     * 获取两个日期之间的天数
     *
     * @param before
     * @param after
     * @return
     */
    public static double getDistanceOfTwoDate(Date before, Date after) {
        long beforeTime = before.getTime();
        long afterTime = after.getTime();
        return (afterTime - beforeTime) / (1000 * 60 * 60 * 24);
    }

    /**
     * 获取现在时间
     *
     * @return返回字符串格式 yyyy-MM-dd HH:mm:ss
     */
    public static String getStringDate() {
        Date currentTime = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddhhmmss");
        String dateString = formatter.format(currentTime);
        return dateString;
    }

    /**
     * 获取本周第一天（以星期一为第一天）日期
     * @return
     */
    public static Date getFirstDayOfWeek() {
        return getFirstDayOfWeek(new Date());
    }

    /**
     * 获取本周第一天（以星期一为第一天）日期
     * @param dates
     * @return
     */
    public static Date getFirstDayOfWeek(Date dates) {
        Calendar cal_1 = Calendar.getInstance();// 获取当前日期
        if (dates != null) {
            cal_1.setTime(dates);
        }
        if (cal_1.get(Calendar.DAY_OF_WEEK) == 1) {
            Date time = cal_1.getTime();
            time.setDate(time.getDate() - 1);
            cal_1.setTime(time);
        }
        cal_1.set(Calendar.DAY_OF_WEEK, 2);
        cal_1.set(Calendar.MILLISECOND, 0);
        Date date1 = cal_1.getTime();
        date1.setHours(0);
        date1.setMinutes(0);
        date1.setSeconds(0);
        return date1;
    }


    /**
     * 获取月份的前一天
     * @param month 指定月份
     * @return
     */
    public static Date getFirstDayOfMonth(int month) {
        Calendar cal_1 = Calendar.getInstance();// 获取当前日期
        cal_1.set(Calendar.MONTH, month - 1);
        cal_1.set(Calendar.DAY_OF_MONTH, 1);// 设置为1号,当前日期既为本月第一天
        cal_1.set(Calendar.HOUR_OF_DAY, 0);
        cal_1.set(Calendar.MINUTE, 0);
        cal_1.set(Calendar.SECOND, 0);
        cal_1.set(Calendar.MILLISECOND, 0);
        return cal_1.getTime();
    }

    /**
     * 获取当前月份的第一天
     * @param month 指定月份
     * @return
     */
    public static Date getFirstDayOfMonth() {
        Calendar cal_1 = Calendar.getInstance();// 获取当前日期
        int month = 1;
        return getFirstDayOfMonth(cal_1.getTime().getMonth() + 1);
    }

    /**
     * 获取当前月份的最后一天
     * @param month 指定月份
     * @return
     */
    public static Date getLastDayOfMonth() {
        Calendar cal_1 = Calendar.getInstance();// 获取当前日期
        int month = 1;
        return getLastDayOfMonth(cal_1.getTime().getMonth() + 1);
    }

    /**
     *  获取指定月份的最后一天
     * @param month
     * @return
     */
    public static Date getLastDayOfMonth(int month) {
        Calendar ca = Calendar.getInstance();
        ca.set(Calendar.MONTH, month - 1);
        ca.set(Calendar.DAY_OF_MONTH, ca.getActualMaximum(Calendar.DAY_OF_MONTH));
        ca.set(Calendar.HOUR_OF_DAY, 0);
        ca.set(Calendar.MINUTE, 0);
        ca.set(Calendar.SECOND, 0);
        ca.set(Calendar.MILLISECOND, 0);
        return ca.getTime();
    }


    public static long getDurationDay(Date begin, Date end) {
        long day = 0;
        long hour = 0;
        long min = 0;
        long time1 = begin.getTime();
        long time2 = end.getTime();
        long diff;
        if (time1 < time2) {
            diff = time2 - time1;
        } else {
            diff = time1 - time2;
        }
        day = diff / (24 * 60 * 60 * 1000);
        hour = (diff / (60 * 60 * 1000) - day * 24);
        min = ((diff / (60 * 1000)) - day * 24 * 60 - hour * 60);
        return day;
    }

    /**
     * 间隔天数 不满一天 算一天
     *
     * @param begin
     * @param end
     * @return
     */
    public static long getDurationDay2(Date begin, Date end) {

        long time1 = begin.getTime();
        long time2 = end.getTime();
        long diff = Math.abs(time2 - time1);
        return (long) Math.ceil(diff / (24 * 60 * 60 * 1000.0));
    }

    /**
     * N天之后的时间
     * @param dates
     * @param days
     *            负数则为N天之前的时间
     * @return
     * @author csw 2016年9月12日
     */
    public static Date getSomeDayFromDate(Date dates, Integer days) {
        Date dates1 = new Date(dates.getTime());
        dates1.setHours(0);
        dates1.setMinutes(0);
        dates1.setSeconds(0);
        dates1.setDate(dates1.getDate() + days.intValue());
        return dates1;
    }

}
