import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileInputStreamDemo01 {
    public static void main(String[] args) {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream("text");
            int totalByte = fis.available();
            // 防止读取出来的字符是乱码 扩充缓冲区为512
            byte[] bytes = new byte[totalByte];// available方法不适用大文件读取 byte不支持太大数字
            fis.read(bytes);
            System.out.println(new String(bytes, 0, totalByte));
            // int resut = 0;
            // while ((resut = fis.read(bytes)) != -1) {
            //     System.out.print(new String(bytes, 0, resut));
            // }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
