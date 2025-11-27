package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.entity.DecResultEntity;

import java.util.Date;

public interface BaseDecService {

    void saveEntity(DecHeadEntity entity);

    void saveResultEntity(DecResultEntity decResultEntity);

    void tryUpdateIeDate(String entryId, Date ieDate);


}
