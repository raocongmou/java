package com.powerbridge.tscp.filesystem.service.impl;

import com.powerbridge.tscp.filesystem.entity.FileEntity;
import com.powerbridge.tscp.filesystem.dao.FileMapper;
import com.powerbridge.tscp.filesystem.dto.FileModel;
import com.powerbridge.tscp.filesystem.service.IFileService;
import com.powerbridge.tscp.filesystem.exception.BussinessException;
import com.powerbridge.tscp.filesystem.utils.DateUtils;
import org.omg.PortableInterceptor.ServerRequestInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import com.powerbridge.core.util.FileUtil;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.UUID;

/**
 * @Author wizard
 * @email it.wizard@foxmail.com
 * @Date 2020/9/1 16:06
 * @remark
 **/
@Service
public class FileService implements IFileService {
    private static Logger log = LoggerFactory.getLogger(FileService.class);

    private static String errorSplit = "..";

    private static String rootPath = "./file/";

    @Autowired
    private FileMapper fileMapper;

    @Override
    public FileModel storeFile(FileModel fileModel) throws BussinessException {
        MultipartFile multipartFile = null;
        if (fileModel == null || (multipartFile = fileModel.getMultipartFile()) == null) {
            return null;
        }
        String fileName = StringUtils.cleanPath(multipartFile.getOriginalFilename());
        if (fileName.contains(errorSplit)) {
            log.error("尝试添加文件出错，{}", fileModel.toString());
            throw new BussinessException("ERROR 文件名错误!");
        }
        // 取文件名后缀
        String suffixName = fileName.substring(fileName.lastIndexOf("."));
        String createBy = fileModel.getCreateBy();
        String str = DateUtils.getDate("yyyy-MM-dd");
        String[] str1 = str.split("-");
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < str1.length; i++) {
            sb.append("/" + str1[i]);
        }
        // String filePath = rootPath + DateUtils.getDate("yyyyMMdd");
        String filePath = rootPath + sb.toString();
        Path fileStorageLocation = Paths.get(filePath).toAbsolutePath().normalize();
        try {
            Files.createDirectories(fileStorageLocation);
            // fileStorageLocation = fileStorageLocation.resolve(DateUtils.getDateTimeStamp() + "-" + fileName);
            fileStorageLocation = fileStorageLocation.resolve(DateUtils.getDateTimeStamp() + suffixName);
            Files.copy(multipartFile.getInputStream(), fileStorageLocation, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new BussinessException("ERROR 文件存储出错!");
        }
        FileEntity fileEntity = new FileEntity();
        String fileUuid = UUID.randomUUID().toString().replace("-","");
        String fileUrl = fileStorageLocation.toString();
        fileEntity.setFileUuid(fileUuid);
        fileEntity.setFileUrl(fileUrl);
        fileEntity.setCreateTime(new Date());
        fileEntity.setCreateBy(fileModel.getCreateBy());
        fileEntity.setFileName(fileName);
        fileMapper.save(fileEntity);
        fileModel.setFile(null);
        fileModel.setMultipartFile(null);
        fileModel.setCreateBy("");
        fileModel.setFileId(fileUuid);
        fileModel.setFileName(fileName);
        fileModel.setFileUrl(fileUrl);
        return fileModel;
    }

    @Override
    public FileModel loadFileAsResource(FileModel fileModel) throws BussinessException {
        String downUserID = fileModel.getCreateBy(); //下载人，如果需要判断权限。
        FileEntity entity = fileMapper.select(fileModel.getFileId());
        if (entity == null) {
            throw new BussinessException("ERROR 文件不存在，请检查!");
        }
        String filePath = entity.getFileUrl();
        if (filePath == null || filePath.trim().equals("")) {
            throw new BussinessException("ERROR 文件路径不存在，请检查!");
        }
        // if (!checkPermission(downUserID, entity)) {
        //     throw new BussinessException("ERROR 没有对应的权限下载文件!");
        // }
        String fileName = entity.getFileName();
        Path path = Paths.get(filePath);
        File file = new File(fileName);
        log.info(filePath);
        log.info(fileName);
        try {
            byte[] bytes = Files.readAllBytes(path);
            OutputStream output = new FileOutputStream(file);
            BufferedOutputStream bufferedOutput = new BufferedOutputStream(output);
            bufferedOutput.write(bytes);
            bufferedOutput.flush();
            fileModel.setContentLength(bytes.length);
            Integer len = new Integer(fileModel.getContentLength());
            log.info(len.toString());
        } catch (IOException e) {
            e.printStackTrace();
            throw new BussinessException("ERROR 保存文件失败!");
        }
        fileModel.setMultipartFile(null);
        fileModel.setFile(file);
        fileModel.setFileName(fileName);
        return fileModel;
    }
    //    @Override
//    public boolean downloadFile(String fileUuid, HttpServletResponse response) throws BussinessException{
//        boolean isSuccess = false;
//        log.info("downloadFile");
//        log.info(fileUuid);
//
//        FileEntity entity = fileMapper.select(fileUuid);
//        if (entity == null) {
//            throw new BussinessException("ERROR 文件不存在，请检查!");
//        }
//        String filePath = entity.getFileUrl();
//        if (filePath == null || filePath.trim().equals("")) {
//            throw new BussinessException("ERROR 文件路径不存在，请检查!");
//        }
//        log.info(filePath);
//        Path path = Paths.get(filePath);
//        File file = new File(filePath);
//        //String fileName = file.getName();
//        String fileName =  entity.getFileName();
//        try {
//            if (file.exists()) {
//                InputStream inputStream = new BufferedInputStream(new FileInputStream(filePath));
//
//                byte[] buffer = new byte[inputStream.available()];
//                inputStream.read(buffer);
//                inputStream.close();
////                byte[] bytes = Files.readAllBytes(path);
////                OutputStream output = new FileOutputStream(file);
////                BufferedOutputStream bufferedOutput = new BufferedOutputStream(output);
////                bufferedOutput.write(bytes);
////                bufferedOutput.flush();
//                response.reset();
//                fileName = URLEncoder.encode(fileName, "utf-8");
//                fileName = fileName.replace("+", "%20");
////                fileName = new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
//                log.info(fileName);
//                log.info(new Long(file.length()).toString());
//                response.addHeader("Content-Disposition", "attachment;filename=" + fileName);
//                response.addHeader("Content-Length", "" + file.length());
//                OutputStream outputStream = new BufferedOutputStream(response.getOutputStream());
////                byte[] buffer = new byte[1024 *8];
////                int bytesRead = 0;;
////                int len = 0;
////                while ((bytesRead = inputStream.read(buffer)) != -1) {
////                    outputStream.write(buffer,0,bytesRead);
////                    len = len + bytesRead;
////                    log.info(new Integer(bytesRead).toString());
////                }
////                inputStream.close();
////                response.addHeader("Content-Disposition", "attachment;filename=" + fileName);
////                response.addHeader("Content-Length", "" + len);
////                log.info(new Integer(len).toString());
//                response.setContentType("application/octet-stream");
//                outputStream.write(buffer);
////                outputStream.write(bytes);
//                outputStream.flush();
//                outputStream.close();
//                isSuccess = true;
//            }
//        } catch (IOException var8) {
//            var8.printStackTrace();
//        }
//
//        return isSuccess;
//    }
    @Override
    public void downloadFile(String fileUuid, HttpServletResponse response) throws BussinessException{
        log.info("downloadFile");
        log.info(fileUuid);

        FileEntity entity = fileMapper.select(fileUuid);
        if (entity == null) {
            throw new BussinessException("ERROR 文件不存在，请检查!");
        }
        String filePath = entity.getFileUrl();
        if (filePath == null || filePath.trim().equals("")) {
            throw new BussinessException("ERROR 文件路径不存在，请检查!");
        }
        log.info(filePath);
        FileUtil.downloadFile(filePath, response);
    }

    private boolean checkPermission(String downUserID, FileEntity entity) {
        log.info("checkPermission={},{}", downUserID, entity.toString());
        if (entity.getCreateBy().equals(downUserID)) {
            return true;
        }
        //TODO 还需要做具体的权限判断
        return true;
    }
}
