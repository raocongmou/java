package algorithm;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Demo03 {
    public static void main(String[] args) throws ParseException {
        // 请使用代码实现计算你活了多少天，用JDK7和JDK8两种方式完成

        // JDk7
        // 规则：只要对时间进行计算或者判断，都需要先获取当前时间对的毫秒值
        // 1.计算出生年月日的毫秒值
        String birthday = "1995年9月22日";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
        Date date = sdf.parse(birthday);
        long birthdayTime = date.getTime();
        long now = System.currentTimeMillis();
        long timeDiff = now - birthdayTime;
        System.out.println(timeDiff /1000 / 60 / 60 / 24); // 10887天

        // JDK8
        LocalDate birthday1 = LocalDate.of(1995, 9, 22);
        LocalDate now1 = LocalDate.now();
        long timeDiff1 = ChronoUnit.DAYS.between(birthday1, now1);
        System.out.println(timeDiff1);
    }
}
