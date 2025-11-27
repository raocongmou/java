package com.project.ftcsp.dec.server.service.dec;

import com.alibaba.fastjson.JSON;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecListEntity;
import com.project.ftcsp.dec.server.service.BaseDecJsonTxrnDecListService;
import com.project.ftcsp.dec.server.service.base.BaseApiService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(name = "client.model", havingValue = "true")
public class ApiDecJsonTxrnDecListServiceImpl implements BaseDecJsonTxrnDecListService {


    private BaseApiService baseApiService;


    private static final String URL = "/decJsonTxrnDecList/updateOrInsert";

    public ApiDecJsonTxrnDecListServiceImpl(BaseApiService baseApiService) {
        this.baseApiService = baseApiService;
    }

    @Override
    public void updateOrInsert(DecJsonTxrnDecListEntity itemEntity) {
        baseApiService.sendEncryptedPost(URL, JSON.toJSONString(itemEntity));
    }
}
