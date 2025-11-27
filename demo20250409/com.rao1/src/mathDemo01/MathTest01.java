package mathDemo01;

import java.io.IOException;

public class MathTest01 {
    public static void main(String[] args) throws IOException {
        // int couter = 0;
        // // 判断三位数中有多少个水仙花数
        // for (int i = 100; i <= 999; i++) {
        //     int ge = i % 10;
        //     int shi = i / 10 % 10;
        //     int bai = i / 100 % 10;
        //     double sum = Math.pow(ge, 3) + Math.pow(shi, 3) + Math.pow(bai, 3);
        //     if(sum == i) {
        //         couter++;
        //         System.out.println(i + "是水仙花数");
        //     }
        // }
        // System.out.println("100-999中有" + couter + "个水仙花数");

        int couter = 0;
        // 判断三位数中有多少个水仙花数
        for (int i = 1000; i <= 9999; i++) {
            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100 % 10;
            int qian = i / 1000 % 10;
            double sum = Math.pow(ge, 4) + Math.pow(shi, 4) + Math.pow(bai, 4) + Math.pow(qian, 4);
            if(sum == i) {
                couter++;
                System.out.println(i + "是四叶草数");
            }
        }
        System.out.println("1000-9999中有" + couter + "个四叶草数");
        // System.out.println(603 / 100 % 10);
        // System.out.println(Runtime.getRuntime().availableProcessors());
        //         // System.out.println(Runtime.getRuntime().maxMemory() / 1024 / 1024);
        //         // Runtime.getRuntime().exec("notepad");
    }
}
