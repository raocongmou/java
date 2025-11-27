package arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Demo01 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // 键盘录入数据添加到集合中
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println("请输入一个整数");
            String numStr = scanner.nextLine();
            int num = Integer.parseInt(numStr);
            if(num < 1 || num > 100) {
                System.out.println("当前数字不在1~100的范围当中，请重新输入");
                continue;
            }
            // 添加到集合中
            // 细节：
            // num: 基本数据类型
            // 集合里面的数据是Integer
            // 在添加数据的时候触发了自动装箱
            list.add(num);

            // 统计集合中所有的数据和
            int sum = getSum(list);
            if(sum > 200) {
                System.out.println("集合中所有的数据和已经满足要求");
                break;
            }
        }
    }

    private static int getSum(ArrayList<Integer> list) {
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            int result = list.get(i);
            sum += result;
        }
        return sum;
    }
}
