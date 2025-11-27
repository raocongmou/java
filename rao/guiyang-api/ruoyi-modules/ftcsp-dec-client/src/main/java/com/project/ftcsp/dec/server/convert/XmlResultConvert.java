package com.project.ftcsp.dec.server.convert;

import com.project.ftcsp.dec.server.entity.DecResultEntity;
import com.project.ftcsp.dec.server.model.xml.result.DEC_RESULT;
import com.project.ftcsp.dec.server.util.DateUtil;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 20:54
 * @Description: TODO
 * @Version 1.0
 ***/
public class XmlResultConvert {
    public static DecResultEntity convert(DEC_RESULT result) {
        if (result == null) {
            return null;
        }
        DecResultEntity decResultEntity = new DecResultEntity();
        decResultEntity.setSeqNo(result.getCUS_CIQ_NO());
        decResultEntity.setEntryId(result.getENTRY_ID());
        decResultEntity.setNoticeDate(DateUtil.str2UtcDate(result.getNOTICE_DATE()));
        decResultEntity.setChannel(result.getCHANNEL());
        decResultEntity.setNote(result.getNOTE());
        decResultEntity.setCustomsField(result.getCUSTOM_MASTER());
        decResultEntity.setIeDate(DateUtil.str2DateWithLine(result.getI_E_DATE()));
        decResultEntity.setdDate(DateUtil.str2UtcDate(result.getD_DATE()));
        return decResultEntity;
    }

}
