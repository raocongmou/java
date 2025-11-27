public class ForRepet {
    public static void main(String[] args) {
        for(int i=2; i<=100; i++) {
            boolean isPrimeNum = false;
            for(int j=2; j<i; j++) {
                if(i % j == 0) {
                    isPrimeNum = true;
                    break;
                }
            }
            if(!isPrimeNum) {
                System.out.println(i);
            }
        }
    }
}