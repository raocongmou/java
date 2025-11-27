package bigIntergerDemo01;

import java.math.BigInteger;
import java.util.Random;

public class BigIntegerDemo01 {
    public static void main(String[] args) {
        // Random r = new Random();
        // BigInteger bigInteger = new BigInteger(4, r);
        // System.out.println(bigInteger);
        // BigInteger bigInteger1 = new BigInteger("102", 3);
        // System.out.println(bigInteger1);
        // BigInteger bigInteger2 = BigInteger.valueOf(15);
        // bigInteger2 = BigInteger.valueOf(16);
        // System.out.println(bigInteger2);
        BigInteger bd1 = BigInteger.valueOf(10);
        BigInteger bd2 = BigInteger.valueOf(3);
        // 商和余数
        BigInteger[] divideAndRemainder = bd1.divideAndRemainder(bd2);
        System.out.println(divideAndRemainder.length);
        System.out.println(divideAndRemainder[0]);
        System.out.println(divideAndRemainder[1]);
    }
}
