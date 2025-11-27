package CalendarDemo;

import java.util.Calendar;
import java.util.Date;

public class Demo01 {
    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();
        Date date = new Date(0L);
        calendar.setTime(date);
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH + 1); // 返回0~11 所以要+1
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        String week = getWeek(calendar.get(Calendar.DAY_OF_WEEK));
        System.out.println(year + "-" + month + "-" + day + "-" + week);
    }

    public static String getWeek(int index) {
        String[] arr = {" ", "星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
        return arr[index];
    }
}
