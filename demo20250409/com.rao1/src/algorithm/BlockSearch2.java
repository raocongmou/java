package algorithm;

public class BlockSearch2 {
    public static void main(String[] args) {
        /*
         * 分块查找
         * 核心思想：
         *       块内无序，块间有序
         * 实现步骤：
         *       1.创建数组blockArr存放每一个块对象的信息
         *       2.先查找blockArr确定要查找的数据属于哪一块
         *       3.再单独遍历这一块数据即可
         * */
        int[] arr = {
                27, 22, 30, 40, 36,
                13, 19, 16, 20,
                7, 10,
                43, 50, 48
        };
        
        // 创建三个块的对象
        Block2 b1 = new Block2(40, 22, 0, 4);
        Block2 b2 = new Block2(20, 13, 5, 8);
        Block2 b3 = new Block2(10, 7, 9, 10);
        Block2 b4 = new Block2(50, 43, 11, 13);
        
        Block2[] blockArr = {b1, b2, b3, b4};
        
        // 定义一个变量来记录要查找的元素
        int number = 48;
        
        // 调用方法，传递索引表，数组，要查找的元素
        int index = getIndex(blockArr, arr, number);
        System.out.println(index);
    }
    
    private static int getIndex(Block2[] blockArr, int[] arr, int number) {
        // 1.确定number是在那一块当中
        int indexBlock = findIndexBlock(blockArr, number);
        if (indexBlock == -1) {
            return -1;
        }
        
        int startIndex = blockArr[indexBlock].getStartIndex();
        int endIndex = blockArr[indexBlock].getEndIndex();
        for (int i = startIndex; i <= endIndex; i++) {
            if (arr[i] == number) {
                return i;
            }
        }
        return -1;
    }
    
    // 定义一个方法，用来确定number在哪一块当中
    public static int findIndexBlock(Block2[] blockArr, int number) {
        // Block b1 = new Block(21, 0, 5);
        // Block b2 = new Block(45, 6, 11);
        // Block b3 = new Block(73, 12, 17);
        // 从0索引开始遍历blockArr，如果number小于max,那么就表示number是在这一块当中的
        for (int i = 0; i < blockArr.length; i++) {
            if (blockArr[i].getMin() <= number && number <= blockArr[i].getMax()) {
                return i;
            }
        }
        return -1;
    }
}

class Block2 {
    private int max; // 最大值
    private int min; // 最小值
    private int startIndex; // 起始索引
    
    private int endIndex; // 结束索引
    
    public Block2() {
    }
    
    public Block2(int max, int min, int startIndex, int endIndex) {
        this.max = max;
        this.min = min;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }
    
    public int getMax() {
        return max;
    }
    
    public void setMax(int max) {
        this.max = max;
    }
    
    public int getMin() {
        return min;
    }
    
    public void setMin(int min) {
        this.min = min;
    }
    
    public int getStartIndex() {
        return startIndex;
    }
    
    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }
    
    public int getEndIndex() {
        return endIndex;
    }
    
    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }
}
