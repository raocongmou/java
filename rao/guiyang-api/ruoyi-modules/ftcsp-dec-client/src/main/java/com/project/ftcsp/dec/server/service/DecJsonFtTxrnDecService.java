package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.convert.JsonFtTxrnDecConvert;
import com.project.ftcsp.dec.server.dto.FileMoveDto;
import com.project.ftcsp.dec.server.entity.DecJsonFtTxrnDecEntity;
import com.project.ftcsp.dec.server.model.json.JsonFtTxrnDecBean;
import com.project.ftcsp.dec.server.service.hendlefile.DecHandleFileService;
import com.project.ftcsp.dec.server.util.FileUtil;
import com.project.ftcsp.dec.server.util.JsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 11:47
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecJsonFtTxrnDecService {

    private final static Logger logger = LoggerFactory.getLogger(DecJsonFtTxrnDecService.class);

    private final static String FILE_TYPE = "JsonFtTxrn";

    private final com.project.ftcsp.dec.server.service.hendlefile.DecHandleFileService decHandleFileService;

    private final BaseDecService baseDecService;

    private final BaseDecJsonFtTxrnDecService baseDecJsonFtTxrnDecService;

    public DecJsonFtTxrnDecService(DecHandleFileService decHandleFileService,
                                   BaseDecService baseDecService,
                                   BaseDecJsonFtTxrnDecService baseDecJsonFtTxrnDecService) {
        this.decHandleFileService = decHandleFileService;
        this.baseDecService = baseDecService;
        this.baseDecJsonFtTxrnDecService =  baseDecJsonFtTxrnDecService;
    }

    public void resolverFile(String filePath) {
        logger.info("DecJsonFtTxrnDecService ,美元离岸价。解析文件-{}", filePath);
        FileMoveDto dto = new FileMoveDto();
        dto.setLocalFilePath(filePath);
        File file = new File(filePath);
        String fileContent = FileUtil.file2String(file);
        JsonFtTxrnDecBean ftTxrnDecBean = JsonUtil.getJsonObject(fileContent, JsonFtTxrnDecBean.class);
        if (Objects.nonNull(ftTxrnDecBean)) {
            List<DecJsonFtTxrnDecEntity> entities = JsonFtTxrnDecConvert.convert(ftTxrnDecBean);
            if (!entities.isEmpty()) {
                doSaveEntity(entities);
                doUpdateHeadIeDate(entities);
                dto.setEntryId(entities.get(0).getEntryId());
                dto.setSeqNo(entities.get(0).getSeqNo());
                dto.setErrorFile(0);
                dto.setFileType(FILE_TYPE);
                decHandleFileService.moveFile(dto);
                return;
            }
        }
        logger.error("DecJsonFtTxrnDecService ,美元离岸价。解析文件{}失败.将移除", filePath);
        dto.setEntryId("ERROR-ENTRY-ID");
        dto.setSeqNo("ERROR-SEQ");
        dto.setErrorFile(1);
        dto.setFileType(FILE_TYPE);
        decHandleFileService.moveFile(dto);
    }

    private void doUpdateHeadIeDate(List<DecJsonFtTxrnDecEntity> entities) {
        String entryId = entities.get(0).getEntryId();
        Date ieDate = entities.get(0).getIeDate();
        //TODO  更新对应的出口日
        logger.info("处理doUpdateHeadIeDate={},{}", entryId, ieDate);
        baseDecService.tryUpdateIeDate(entryId, ieDate);
    }


    public void doSaveEntity(List<DecJsonFtTxrnDecEntity> entities) {
        for (DecJsonFtTxrnDecEntity entity : entities) {
            baseDecJsonFtTxrnDecService.insert(entity);
        }
    }


}
