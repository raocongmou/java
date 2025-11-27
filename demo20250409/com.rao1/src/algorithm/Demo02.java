package algorithm;

public class Demo02 {
    public static void main(String[] args) {
        System.out.println(toBinaryString(8));
        System.out.println(Integer.toBinaryString(8));
    }

    public static String toBinaryString(int number) {
        // 核心逻辑：不断的去除以2，得到余数。直到商位0就结束
        // 还需要把余数倒着拼接起来

        // 定义一个StringBuilder用来拼接余数
        StringBuilder sb = new StringBuilder();

        // 利用循环不断地除以2获取余数
        while(true) {
            if(number == 0) {
                break;
            }
            // 获取余数 %
            int remainder = number % 2;
            sb.insert(0, remainder);
            // 除以2
            number = number / 2;
        }
        return sb.toString();
    }
}
