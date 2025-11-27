package dateDemo;

import java.util.Date;

public class Demo02 {
    public static void main(String[] args) {
        Date date = new Date(0L);
        long time = date.getTime();
        time = time + 1000L * 60 * 60 * 24 * 365;
        date.setTime(time);
        System.out.println(date);
    }
}
