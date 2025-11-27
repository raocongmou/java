import java.io.*;

public class BufferReaderDemo {
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("Copy.java");
        BufferedReader br = new BufferedReader(fr);
        String str = null;
        while((str = br.readLine()) != null) {
            System.out.println(str);
        }
        br.close();
        FileInputStream fis = new FileInputStream("Copy.java");
        InputStreamReader isr = new InputStreamReader(fis);
        BufferedReader br1 = new BufferedReader(isr);
        String str1 = null;
        while((str1 = br1.readLine()) != null) {
            System.out.println(str1);
        }
        br1.close();

    }
}
