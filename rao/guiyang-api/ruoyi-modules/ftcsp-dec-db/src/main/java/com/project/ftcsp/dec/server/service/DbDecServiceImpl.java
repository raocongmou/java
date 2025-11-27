package com.project.ftcsp.dec.server.service;

import com.project.ftcsp.dec.server.entity.DecContainerEntity;
import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.entity.DecListEntity;
import com.project.ftcsp.dec.server.entity.DecResultEntity;
import com.project.ftcsp.dec.server.service.impl.DbDecHeadServiceImpl;
import com.project.ftcsp.dec.server.service.impl.DbDecListServiceImpl;
import com.project.ftcsp.dec.server.service.impl.DecContainerServiceImpl;
import com.project.ftcsp.dec.server.service.impl.DecResultServiceImpl;
import com.project.ftcsp.dec.server.util.DateUtil;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 14:58
 * @Description: 数据库操作
 * @Version 1.0
 ***/
@Service
public class DbDecServiceImpl implements BaseDecService {

    private final static Logger logger = LoggerFactory.getLogger(DbDecServiceImpl.class);


    private final DbDecHeadServiceImpl dbDecHeadServiceImpl;
    private final DbDecListServiceImpl dbDecListServiceImpl;
    private final DecContainerServiceImpl containerServiceImpl;
    private final DecResultServiceImpl resultServiceImpl;


    public DbDecServiceImpl(DbDecHeadServiceImpl dbDecHeadServiceImpl,
                            DbDecListServiceImpl dbDecListServiceImpl,
                            DecContainerServiceImpl containerServiceImpl,
                            DecResultServiceImpl resultServiceImpl) {
        this.dbDecHeadServiceImpl = dbDecHeadServiceImpl;
        this.dbDecListServiceImpl = dbDecListServiceImpl;
        this.containerServiceImpl = containerServiceImpl;
        this.resultServiceImpl = resultServiceImpl;
    }

    /**
     * 保存数据
     *
     * @param entity
     */
    @Override
    public void saveEntity(DecHeadEntity entity) {

        entity.setModifyDate(DateUtil.getCurrentDate());
        List<DecListEntity> itemDetails = entity.getItemDetails();
        for (DecListEntity itemDetail : itemDetails) {
            itemDetail.setEntryId(entity.getEntryId());
            itemDetail.setSeqNo(entity.getSeqNo());
            dbDecListServiceImpl.insert(itemDetail);
        }
        List<DecContainerEntity> itemContainers = entity.getItemContainers();
        logger.info("操作回执箱单=");
        containerServiceImpl.insert(entity.getEntryId(), itemContainers);
        logger.info("操作回执dec_result=");
        List<DecResultEntity> itemResults = entity.getItemResults();
        resultServiceImpl.insert(entity.getEntryId(), itemResults);

        logger.info("操作主表dec_head={}", entity.toString());
        dbDecHeadServiceImpl.saveOrUpdate(entity);
    }

    @Override
    public void saveResultEntity(DecResultEntity decResultEntity) {
        resultServiceImpl.insertResult(decResultEntity);
    }

    /**
     * 尝试更新一下出口日期
     *
     * @param entryId
     * @param ieDate
     */
    @Override
    public void tryUpdateIeDate(String entryId, Date ieDate) {
        if (StringUtils.isEmpty(entryId) || Objects.isNull(ieDate)) {
            return;
        }
        dbDecHeadServiceImpl.updateIeDate(entryId, ieDate);
        dbDecHeadServiceImpl.updateExpDate(entryId, ieDate);
    }
}
