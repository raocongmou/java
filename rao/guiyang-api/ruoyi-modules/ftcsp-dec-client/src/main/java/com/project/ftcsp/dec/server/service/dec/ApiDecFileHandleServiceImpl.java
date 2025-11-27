package com.project.ftcsp.dec.server.service.dec;

import com.alibaba.fastjson.JSON;
import com.project.ftcsp.dec.server.entity.DecHandleFileLogEntity;
import com.project.ftcsp.dec.server.service.BaseDecFileHandleService;
import com.project.ftcsp.dec.server.service.base.BaseApiService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(name = "client.model", havingValue = "true")
public class ApiDecFileHandleServiceImpl implements BaseDecFileHandleService {

    private final BaseApiService baseApiService;

    public static final String URL = "/decFileHandle/save";

    public ApiDecFileHandleServiceImpl(BaseApiService baseApiService) {
        this.baseApiService = baseApiService;
    }
    @Override
    public void saveEntity(DecHandleFileLogEntity entity) {
        this.baseApiService.sendEncryptedPost( URL, JSON.toJSONString(entity));
    }
}
