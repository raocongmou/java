package com.powerbridge.tscp.filesystem.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class FileUtil {

    public static void uploadFile(byte[] file, String filePath, String fileName) throws Exception {
        File targetFile = new File(filePath);
        if(!targetFile.exists()){
            targetFile.mkdirs();
        }
        FileOutputStream out = new FileOutputStream(filePath+fileName);
        out.write(file);
        out.flush();
        out.close();
    }

    public static InputStream getInputStream(String path) throws IOException {

        URL uri = new URL(path);
        InputStream inputStream = uri.openStream();
        return inputStream;
    }

    public static String getFileName(String fullPath) {

        int x = fullPath.lastIndexOf("/");
        String str = fullPath.substring(x+1, fullPath.length());
        return str;
    }
}
