import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    public static void main(String[] args) {
        try {
            PrintStream ps = new PrintStream(new FileOutputStream("log"));
            System.setOut(ps);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS");
            Date date = new Date();
            String str = sdf.format(date);
            System.out.println(str + "dosome()方法被调用");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
