package polymorphicDemo;

public class Test {
}


class Animal {
    String name = "动物";

    public void show() {
        System.out.println("Animal----show方法");
    }
}

class Dog extends  Animal {
    String name = "狗";

    @Override
    public void show() {
        System.out.println("Dog ---- show方法");
    }
}