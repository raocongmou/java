package algorithm;

public class BinarySearch {
    public static void main(String[] args) {
        // 二分查询 要求数组一定是有序的数组
        int[] arr = {31, 32, 66, 70, 98, 100, 131, 195};
        int number = 70;
        System.out.println(binarySearch(arr, number));
    }

    private static int binarySearch(int[] arr, int number) {
        int min = 0;
        int max = arr.length - 1;
        while (true) {
            // 如果左边索引大于右边索引，说明该数组中不存在number
            if (min > max) {
                return -1;
            }
            int middle = (min + max) / 2;
            // middle索引所在元素大于number
            if (arr[middle] > number) {
                max = middle - 1;
            } else if (arr[middle] < number) {
                // middle索引所在元素小于number
                min = middle + 1;
            } else {
                // middle索引所在元素等于number
                return middle;
            }
        }
    }
}
