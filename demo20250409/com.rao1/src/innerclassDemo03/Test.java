package innerclassDemo03;

public class Test {
    public static void main(String[] args) {
        // 匿名内部类
        new Swim() {
            @Override
            public void swimming() {
                System.out.println("游泳健身了解一下");
            }
        }.swimming();

        new Animal() {
            @Override
            void running() {
                System.out.println("动物在跑");
            }
        }.running();
    }
}
