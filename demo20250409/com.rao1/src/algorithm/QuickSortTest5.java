
package algorithm;

public class QuickSortTest5 {
    public static void main(String[] args) {
        /*
         * 快速排序：
         *       第一轮：以0索引的数字为基准数，确定基准数在数组中正确的位置
         *       比基准数小的全部在左边，比基准数大的全部在右边
         *       后面以此类推
         * */
        int[] arr = {6, 2, 7, 9, 3, 4, 5, 10, 8};
        quickSort(arr, 0, arr.length - 1);
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i != arr.length - 1) {
                System.out.print(arr[i] + ", ");
            } else {
                System.out.print(arr[i]);
            }
        }
        System.out.println("]");
        
        
    }
    
    private static void quickSort(int[] arr, int i, int j) {
        int start = i;
        int end = j;
        
        if (end < start) {
            return;
        }
        
        int baseNumber = arr[i];
        
        while (end != start) {
            while (true) {
                if (end <= start || arr[end] < baseNumber) {
                    break;
                }
                
                end--;
            }
            
            while (true) {
                if (end <= start || arr[start] > baseNumber) {
                    break;
                }
                start++;
            }
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        
        int temp = arr[i];
        arr[i] = arr[end];
        arr[end] = temp;
        quickSort(arr, i, start - 1);
        quickSort(arr, start + 1, j);
    }
    
}
