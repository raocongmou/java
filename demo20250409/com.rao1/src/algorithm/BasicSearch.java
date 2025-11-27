package algorithm;

import java.util.ArrayList;

public class BasicSearch {
    public static void main(String[] args) {
        int[] arr = {131, 32, 98, 195, 100, 70, 66, 31, 98};
        int number = 98;
        System.out.println(basicSearch(arr, number));
    }

    // 查询某个元素在数组中的索引
    // 要求：需要考虑重复元素
    private static ArrayList<Integer> basicSearch(int[] arr, int number) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == number) {
                list.add(i);
            }
        }
        return list;
    }
    // 查询某个元素在数组中的索引
    // 要求：不需要考虑重复元素
    // private static int basicSearch(int[] arr, int number) {
    //     int result = -1;
    //     for (int i = 0; i < arr.length; i++) {
    //         if(arr[i] == number) {
    //             result = i;
    //         }
    //     }
    //     return result;
    // }
    // private static boolean basicSearch(int[] arr, int number) {
    //     for (int i = 0; i < arr.length; i++) {
    //         if(arr[i] == number) {
    //             return true;
    //         }
    //     }
    //     return false;
    // }
}
