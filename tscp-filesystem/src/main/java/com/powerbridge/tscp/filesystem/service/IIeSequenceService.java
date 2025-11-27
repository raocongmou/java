package com.powerbridge.tscp.filesystem.service;

import com.baomidou.mybatisplus.service.IService;
import com.powerbridge.tscp.filesystem.entity.IeSequence;
import com.powerbridge.tscp.filesystem.exception.BusinessException;

/**
 * @Description: IeSequence服务层
 * @author: powerbridge@powerbridge.com
 * @Date: 2021年07月01日
 */
public interface IIeSequenceService extends IService<IeSequence> {

    /**
     * 返回单据的最大id
     * @param sequenceName
     * @return
     * @throws BusinessException
     */
    Integer getNextNumber(String sequenceName) throws BusinessException;

    /**
     * 分配多个号码
     * @param sequenceName
     * @param sequenceStep
     * @return
     * @throws BusinessException
     */
    Integer getNextNumbers(String sequenceName,Integer sequenceStep) throws BusinessException;

}
