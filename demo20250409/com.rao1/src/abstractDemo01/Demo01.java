package abstractDemo01;

public class Demo01 {
    public static void main(String[] args) {
        Forg f = new Forg("小绿", 1);
        System.out.println(f.getName() + ", " + f.getAge());
        f.eat();
    }
}
