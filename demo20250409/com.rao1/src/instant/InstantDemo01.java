package instant;

import java.time.Instant;

public class InstantDemo01 {
    public static void main(String[] args) {
        /**
         * static Instant now() 获取当前时间的Instant对象(标准时间)
         * static Instant ofXxxx(long epochMilli) 根据(秒/毫秒/纳秒)获取Instant对象
         * ZonedDateTime atZone(ZoneId zone) 指定时区
         * boolean isXxx(Instant otherInstant) 判断系列的方法
         * Instant minusXxx(long millisTosubtract) 减少时间系列的方法
         * Instant plusXxx(long millisTosubtract) 增加时间系列的方法
         */
        // 1.获取当前时间的Instant对象(标准时间)
        Instant now = Instant.now();
        System.out.println(now);

        // 2.根据(秒/毫秒/纳秒) 获取Instant对象
        Instant instant = Instant.ofEpochSecond(0L);
        System.out.println(instant); // 1970-01-01T00:00:00Z

        //
        Instant instant1 = Instant.ofEpochSecond(1L);
        System.out.println(instant1); // 1970-01-01T00:00:01Z

        Instant instant2 = Instant.ofEpochSecond(1L, 1000000000L);
        System.out.println(instant2); // 1970-01-01T00:00:02Z
    }
}
