package staticDemo01;


public class StudentTest {
    public static void main(String[] args) {
        Student.teacherName = "阿伟";
        Student s1 = new Student();
        s1.setName("张三");
        s1.setAge(18);
        s1.setGender('男');
        s1.study();
        s1.show();
        Student s2= new Student();
        s2.setName("李四");
        s2.setAge(20);
        s2.setGender('男');
        s2.study();
        s2.show();
        System.out.println("args " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("i:" + args[i]);
        }
    }
}
