package algorithm;

public class BubbleSort {
    public static void main(String[] args) {
        // 冒泡排序算法
        int[] arr = {5, 9, 3, 11, 8, 99, 36, 65, 43, 12, 0, 33};
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
                count++;
            }
        }
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
        System.out.println(count);
    }
}
