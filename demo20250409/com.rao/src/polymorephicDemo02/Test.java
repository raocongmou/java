package polymorephicDemo02;

public class Test {
    public static void main(String[] args) {
        // Person p = new Person("老王", 30);
        // Dog d = new Dog(2, "黑色");
        // p.feedPet(d, "骨头");
        Person p = new Person("老李", 20);
        Dog d = new Dog();
        p.feedPet(d, "狗粮");
    }
}
