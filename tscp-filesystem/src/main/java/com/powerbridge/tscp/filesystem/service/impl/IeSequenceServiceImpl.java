package com.powerbridge.tscp.filesystem.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.powerbridge.tscp.filesystem.dao.IeSequenceMapper;
import com.powerbridge.tscp.filesystem.entity.IeSequence;
import com.powerbridge.tscp.filesystem.service.IIeSequenceService;
import io.swagger.models.auth.In;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.powerbridge.tscp.filesystem.enums.CommonResultEnum;
import com.powerbridge.tscp.filesystem.exception.BusinessException;
import com.powerbridge.tscp.filesystem.utils.CheckParamUtil;

import com.powerbridge.tscp.filesystem.utils.StringUtils;
import com.powerbridge.core.constants.MessageConstants;
import com.powerbridge.core.dto.AjaxResult;
import com.powerbridge.core.service.impl.BaseServiceImpl;
import com.powerbridge.core.util.UUIDGenerator;

//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
@Service
public class IeSequenceServiceImpl extends BaseServiceImpl<IeSequenceMapper, IeSequence> implements IIeSequenceService {

    @Autowired
    private IeSequenceMapper ieSequenceMapper;

    /**
     * 返回单据的最大id
     * @param sequenceName
     * @return
     * @throws BusinessException
     */

    @Override
    public Integer getNextNumber(String sequenceName) throws BusinessException {

        Integer nextNumber = new Integer(0);
        Integer sequenceStep = new Integer(1);

        Map<String, Object> param = new HashMap<>();
        param.put("sequenceName",sequenceName);
        param.put("sequenceStep",sequenceStep);
        param.put("autoNumber",nextNumber);
        ieSequenceMapper.getNextNumber(param);
        nextNumber = Integer.parseInt(param.get("autoNumber").toString());
        if (nextNumber<= 0) {
            throw new BusinessException("无法生成(".concat(sequenceName).concat(")的ID"));
        }
        return nextNumber;
    }
    /**
     * 返回单据的最大id(并分配多个)
     * @param sequenceName
     * @return
     * @throws BusinessException
     */

    @Override
    public Integer getNextNumbers(String sequenceName,Integer sequenceStep) throws BusinessException {

        Integer nextNumber = new Integer(0);

        Map<String, Object> param = new HashMap<>();
        param.put("sequenceName",sequenceName);
        param.put("sequenceStep",sequenceStep);
        param.put("autoNumber",nextNumber);
        ieSequenceMapper.getNextNumber(param);
        nextNumber = Integer.parseInt(param.get("autoNumber").toString());
        if (nextNumber<= 0) {
            throw new BusinessException("无法生成(".concat(sequenceName).concat(")的ID"));
        }
        return nextNumber;
    }

}
