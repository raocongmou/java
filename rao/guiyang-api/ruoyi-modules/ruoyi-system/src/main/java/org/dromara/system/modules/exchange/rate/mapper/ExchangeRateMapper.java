package org.dromara.system.modules.exchange.rate.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.modules.exchange.rate.domain.BaseExchangeRateDto;

import java.util.List;

@Mapper
@DS("kingbase")
public interface ExchangeRateMapper {


    @DS("sqlserver")
    List<BaseExchangeRateDto> queryList(String date);


    int countById(Long id);

    void updateRate(BaseExchangeRateDto rateDto);

    Long countRateNums();

    void insertRate(BaseExchangeRateDto rateDto);
}
