package com.project.ftcsp.dec.server.service.dec;

import com.alibaba.fastjson.JSON;
import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.entity.DecResultEntity;
import com.project.ftcsp.dec.server.entity.UpdateIeDateEntity;
import com.project.ftcsp.dec.server.service.BaseDecService;
import com.project.ftcsp.dec.server.service.base.BaseApiService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@ConditionalOnProperty(name = "client.model", havingValue = "true")
public class ApiDecServiceImpl implements BaseDecService {

    BaseApiService baseApiService;




    public ApiDecServiceImpl(BaseApiService baseApiService) {
        this.baseApiService = baseApiService;
    }

    @Override
    public void saveEntity(DecHeadEntity entity) {
        baseApiService.sendEncryptedPost("/decHead/save",  JSON.toJSONString(entity));
    }

    @Override
    public void saveResultEntity(DecResultEntity decResultEntity) {
        baseApiService.sendEncryptedPost("/decResult/save", JSON.toJSONString(decResultEntity));
    }

    @Override
    public void tryUpdateIeDate(String entryId, Date ieDate) {
        UpdateIeDateEntity entity = new UpdateIeDateEntity();
        entity.setEntryId(entryId);
        entity.setIeDate(ieDate);
        baseApiService.sendEncryptedPost("/decHead/update", JSON.toJSONString(entity));
    }
}
