package com.rao.test;

import java.util.Random;

public class Test {
    public static void main(String[] args) {
        int[] arr1 = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        int[][] arr2 = new int[4][4];
        Random random = new Random();
        // 打乱一维数组的数据
        for (int i = 0; i < arr1.length; i++) {
            int index = random.nextInt(arr1.length);
            System.out.print(index + " ");
            int temp = arr1[i];
            arr1[i] = arr1[index];
            arr1[index] = temp;
        }
        // for (int i = 0; i < arr1.length; i++) {
        //     System.out.print(arr1[i] + " ");
        // }
        // 放到二维数组里面
        // 二维数组存放元素时的索引
        // int count = 0;
        // for (int i = 0; i < arr2.length; i++) {
        //     for (int j = 0; j < arr2[i].length; j++) {
        //         arr2[i][j] = arr1[count];
        //         count++;
        //     }
        // }
        //
        // for (int i = 0; i < arr2.length; i++) {
        //     for (int j = 0; j < arr2[i].length; j++) {
        //         System.out.print(arr2[i][j] + " ");
        //     }
        //     System.out.println();
        // }
    }
}
