package com.project.ftcsp.dec.server.convert;

import com.project.ftcsp.dec.server.entity.DecJsonFtTxrnDecEntity;
import com.project.ftcsp.dec.server.model.json.JsonFtTxrnDecBean;
import com.project.ftcsp.dec.server.util.DateUtil;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 11:34
 * @Description: TODO
 * @Version 1.0
 ***/
public class JsonFtTxrnDecConvert {

    public static List<DecJsonFtTxrnDecEntity> convert(JsonFtTxrnDecBean jsonFtTxrnDecBean) {
        List<DecJsonFtTxrnDecEntity> entities = new ArrayList<>();
        List<JsonFtTxrnDecBean.JsonFtTxrnDecDataBean> data = jsonFtTxrnDecBean.getData();
        if (CollectionUtils.isEmpty(data)) {
            return entities;
        }
        data.forEach(item -> entities.add(convertEntity(item)));
        return entities;
    }

    private static DecJsonFtTxrnDecEntity convertEntity(JsonFtTxrnDecBean.JsonFtTxrnDecDataBean item) {
        DecJsonFtTxrnDecEntity entity = new DecJsonFtTxrnDecEntity();
        entity.setEntryId(item.getEntryId());
        entity.setgNo(item.getgNo());
        entity.setIeDate(DateUtil.format(item.getIeDate()));
        entity.setUsdPrice(item.getUsdPrice());
        entity.setSeqNo(item.getSeqNo());
        entity.setModifyDate(DateUtil.getCurrentDate());
        return entity;
    }

}
