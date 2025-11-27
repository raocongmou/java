package com.powerbridge.tscp.filesystem.service.impl;

import com.powerbridge.tscp.filesystem.dao.AcctCurrencyCodeMapper;
import com.powerbridge.tscp.filesystem.dto.AcctCurrencyCodeDto;

import com.powerbridge.tscp.filesystem.service.IAcctCurrencyCodeService;

import com.powerbridge.tscp.filesystem.exception.BussinessException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * @Author wizard
 * @email it.wizard@foxmail.com
 * @Date 2020/9/1 16:06
 * @remark
 **/
@Service
public class AcctCurrencyCodeService implements IAcctCurrencyCodeService {
    private static Logger log = LoggerFactory.getLogger(AcctCurrencyCodeService.class);

    @Autowired
    private AcctCurrencyCodeMapper acctCurrencyCodeMapper;

    @Override
    public List<AcctCurrencyCodeDto> queryCurrencyList() throws BussinessException {
        return acctCurrencyCodeMapper.queryCurrencyList();
    }

}
