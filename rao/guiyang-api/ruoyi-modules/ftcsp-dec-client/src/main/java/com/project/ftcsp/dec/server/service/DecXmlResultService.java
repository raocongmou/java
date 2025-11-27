package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.convert.XmlResultConvert;
import com.project.ftcsp.dec.server.dto.FileMoveDto;
import com.project.ftcsp.dec.server.entity.DecResultEntity;
import com.project.ftcsp.dec.server.model.xml.result.DEC_RESULT;
import com.project.ftcsp.dec.server.service.hendlefile.DecHandleFileService;
import com.project.ftcsp.dec.server.util.FileUtil;
import com.project.ftcsp.dec.server.util.XmlUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 20:15
 * @Description: 回执的处理
 * @Version 1.0
 ***/
@Service
public class DecXmlResultService {

    private final static Logger logger = LoggerFactory.getLogger(DecXmlResultService.class);

    private final static String FILE_TYPE = "XML-RESULT";

    private final  DecHandleFileService decHandleFileService;

    private final BaseDecService baseDecService;

    public DecXmlResultService(DecHandleFileService decHandleFileService,
                               BaseDecService baseDecService) {
        this.decHandleFileService = decHandleFileService;
        this.baseDecService = baseDecService;
    }

    public void resolverFile(String filePath) {
        logger.info("DecXmlResultService ,全关单解析回执。解析文件-{}", filePath);
        FileMoveDto dto = new FileMoveDto();
        dto.setLocalFilePath(filePath);
        File file = new File(filePath);
        String s = FileUtil.file2String(file);
        DEC_RESULT decResult = XmlUtil.xmlToBean(s, DEC_RESULT.class);
        if (Objects.isNull(decResult)) {
            logger.info("解析xml全关单回执出错,文件路径={}", filePath);
            dto.setEntryId("ERROR-ENTRY-ID");
            dto.setSeqNo("ERROR-SEQ");
            dto.setErrorFile(1);
            dto.setFileType(FILE_TYPE);
            decHandleFileService.moveFile(dto);
            return;
        }
        DecResultEntity decResultEntity = XmlResultConvert.convert(decResult);
        try {
            doSaveEntity(decResultEntity);
        } catch (Exception e) {
            logger.error("保存的逻辑Result的数据失效!{},{},{}", e.getMessage(), e.getLocalizedMessage(), e.getStackTrace());
            dto.setEntryId("ERROR-ENTRY-ID");
            dto.setSeqNo("ERROR-SEQ");
            dto.setErrorFile(1);
            dto.setFileType(FILE_TYPE);
            decHandleFileService.moveFile(dto);
            return;
        }
        dto.setEntryId(decResultEntity.getEntryId());
        dto.setSeqNo(decResultEntity.getSeqNo());
        dto.setErrorFile(0);
        dto.setFileType(FILE_TYPE);
        decHandleFileService.moveFile(dto);
    }

    private void doSaveEntity(DecResultEntity decResultEntity) {
        baseDecService.saveResultEntity(decResultEntity);
    }

}
