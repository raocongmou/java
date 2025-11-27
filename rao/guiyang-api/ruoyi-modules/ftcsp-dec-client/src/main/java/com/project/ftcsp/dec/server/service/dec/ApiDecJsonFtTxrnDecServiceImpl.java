package com.project.ftcsp.dec.server.service.dec;

import com.alibaba.fastjson.JSON;
import com.project.ftcsp.dec.server.entity.DecJsonFtTxrnDecEntity;
import com.project.ftcsp.dec.server.service.BaseDecJsonFtTxrnDecService;
import com.project.ftcsp.dec.server.service.base.BaseApiService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;


@Service
@ConditionalOnProperty(name = "client.model", havingValue = "true")
public class ApiDecJsonFtTxrnDecServiceImpl implements BaseDecJsonFtTxrnDecService {

    private BaseApiService baseApiService;

    public ApiDecJsonFtTxrnDecServiceImpl(BaseApiService baseApiService) {
        this.baseApiService = baseApiService;
    }

    public static final String URL = "/decJsonFtTxrnDec/save";

    @Override
    public void insert(DecJsonFtTxrnDecEntity entity) {
        baseApiService.sendEncryptedPost(URL, JSON.toJSONString(entity));
    }
}
