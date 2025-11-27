package com.project.ftcsp.dec.server.service.dec;

import com.alibaba.fastjson.JSON;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecHeadEntity;
import com.project.ftcsp.dec.server.service.BaseDecJsonTxrnDecHeadService;
import com.project.ftcsp.dec.server.service.base.BaseApiService;
import org.springframework.stereotype.Service;


@Service
public class ApiDecJsonTxrnDecHeadServiceImpl implements BaseDecJsonTxrnDecHeadService {

    private BaseApiService baseApiService;


    private static final String URL = "/decJsonTxrnDecHead/saveOrUpdate";

    public ApiDecJsonTxrnDecHeadServiceImpl(BaseApiService baseApiService) {
        this.baseApiService = baseApiService;
    }


    @Override
    public void saveOrUpdateHeadEntity(DecJsonTxrnDecHeadEntity entity) {
        baseApiService.sendEncryptedPost(URL, JSON.toJSONString(entity));
    }
}
