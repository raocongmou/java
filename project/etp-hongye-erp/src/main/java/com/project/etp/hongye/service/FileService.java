package com.project.etp.hongye.service;

import com.project.etp.hongye.config.ErpConfig;
import com.project.etp.hongye.entity.EtpFileEntity;
import com.project.etp.hongye.service.impl.EtpFileServiceImpl;
import com.project.etp.hongye.util.DateUtil;
import com.project.etp.hongye.util.FileUit;
import com.project.etp.hongye.util.StringUtil;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

import static com.project.etp.hongye.util.FileUit.getPathSeparator;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/7/20 14:45
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class FileService {

    private final EtpFileServiceImpl etpFileServiceImpl;
    private final ErpConfig erpConfig;

    public FileService(EtpFileServiceImpl etpFileServiceImpl, ErpConfig erpConfig) {
        this.etpFileServiceImpl = etpFileServiceImpl;
        this.erpConfig = erpConfig;
    }


    private String getFileRoot() {
        return null;
    }

    /**
     *
     * @param entity
     * @param bytes
     * @return
     */
    public EtpFileEntity saveInvoiceFile(EtpFileEntity entity, byte[] bytes) {
        try {
            return doSaveFile(entity, bytes);
        } catch (IOException e) {
            e.printStackTrace();
        }
        throw new RuntimeException("");
    }

    private EtpFileEntity doSaveFile(EtpFileEntity entity, byte[] bytes) throws IOException {
        if (Objects.isNull(bytes) || bytes.length <= 0) {

        }
        String fileId = StringUtil.uuid();
        entity.setFileId(fileId);
        entity.setInsertDate(DateUtil.now());
        String fullName = getFileDateDirByObjectNo(entity.getObjectNo()) + fileId.substring(0, 9) + "-" + entity.getFileName();
        Files.write(Paths.get(fullName), bytes);
        entity.setFileFullName(fullName);
        etpFileServiceImpl.save(entity);
        return entity;
    }

    /**
     * 根据单据类型 获取文件夹路径
     *
     * @param objectNo
     * @return
     */
    private String getFileDateDirByObjectNo(String objectNo) throws IOException {
        String pathSeparator = getPathSeparator();
        String fileRoot = erpConfig.getFileRoot();
        String dateDir = DateUtil.nowDate().replace("-", pathSeparator);
        fileRoot = fileRoot + pathSeparator + dateDir;
        Files.createDirectories(Paths.get(fileRoot));
        return fileRoot + pathSeparator;
    }

}
