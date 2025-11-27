package dateDemo;

import java.util.Date;

public class Demo01 {
    public static void main(String[] args) {
        Date date = new Date(0L);
        System.out.println(date);
        date.setTime(1000L);
        System.out.println(date);
    }
}
