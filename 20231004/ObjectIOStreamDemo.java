import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 序列化版本号
 * User; local class incompatible: stream classdesc serialVersionUID = 1163602227711314332, local class serialVersionUID = -6214223437826017868
 * 当我们第一次编译对象输出流后生成了字节码文件  然后再去改User内的代码时  回过头来编译输入流时会发生版本号不一致的问题  我们称之为序列化版本号
 */

public class ObjectIOStreamDemo {
    public static void main(String[] args) throws Exception {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("user"));
        List<User> list = new ArrayList<>();
        list.add(new User(110, "张三"));
        list.add(new User(111, "李四"));
        list.add(new User(112, "王五"));
        oos.writeObject(list);

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("user"));
        List<User> userList = (List<User>)ois.readObject();
        for(User user : userList) {
            System.out.println(user);
        }
        ois.close();
        oos.close();
        oos.flush();
    }
}

class Test {
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("user"));
        List<User> userList = (List<User>)ois.readObject();
        for(User user : userList) {
            System.out.println(user);
        }
        ois.close();
    }
}

class User implements Serializable {
    private static final long serialVersionUID = 1L;
    // transient游离的  不参与序列化
    private transient int id;
    private transient String name;
    private int age;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
