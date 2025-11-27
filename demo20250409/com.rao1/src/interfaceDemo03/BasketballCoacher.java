package interfaceDemo03;

public class BasketballCoacher extends Coacher{
    public BasketballCoacher(String name, int age) {
        super(name, age);
    }

    public BasketballCoacher() {
    }

    @Override
    public void teach() {
        System.out.println("篮球教练在教篮球");
    }
}
