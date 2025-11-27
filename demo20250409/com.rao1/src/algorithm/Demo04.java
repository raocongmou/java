package algorithm;

import java.time.LocalDate;
import java.util.Calendar;

public class Demo04 {
    public static void main(String[] args) {
        /*
        * 判断任意的一个年份是闰年还是平年
        * u
        * */

        // JDK7
        // 我们可以把时间设置成为2000年3月1日
        Calendar c = Calendar.getInstance();
        c.set(2000,2,1); // 月份的范围：0~11
        // 再把日历往前减一天
        c.add(Calendar.DAY_OF_MONTH,-1);
        // 当前的时间是28号还是29号？
        int day = c.get(Calendar.DAY_OF_MONTH);
        System.out.println(day);


        // JDK8
        // 月份的范围：1~12
        // 设定时间为2000年3月1日
        LocalDate localDate = LocalDate.of(2000, 3, 1);
        // 把时间往前减一天
        LocalDate localDate1 = localDate.minusDays(1);
        int dayOfMonth = localDate1.getDayOfMonth();
        System.out.println(dayOfMonth);

        // 直接判断当年是不是闰年
        boolean leapYear = localDate.isLeapYear();
        System.out.println(leapYear ? localDate.getYear() +  "是闰年" : localDate.getYear() +  "是平年");
    }
}
