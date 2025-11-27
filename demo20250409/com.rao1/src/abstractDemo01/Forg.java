package abstractDemo01;

public class Forg extends Animal{
    public Forg(String name, int age) {
        super(name, age);
    }

    public Forg() {
    }

    @Override
    public void eat() {
        System.out.println("青蛙在吃虫子");
    }
}
