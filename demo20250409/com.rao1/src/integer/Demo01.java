package integer;

public class Demo01 {
    public static void main(String[] args) {
        // 1.把整数转成二进制
        String str1 = Integer.toBinaryString(100);
        System.out.println(str1);

        // 2.把整数转成八进制
        String str2 = Integer.toOctalString(100);
        System.out.println(str2);
    }
}
