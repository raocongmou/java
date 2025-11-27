package bigDecimalDemo01;

import java.math.BigDecimal;

public class BigDecimal01 {
    public static void main(String[] args) {
        BigDecimal bigDecimal = BigDecimal.valueOf(0.226);
        System.out.println(bigDecimal);
        BigDecimal bigDecimal1 = new BigDecimal(0.226);
        System.out.println(bigDecimal1);
    }
}
