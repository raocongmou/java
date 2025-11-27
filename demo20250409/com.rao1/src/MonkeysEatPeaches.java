public class MonkeysEatPeaches {
    public static void main(String[] args) {
        int result = getPeaches(11);
        System.out.println(result);
    }
    
    private static int getPeaches(int day) {
        if(day <= 0 || day >= 11) {
            System.out.println("当前时间错误!");
            return -1;
        }
        if(day == 10) {
            return 1;
        } else {
            return (getPeaches(day + 1) + 1) * 2;
        }
    }
    
}
