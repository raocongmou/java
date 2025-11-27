package algorithm;

public class Recursion {
    public static void main(String[] args) {
        // 需求：利用递归求5的阶乘
        System.out.println(getFactorialRecursion(6));
    }
    
    public static int getFactorialRecursion(int number) {
        if (number == 1) {
            return 1;
        }
        return number * getFactorialRecursion(number - 1);
    }
}
