package com.powerbridge.tscp.filesystem.service;

import com.powerbridge.tscp.filesystem.dto.AcctCurrencyCodeDto;
import com.powerbridge.tscp.filesystem.entity.AcctCurrencyCode;
import com.powerbridge.tscp.filesystem.exception.BussinessException;


import java.util.List;


public interface IAcctCurrencyCodeService {

    List<AcctCurrencyCodeDto> queryCurrencyList() throws BussinessException;

}
