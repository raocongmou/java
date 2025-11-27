package com.project.ftcsp.dec.server.service;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.project.ftcsp.dec.server.entity.*;
import com.project.ftcsp.dec.server.service.impl.DecJsonFtTxrnDecServiceImpl;
import com.project.ftcsp.dec.server.service.impl.DecJsonTxrnDecHeadServiceImpl;
import com.project.ftcsp.dec.server.service.impl.DecJsonTxrnDecListServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@DS("kingbase")
public class DecServerService {

    private DbDecServiceImpl dbDecServiceImpl;

    private DecJsonTxrnDecHeadServiceImpl decJsonTxrnDecService;

    private DecJsonTxrnDecListServiceImpl decJsonTxrnDecListService;
    private DecJsonFtTxrnDecServiceImpl decJsonFtTxrnDecServiceImpl;


    public DecServerService(DbDecServiceImpl dbDecServiceImpl, DecJsonTxrnDecHeadServiceImpl decJsonTxrnDecService, DecJsonTxrnDecListServiceImpl decJsonTxrnDecListService, DecJsonFtTxrnDecServiceImpl decJsonFtTxrnDecServiceImpl) {
        this.dbDecServiceImpl = dbDecServiceImpl;
        this.decJsonTxrnDecService = decJsonTxrnDecService;
        this.decJsonTxrnDecListService = decJsonTxrnDecListService;
        this.decJsonFtTxrnDecServiceImpl = decJsonFtTxrnDecServiceImpl;
    }

    public void saveEntity(DecHeadEntity entity) {
        dbDecServiceImpl.saveEntity(entity);
    }

    public void saveResultEntity(DecResultEntity entity) {
        dbDecServiceImpl.saveResultEntity(entity);
    }

    public void tryUpdateIeDate(String entryId, Date ieDate) {
        dbDecServiceImpl.tryUpdateIeDate(entryId, ieDate);
    }

    public void saveOrUpdate(DecJsonTxrnDecHeadEntity entity) {
        decJsonTxrnDecService.saveOrUpdate(entity);
    }


    public void updateOrInsert(DecJsonTxrnDecListEntity entity) {
        decJsonTxrnDecListService.updateOrInsert(entity);
    }


    public void saveDecJsonFtTxrnDecEntity(DecJsonFtTxrnDecEntity entity) {
        decJsonFtTxrnDecServiceImpl.save(entity);
    }
}
