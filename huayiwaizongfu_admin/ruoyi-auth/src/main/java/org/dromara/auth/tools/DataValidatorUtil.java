package org.dromara.auth.tools;

import cn.hutool.core.util.ObjectUtil;
import org.dromara.common.core.utils.StringUtils;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public class DataValidatorUtil {

    private static final String PHONE_REGEX = "^(?:\\+?86)?1[3-9]\\d{9}$";
    private static final Pattern PHONE_PATTERN = Pattern.compile(PHONE_REGEX);

    private static final String EMAIL_REGEX = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    private static final String ID_CARD_REGEX = "^[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[0-9Xx]$";
    private static final Pattern ID_CARD_PATTERN = Pattern.compile(ID_CARD_REGEX);

    private static final String URL_REGEX = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$";
    private static final Pattern URL_PATTERN = Pattern.compile(URL_REGEX);
    // ^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!*()_.,?/\-]).{5,}$
    // 密码至少包含英文大小写，数字，特殊字符， 调整判断内容可以自行删除 类似 (?=.*[0-9]) 的一个匹配
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!*()_.,?/\\-]).{5,}$";
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);

    private static final String FIXED_PHONE_REGEX = "^(0\\d{2,3}-?)?\\d{7,8}(\\-\\d{3,4})?$";
    private static final Pattern FIXED_PHONE_PATTERN = Pattern.compile(FIXED_PHONE_REGEX);

    /**
     * 校验手机号（支持带区号或不带区号）
     */
    public static boolean isValidPhone(String phone) {
        if (StringUtils.isEmpty(phone)) {
            return false;
        }

        phone = phone.replaceAll("\\s|-", "");
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * 校验固定电话（支持区号 分机号）
     */
    public static boolean isValidFixedPhone(String phone) {
        if (StringUtils.isEmpty(phone)) {
            return false;
        }

        phone = phone.replaceAll("[\\s———－]", "-");
        return FIXED_PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * 校验手机号或固定电话
     * @param number
     * @return
     */
    public static boolean isValidPhoneOrFixed(String number) {
        if (StringUtils.isEmpty(number)) {
            return false;
        }

        if (isValidPhone(number)) {
            return true;
        }

        return FIXED_PHONE_PATTERN.matcher(number).matches();
    }

    /**
     * 校验邮箱
     */
    public static boolean isValidEmail(String email) {
        if (StringUtils.isEmpty(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * 校验身份证号
     */
    public static boolean isValidIDCard(String idCard) {
        if (StringUtils.isEmpty(idCard)) {
            return false;
        }
        return ID_CARD_PATTERN.matcher(idCard).matches();
    }

    /**
     * 校验url
     */
    public static boolean isValidURL(String url) {
        if (StringUtils.isEmpty(url)) {
            return false;
        }
        return URL_PATTERN.matcher(url).matches();
    }

    /**
     * 校验密码
     */
    public static boolean isValidPassword(String password) {
        if (password == null) {
            return false;
        }
        return PASSWORD_PATTERN.matcher(password).matches();
    }

    /**
     * 校验数值是否为两位小数
     */
    public static boolean validateTwoDecimals(BigDecimal value) {
        if (ObjectUtil.isEmpty(value)) {
            return false;
        }

        try {
            // 检查是否为两位小数
            if (value.scale() != 2)
                return false;

            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * 校验是否为正整数
     */
    public static boolean validPositiveInteger(String value) {
        if (StringUtils.isEmpty(value)) {
            return false;
        }

        if (!value.matches("^[1-9]\\d*$")) {
            return false;
        }

        try {
            int num = Integer.parseInt(value);
            return num > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
