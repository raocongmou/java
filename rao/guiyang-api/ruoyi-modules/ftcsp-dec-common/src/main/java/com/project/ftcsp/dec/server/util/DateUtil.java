package com.project.ftcsp.dec.server.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Objects;

/**
 * @Author
 * @email
 * @Date 2021-05-08 14:22
 * @remark
 **/
@Slf4j
public class DateUtil {
    /**
     * 获取当前时区的当前事件
     *
     * @return date
     */
    public static Date getCurrentDate() {
        LocalDateTime datetime = LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
        ZonedDateTime zdt = datetime.atZone(ZoneId.systemDefault());
        return Date.from(zdt.toInstant());
    }

    public final static String ForMat_yyyyMM_dd = "yyyyMM-dd";

    public static String getDateDir() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ForMat_yyyyMM_dd);
        return simpleDateFormat.format(getCurrentDate()).replace("-", "\\");
    }

    public final static String ForMat_UTC_T = "yyyy-MM-dd'T'HH:mm:ss";

    public static Date str2UtcDate(String str) {
        return string2Date(str, "yyyy-MM-dd'T'HH:mm:ss");
    }

    public static Date str2DateTime(String str) {
        return string2Date(str, "yyyy-MM-dd HH:mm:ss");
    }

    public static Date str2DateWithLine(String str) {
        return string2Date(str, "yyyy-MM-dd");
    }


    public static Date formatUtcDate(String dateStr) {
        if (StringUtils.isEmpty(dateStr)) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ForMat_UTC_T);
        try {
            return simpleDateFormat.parse(dateStr);
        } catch (ParseException e) {
            log.error("date error : {} ",e.getMessage() ,e );
        }
        return null;
    }

    public static Date format(String ieDate) {
        ieDate = StringUtils.trim(ieDate);
        if (Objects.isNull(ieDate)) {
            return null;
        }
        int length = ieDate.length();
        SimpleDateFormat simpleDateFormat = null;
        if (length == 8) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMdd");

        } else if (length == 10) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        } else {
            return null;
        }
        try {
            return simpleDateFormat.parse(ieDate);
        } catch (ParseException e) {
            log.error("date error : {} ",e.getMessage() ,e );
        }
        return null;
    }

    public static Date formatDateTime(String getdDate) {
        if (StringUtils.isEmpty(getdDate)) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            return simpleDateFormat.parse(getdDate);
        } catch (ParseException e) {
            log.error("date error : {} ",e.getMessage() ,e );
        }
        return null;
    }


    public static Date str2Date(String str) {
        return string2Date(str, "yyyyMMdd");
    }


    private static Date string2Date(String strDate, String pattern) {
        if (strDate == null || strDate.trim().isEmpty()) {
            return null;
        }
        strDate = strDate.trim();
        if (strDate.length() == 8) {
            pattern = "yyyyMMdd";
        } else if (strDate.length() == 10) {
            pattern = "yyyy-MM-dd";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        try {
            return simpleDateFormat.parse(strDate);
        } catch (ParseException e) {
            log.error("date error : {} ",e.getMessage() ,e );
        }
        return null;
    }
}
