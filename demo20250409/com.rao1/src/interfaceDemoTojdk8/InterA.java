package interfaceDemoTojdk8;

public interface InterA {
    default void show() {
        System.out.println("接口默认方法体");
        show2();
    }

    default void show2() {
        System.out.println("show2");
        show3();
    }

    // 普通的私有方法
    private void show3() {
        System.out.println("show3");
        show4();
    }

    // 静态的私有方法
    private static void show4() {
        System.out.println("show4");
    }

}
