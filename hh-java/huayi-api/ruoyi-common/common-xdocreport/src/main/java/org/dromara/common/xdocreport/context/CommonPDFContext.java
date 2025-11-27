package org.dromara.common.xdocreport.context;

import org.dromara.common.xdocreport.service.CommonPDFService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class  CommonPDFContext {


    @Autowired
    Map<String, CommonPDFService> pdfServiceMap = new ConcurrentHashMap<>();

    public CommonPDFService getPdfService(String type){
        CommonPDFService commonPDFService = pdfServiceMap.get(type);
        if (commonPDFService == null){
            throw new RuntimeException("策略模式没找到对应实现类");
        }
        return commonPDFService;
    }
}
