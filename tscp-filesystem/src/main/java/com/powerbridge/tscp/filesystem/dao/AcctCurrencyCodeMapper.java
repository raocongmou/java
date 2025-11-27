package com.powerbridge.tscp.filesystem.dao;

import com.powerbridge.tscp.filesystem.dto.AcctCurrencyCodeDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
@Mapper
public interface AcctCurrencyCodeMapper {


    List<AcctCurrencyCodeDto> queryCurrencyList() ;

}
