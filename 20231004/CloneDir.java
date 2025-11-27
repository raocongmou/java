import java.io.*;

public class CloneDir {
    public static void main(String[] args) {
        // 拷贝源文目录
        File copySource = new File("E:\\全栈项目\\renren");
        // 拷贝目标目录
        File copyTarget = new File("D:\\copyTarget");
        // 拷贝方法
        copyDir(copySource, copyTarget);
    }

    private static void copyDir(File copySource, File copyTarget) {
        if(copySource.isFile()) {
            FileInputStream fis = null;
            FileOutputStream fos = null;
            try {
                System.out.println("copySource1="+copySource.getAbsolutePath());
                System.out.println("copySource2="+copySource.toString());
                System.out.println("copySource3="+copySource);
                fis = new FileInputStream(copySource);
                // copySource.getAbsolutePath()等价于copySource.toString()
                String strSrc = (copyTarget.getAbsolutePath().endsWith("\\") ? copyTarget.getAbsolutePath() : copyTarget.getAbsolutePath() + "\\") + copySource.getAbsolutePath().substring(3);
                fos = new FileOutputStream(strSrc);
                byte[] b = new byte[1024 * 1024];
                int resCount = 0;
                while ((resCount = fis.read()) != -1) {
                    fos.write(b, 0, resCount);
                }

            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } finally {
                try {
                    fis.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return;
        }
        File[] file = copySource.listFiles();
        for(File fileItem : file) {
            if(fileItem.isDirectory()) {
                String srcPath = fileItem.getAbsolutePath();
                String dest = (copyTarget.getAbsolutePath().endsWith("\\") ? copyTarget.getAbsolutePath() : copyTarget.getAbsolutePath() + "\\") + srcPath.substring(3);
                File newFile = new File(dest);
                if(!newFile.exists()) {
                    newFile.mkdirs();
                }
            }
            copyDir(fileItem, copyTarget);
        }
    }
}
