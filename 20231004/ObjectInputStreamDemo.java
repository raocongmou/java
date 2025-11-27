import java.io.*;

public class ObjectInputStreamDemo {
    public static void main(String[] args) throws Exception {
        // 序列化对象
        FileOutputStream fos = new FileOutputStream("student");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        Students s = new Students(110, "zhangsan");
        oos.writeObject(s);
        // 反序列化对象
        FileInputStream fis = new FileInputStream("student");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Object o = ois.readObject();
        System.out.println(o);
        fis.close();
        fos.close();
        fos.flush();
    }
}

class Students implements Serializable {
    int no;
    String name;

    public Students(int no, String name) {
        this.no = no;
        this.name = name;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Students{" +
                "no=" + no +
                ", name='" + name + '\'' +
                '}';
    }
}
