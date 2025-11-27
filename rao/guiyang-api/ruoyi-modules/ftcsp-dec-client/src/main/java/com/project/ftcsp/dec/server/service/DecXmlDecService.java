package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.convert.XmlDecConvert;
import com.project.ftcsp.dec.server.dto.FileMoveDto;
import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.model.xml.DecMessage;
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
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecXmlDecService {

    private final static Logger logger =
            LoggerFactory.getLogger(DecXmlDecService.class);

    private final static String FILE_TYPE = "XML-DEC";

    private final DecHandleFileService decHandleFileService;

    private final BaseDecService baseDecService;

    public DecXmlDecService(DecHandleFileService decHandleFileService,
                            BaseDecService baseDecService) {
        this.decHandleFileService = decHandleFileService;
        this.baseDecService = baseDecService;
    }

    public void resolverFile(String filePath) {
        logger.info("DecXmlDecService ,全关单解析。解析文件-{}", filePath);
        FileMoveDto dto = new FileMoveDto();
        dto.setLocalFilePath(filePath);
        File file = new File(filePath);
        String s = FileUtil.file2String(file);
        DecMessage decMessage = XmlUtil.xmlToBean(s, DecMessage.class);
        if (Objects.isNull(decMessage)) {
            logger.error("解析xml全关单出错,文件路径={}", filePath);
            dto.setEntryId("ERROR-ENTRY-ID");
            dto.setSeqNo("ERROR-SEQ");
            dto.setErrorFile(1);
            dto.setFileType(FILE_TYPE);
            decHandleFileService.moveFile(dto);
            return;
        }
        DecHeadEntity entity = XmlDecConvert.convert(decMessage);
        try {
            doSaveEntity(entity);
        } catch (Exception e) {
            logger.error("保存的逻辑DecXml的数据失效!{},{},{}", e.getMessage(), e.getLocalizedMessage(), e.getStackTrace());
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

    /**
     *  无法处理  数据库不通
     * @param entity
     */
    private void doSaveEntity(DecHeadEntity entity) {
        baseDecService.saveEntity(entity);
    }

}
