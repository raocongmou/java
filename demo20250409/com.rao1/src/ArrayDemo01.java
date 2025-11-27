import java.util.Arrays;
import java.util.Comparator;

public class ArrayDemo01 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 9, 11, 17};
        // 二分查找
        System.out.println(Arrays.binarySearch(arr, 9)); // 7
        // 把数组拼接成一个字符串
        System.out.println(Arrays.toString(arr));
        // 拷贝数组  注意  包头不包尾  如果传入的索引超出了拷贝的数组对象
        // 那么目标数组多出的元素的值将初始化处理
        int[] copyArr = {};
        copyArr = Arrays.copyOf(arr, 7);
        System.out.println(Arrays.toString(copyArr));
        int[] copyArr2 = new int[13];
        copyArr2 = Arrays.copyOf(arr, 13);
        System.out.println(Arrays.toString(copyArr2));
        // 拷贝数组(指定范围)  也是包头不包尾
        int[] copyArr3 = {};
        copyArr3 = Arrays.copyOfRange(arr, 2, 7);
        System.out.println(Arrays.toString(copyArr3));
        // 填充数组
        int[] copyArr4 = {1, 3, 5, 7, 9};
        Arrays.fill(copyArr4, 100);
        System.out.println(Arrays.toString(copyArr4));
        // 快速排序 不稳定  时间复杂度属于nlog₂n
        // 相对于冒泡排序 速度更快  但是冒泡排序稳定  因为冒泡排序如果遇到有重复元素时 不会交换位置
        int[] arr2 = {5, 1, 7, 8, 3, 11, 22, 6, 9, 6};
        Arrays.sort(arr2);
        System.out.println(Arrays.toString(arr2));
        // 快速排序 正序和倒序  必须是引用数据类型的数组元素
        // 底层原理 以插入排序 + 二分查找来排序
        // 默认把0索引的数据当成是有序的序列，1索引到最后认为是无序的序列
        // 遍历无序的序列得到里面每一个元素，假设当前遍历得到的元素是A元素
        // 把A往有序序列中进行插入，在插入的时候，是利用二分查找去确定A元素的插入点。
        // 拿着A元素，跟插入点的元素进行比较，比较的规则是compare方法的方法体
        // 如果方法的返回值是负数，拿着A继续跟前面的数据进行比较
        // 如果方法的返回值是正数，拿着A继续跟后面的数据进行比较
        // 如果方法的返回值是0.也拿着A跟后面的数据进行比较
        // 直到确定A的最终位置为止。
        
        // compare方法的形式参数：
        // 参数一o1：表示在无序序列中，遍历得到的每一个元素
        // 参数二o2：有序序列中的元素
        
        // 返回值：
        // 负数：表示当前要插入的元素是小的，放在前面
        // 正数：表示当前要插入的元素是大的，放在后面
        // 0：表示当前要插入的元素跟现在的元素比是一样的也会放在后面
        
        // 简单理解：
        // o1 - o2 正序排序
        // o2 - o1 倒序排序
        Integer[] arr3 = {5, 1, 7, 8, 3, 11, 22, 6, 9, 6};
        Arrays.sort(arr3, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }
        });
        System.out.println("正序" + Arrays.toString(arr3));
        Arrays.sort(arr3, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });
        System.out.println("倒序" + Arrays.toString(arr3));
    }
}
