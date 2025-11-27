import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.OutputStreamWriter;

public class BufferedWriteDemo {
    public static void main(String[] args) throws Exception {
        // 字节输出流
        FileOutputStream fw = new FileOutputStream("copy", true);
        // 转换流/包装流
        OutputStreamWriter osw = new OutputStreamWriter(fw);
        // 缓冲流
        BufferedWriter bw = new BufferedWriter(osw);
        // 写入
        bw.write("public static void main(String[] args) {}");
        bw.flush();
        bw.close();
        BufferedWriter bw1 = new BufferedWriter(new FileWriter("copy1", true));
        bw1.write("我是一个字符文件输出流");
        bw1.flush();
        bw1.close();

    }
}
