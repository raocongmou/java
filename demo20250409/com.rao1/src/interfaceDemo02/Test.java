package interfaceDemo02;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        InterImpl interImpl = new InterImpl();
        interImpl.method();

        Scanner sc = new Scanner(System.in);
        sc.next();
    }
}
