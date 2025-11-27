package algorithm;

import java.util.Random;

public class QuickSort {
    public static void main(String[] args) {
        /*
         * 快速排序：
         *       第一轮：以0索引的数字为基准数，确定基准数在数组中正确的位置
         *       比基准数小的全部在左边，比基准数大的全部在右边
         *       后面以此类推
         * */
        // int[] arr = {6,  2, 7, 9, 3, 4, 5, 10, 8};
        int[] arr = new int[1000000];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt();
        }
        long start = System.currentTimeMillis();
        quickSort(arr, 0, arr.length - 1);
        long end = System.currentTimeMillis();
        
        System.out.println(end - start);
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + ", ");
        // }
    }
    
    /*
     * 参数一：我们要排序的数组
     * 参数二：要排序数组的起始索引
     * 参数三：要排序数组的结束索引
     * */
    public static void quickSort(int[] arr, int i, int j) {
        int start = i;
        int end = j;
        if(start > end) {
            return;
        }
        // 记录基准数
        int baseNumber = arr[i];
        while(start != end) {
            while(true) {
                if(end <= start || arr[end] < baseNumber) {
                    break;
                }
                end--;
            }
            while(true){
                if(end <= start || arr[start] > baseNumber) {
                    break;
                }
                start++;
            }
            // 交换位置
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        // 基准数归位
        int temp = arr[i];
        arr[i] = arr[start];
        arr[start] = temp;
        
        // 确定6左边的范围,重复刚刚所做的事情
        quickSort(arr, i, start - 1);
        // 确定6右边的范围,重复刚刚所做的事情
        quickSort(arr, start + 1, j);
    }
    // public static void quickSort(int[] arr, int i, int j) {
    //     // 定义两个变量记录要查找的范围
    //     int start = i;
    //     int end = j;
    //
    //     // 记录基准数  默认第一次以第一个数字作为基准数==6
    //     int baseNumber = arr[i];
    //
    //     // 利用循环找到要交换的数字
    //     while (start != end) {
    //         // 利用end，从后往前找，找比基准数小的数字
    //         while (true) {
    //             if (end <= start || arr[end] < baseNumber) {
    //                 break;
    //             }
    //             end--;
    //         }
    //         // 利用start 从前往后找 找比基准数大的数字
    //         while (true) {
    //             if (start >= end || arr[start] > baseNumber) {
    //                 break;
    //             }
    //             start++;
    //         }
    //         // 把end和start指向的元素进行交换
    //         int temp = arr[start];
    //         arr[start] = arr[end];
    //         arr[end] = temp;
    //     }
    //
    //     // 当start和end指向了同一个元素的时候，那么上面的循环就会结束
    //     // 表示已经找到了基准数在数组中应存入的位置
    //     // 基准数归为
    //     // 拿着这个范围中的第一个数字和start进行交换
    //     int temp = arr[i];
    //     arr[i] = arr[start];
    //     arr[start] = temp;
    // }
}
