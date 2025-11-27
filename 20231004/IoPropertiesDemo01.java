import java.io.FileReader;
import java.util.Properties;

public class IoPropertiesDemo01{
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("settingText");
        Properties p = new Properties();
        p.load(fr);
        String username = p.getProperty("username");
        System.out.println(username);
        String password = p.getProperty("password");
        System.out.println(password);
    }
}
