package com.project.ftcsp.dec.server.service.hendlefile;

import com.project.ftcsp.dec.server.config.FileConfig;
import com.project.ftcsp.dec.server.dto.FileMoveDto;
import com.project.ftcsp.dec.server.entity.DecHandleFileLogEntity;
import com.project.ftcsp.dec.server.service.BaseDecFileHandleService;
import com.project.ftcsp.dec.server.util.DateUtil;
import com.project.ftcsp.dec.server.util.FileUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.io.File;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 10:26
 * @Description: 文件处理的类型
 * @Version 1.0
 ***/
@Service
public class DecHandleFileService {

    private static final Logger logger = LoggerFactory.getLogger(DecHandleFileService.class);

    private final BaseDecFileHandleService baseDecFileHandleService;

    private final FileConfig fileConfig;

    public DecHandleFileService(BaseDecFileHandleService baseDecFileHandleService,
                                FileConfig fileConfig) {
        this.baseDecFileHandleService = baseDecFileHandleService;
        this.fileConfig = fileConfig;
    }

    /**
     * 移动文件 并且添加记录
     *
     * @param fileMoveDto
     */
    public void moveFile(FileMoveDto fileMoveDto) {
        logger.info("尝试移动文件-{}", fileMoveDto.toString());
        String localFilePath = fileMoveDto.getLocalFilePath();
        File localFile = new File(localFilePath);
        Integer fileContentSaveInDb = fileConfig.getFileContentSaveInDb();
        String fileContent = "";
        if (fileContentSaveInDb == 1) {
            fileContent = FileUtil.file2String(localFile);
        }

        String fileBackUpPath = generateFileFullPath(fileMoveDto);
        String newFilePath = FileUtil.removeFile(localFile, fileBackUpPath);
        if (ObjectUtils.isEmpty(newFilePath)) {
            logger.error("移动文件失败，异常严重!,目标路径-{},原文件-{}", newFilePath, fileMoveDto);
            return;
        }

        DecHandleFileLogEntity entity = new DecHandleFileLogEntity();
        entity.setEntryId(fileMoveDto.getEntryId());
        entity.setSeqNo(fileMoveDto.getSeqNo());
        entity.setFilePath(newFilePath);
        entity.setDealTime(DateUtil.getCurrentDate());
        entity.setFileContent(fileContent);
        entity.setFileType(fileMoveDto.getFileType());
        baseDecFileHandleService.saveEntity(entity);
    }

    /**
     * @param fileMoveDto
     * @return
     */
    private String generateFileFullPath(FileMoveDto fileMoveDto) {
        String backUpFileRoot = fileConfig.getBackUpFileRoot();
        Integer errorFile = fileMoveDto.getErrorFile();
        if (errorFile == 1) {
///         当前文件是  错误的文件
            backUpFileRoot = backUpFileRoot + "\\ERROR\\";
        } else {
///         正常文件 日期格式
            String dateDir = DateUtil.getDateDir();
            backUpFileRoot = backUpFileRoot + "\\" + dateDir;
        }
        return backUpFileRoot;
    }

}
