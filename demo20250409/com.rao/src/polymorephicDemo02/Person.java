package polymorephicDemo02;

public class Person {
    private int age;
    private String name;

    public Person() {
    }

    public Person( String name, int age) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // 喂狗
    // public void feedPet(Dog dog, String something) {
    //     System.out.println("年龄为" + age +"岁的" + name + "养了一只"+ dog.getColor() + "颜色的" + dog.getAge() + "岁的狗");
    //     dog.eat(something);
    // }
    //
    // // 喂猫
    // public void feedPet(Cat cat, String something) {
    //     System.out.println("年龄为" + age + "岁的" + name + "养了一只" + cat.getColor() + "颜色的" + cat.getAge() + "岁的猫");
    //     cat.eat(something);
    // }
    public void feedPet(Animal a, String something) {
        if(a instanceof  Dog) {
            Dog d = (Dog)a;
            System.out.println("年龄为" + age + "岁的" + name + "养了一只" + a.getColor() + "颜色的" + a.getAge() + "岁的狗");
            d.eat(something);
        } else if(a instanceof Cat) {
            Cat c = (Cat)a;
            System.out.println("年龄为" + age + "岁的" + name + "养了一只" + a.getColor() + "颜色的" + a.getAge() + "岁的猫");
            c.eat(something);
        } else {
            System.out.println("没有这样的动物");
        }
    }
}
