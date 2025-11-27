package lambdaExcecise;

public class GirlFriend {
    private int age;
    private double height;
    private String name;
    
    public GirlFriend() {
    }
    
    public GirlFriend(String name, int age, double height) {
        this.age = age;
        this.height = height;
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setHeight(double height) {
        this.height = height;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return "GirlFriend{" +
                "age=" + age +
                ", height=" + height +
                ", name='" + name + '\'' +
                '}';
    }
}
