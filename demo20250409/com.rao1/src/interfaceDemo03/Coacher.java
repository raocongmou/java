package interfaceDemo03;

public abstract class Coacher extends Person{
    public Coacher(String name, int age) {
        super(name, age);
    }

    public Coacher() {
    }

    public abstract void teach();
}
