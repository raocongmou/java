package com.project.ftcsp.dec.server.util;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * @Author
 * @email
 * @Date 2021-05-08 11:12
 * @remark 文件处理逻辑
 **/
@Slf4j
public class FileUtil {

    private final static Logger logger = LoggerFactory.getLogger(FileUtil.class);

    /**
     * file转String
     *
     * @param file
     * @return
     */
    public static String file2String(File file) {
        String encoding = "UTF-8";
        Long fileLength = file.length();
        byte[] fileContent = new byte[fileLength.intValue()];
        FileInputStream in;
        String sReturn = null;
        try {
            in = new FileInputStream(file);
            in.read(fileContent);
            in.close();
            sReturn = new String(fileContent, encoding);
        } catch (IOException e) {
            log.error("file read error : {} ",e.getMessage() ,e );
        }
        return sReturn;
    }


    /**
     * 解析ZIP文件中的json文件
     *
     * @param file
     * @return
     */
    public static String zipFile2String(File file) {
        ZipFile zipFile = null;
        String sReturn = null;
        InputStream is = null;
        String encode = "UTF-8";
        byte[] bytes;
        try {
            zipFile = new ZipFile(file);
            Enumeration entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry zipEntry = (ZipEntry) entries.nextElement();
                if (!zipEntry.isDirectory()) {
                    is = zipFile.getInputStream(zipEntry);
                    bytes = new byte[is.available()];
                    is.read(bytes);
                    sReturn = new String(bytes, encode);
                    break;
                }
            }

        } catch (IOException e) {
            log.error("file read error : {} ",e.getMessage() ,e );
        } finally {
            if (null != zipFile) {
                try {
                    zipFile.close();
                } catch (IOException e) {
                    log.error("file read error : {} ",e.getMessage() ,e );
                }
            }
            if (null != is) {
                try {
                    is.close();
                } catch (IOException e) {
                    log.error("file read error : {} ",e.getMessage() ,e );
                }
            }
        }
        return sReturn;
    }

    /**
     * 移动文件
     *
     * @param file           文件
     * @param backUpFilePath 备份路径
     */
    public static String removeFile(File file, String backUpFilePath) {
        if (backUpFilePath == null || "".equals(backUpFilePath.trim())) {
            logger.error("备份文件夹路径为空!");
            return "";
        }
        boolean dir = createDir(backUpFilePath);
        if (!dir) {
            logger.error("创建文件夹失败！-路径{}", backUpFilePath);
            return "";
        }
        Path path = Paths.get(file.getAbsolutePath());
        String name = file.getName();
        Path newPath = Paths.get(backUpFilePath, name);
        try {
            Path move = Files.move(path, newPath, StandardCopyOption.REPLACE_EXISTING);
            logger.info("移动之后的路径-{}", move.toString());
            return move.toString();
        } catch (IOException e) {
            logger.error("移动文件失败....-目标文件夹={}，文件名={}", backUpFilePath, name);
            logger.error(e.getMessage());
            log.error("file read error : {} ",e.getMessage() ,e );
            return "";
        }
    }

    /**
     * 创建一个文件夹
     *
     * @param dirPath
     * @return
     */
    public static boolean createDir(String dirPath) {
        File file = new File(dirPath);
        if (!file.exists() && !file.isDirectory()) {
            return file.mkdirs();
        }
        return true;
    }


}
