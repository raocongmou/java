import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileDemo {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\86153\\Desktop\\在线预览.txt");
        System.out.println(f.getName());
        System.out.println(f.isFile());
        System.out.println(f.isDirectory());
        long longTime = f.lastModified();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS");
        Date date = new Date(longTime);
        String strTime = sdf.format(date);
        System.out.println(strTime);
    }
}
