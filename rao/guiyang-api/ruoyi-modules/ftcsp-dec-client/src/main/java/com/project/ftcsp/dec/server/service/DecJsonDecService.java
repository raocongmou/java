package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.convert.JsonDecConvert;
import com.project.ftcsp.dec.server.dto.FileMoveDto;
import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.model.json.JsonDecBean;
import com.project.ftcsp.dec.server.service.hendlefile.DecHandleFileService;
import com.project.ftcsp.dec.server.util.FileUtil;
import com.project.ftcsp.dec.server.util.JsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Objects;


/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 14:38
 * @Description: 全关单的解析
 * @Version 1.0
 ***/
@Service
public class DecJsonDecService {

    private final static Logger logger = LoggerFactory.getLogger(DecJsonDecService.class);

    private final static String FILE_TYPE = "JsonDec";

    private final com.project.ftcsp.dec.server.service.hendlefile.DecHandleFileService decHandleFileService;


    private final BaseDecService baseDecService;

    public DecJsonDecService(DecHandleFileService decHandleFileService,
                             BaseDecService baseDecService) {
        this.decHandleFileService = decHandleFileService;
        this.baseDecService = baseDecService;
    }

    public void resolverFile(String filePath) {
        logger.info("DecJsonDecService ,全关单解析。解析文件-{}", filePath);
        FileMoveDto dto = new FileMoveDto();
        dto.setLocalFilePath(filePath);
        File file = new File(filePath);
        String s = FileUtil.file2String(file);
        JsonDecBean jsonDecBean = JsonUtil.getJsonObject(s, JsonDecBean.class);
        if (Objects.isNull(jsonDecBean)) {
            logger.error("文件解析json出错! 路径-{}", filePath);
            dto.setEntryId("ERROR-ENTRY-ID");
            dto.setSeqNo("ERROR-SEQ");
            dto.setErrorFile(1);
            dto.setFileType(FILE_TYPE);
            decHandleFileService.moveFile(dto);
            return;
        }
        DecHeadEntity entity = JsonDecConvert.convert(jsonDecBean);
        try {
            doSaveEntity(entity);
        } catch (Exception e) {
            logger.error("保存JSON报关单的时候出错，错误信息={},{},{}",
                    e.getStackTrace(), e.getCause(), e.getMessage());
            dto.setEntryId("ERROR-ENTRY-ID");
            dto.setSeqNo("ERROR-SEQ");
            dto.setErrorFile(1);
            dto.setFileType(FILE_TYPE);
            decHandleFileService.moveFile(dto);
            return;
        }

        dto.setEntryId(entity.getEntryId());
        dto.setSeqNo(entity.getSeqNo());
        dto.setErrorFile(0);
        dto.setFileType(FILE_TYPE);
        decHandleFileService.moveFile(dto);
    }

    private void doSaveEntity(DecHeadEntity entity) {

        baseDecService.saveEntity(entity);

    }

}
