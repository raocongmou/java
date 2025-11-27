package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecHeadEntity;
import org.springframework.stereotype.Service;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 13:00
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public interface BaseDecJsonTxrnDecHeadService {


    void saveOrUpdateHeadEntity(DecJsonTxrnDecHeadEntity entity);

}
