package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.convert.JsonTxrnDecConvert;
import com.project.ftcsp.dec.server.dto.FileMoveDto;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecHeadEntity;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecListEntity;
import com.project.ftcsp.dec.server.model.json.JsonTxrnDecBean;
import com.project.ftcsp.dec.server.service.hendlefile.DecHandleFileService;
import com.project.ftcsp.dec.server.util.FileUtil;
import com.project.ftcsp.dec.server.util.JsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 13:00
 * @Description: 退税数据
 * @Version 1.0
 ***/
@Service
public class DecJsonTxrnDecService {

    private final static Logger logger = LoggerFactory.getLogger(DecJsonTxrnDecService.class);

    private final static String FILE_TYPE = "JsonTxrn";

    private final com.project.ftcsp.dec.server.service.hendlefile.DecHandleFileService decHandleFileService;


    private final BaseDecService baseDecService;

    private final BaseDecJsonTxrnDecHeadService baseDecJsonTxrnDecHeadService;
    private final BaseDecJsonTxrnDecListService baseDecJsonTxrnDecListService;

    public DecJsonTxrnDecService(DecHandleFileService decHandleFileService,
                                 BaseDecService baseDecService,
                                 BaseDecJsonTxrnDecHeadService baseDecJsonTxrnDecHeadService,
                                 BaseDecJsonTxrnDecListService baseDecJsonTxrnDecListService) {
        this.decHandleFileService = decHandleFileService;
        this.baseDecService = baseDecService;
        this.baseDecJsonTxrnDecHeadService = baseDecJsonTxrnDecHeadService;
        this.baseDecJsonTxrnDecListService = baseDecJsonTxrnDecListService;
    }

    public void resolverFile(String filePath) {
        logger.info("DecJsonTxrnDecHeadService,退税数据，解析文件-{}", filePath);
        FileMoveDto dto = new FileMoveDto();
        dto.setLocalFilePath(filePath);
        File file = new File(filePath);
        String fileContent = FileUtil.file2String(file);
        JsonTxrnDecBean txrnDecBean = JsonUtil.getJsonObject(fileContent, JsonTxrnDecBean.class);
        if (Objects.nonNull(txrnDecBean)) {
            DecJsonTxrnDecHeadEntity headEntity = JsonTxrnDecConvert.convert(txrnDecBean);
            doSaveEntity(headEntity);
            doUpdateHeadIeDate(headEntity);
            dto.setEntryId(headEntity.getEntryId());
            dto.setSeqNo(headEntity.getSeqNo());
            dto.setErrorFile(0);
            dto.setFileType(FILE_TYPE);
            decHandleFileService.moveFile(dto);
            return;
        }
        logger.error("DecJsonTxrnDecService ,退税数据。解析文件{}失败.将移除", filePath);
        dto.setEntryId("ERROR-ENTRY-ID");
        dto.setSeqNo("ERROR-SEQ");
        dto.setErrorFile(1);
        dto.setFileType(FILE_TYPE);
        decHandleFileService.moveFile(dto);
    }

    private void doUpdateHeadIeDate(DecJsonTxrnDecHeadEntity headEntity) {
        String entryId = headEntity.getEntryId();
        Date ieDate = headEntity.getIeDate();
        baseDecService.tryUpdateIeDate(entryId, ieDate);

    }

    @Transactional(rollbackFor = RuntimeException.class)
    public void doSaveEntity(DecJsonTxrnDecHeadEntity headEntity) {
        List<DecJsonTxrnDecListEntity> itemDetails = headEntity.getItemDetails();
        for (DecJsonTxrnDecListEntity itemEntity : itemDetails) {
            itemEntity.setEntryId(headEntity.getEntryId());
            itemEntity.setSeqNo(headEntity.getSeqNo());
            baseDecJsonTxrnDecListService.updateOrInsert(itemEntity);
        }
        baseDecJsonTxrnDecHeadService.saveOrUpdateHeadEntity(headEntity);
    }
}
