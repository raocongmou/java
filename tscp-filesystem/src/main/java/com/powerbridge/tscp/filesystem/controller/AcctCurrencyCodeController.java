package com.powerbridge.tscp.filesystem.controller;


import com.powerbridge.tscp.filesystem.dto.AjaxResult;
import com.powerbridge.tscp.filesystem.dto.AcctCurrencyCodeDto;
import com.powerbridge.tscp.filesystem.exception.BussinessException;
import com.powerbridge.tscp.filesystem.service.IAcctCurrencyCodeService;
import io.swagger.annotations.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @Description: AcctExchangeRate控制层
 * 注意：该类通过平台代码自动生成，有些地方如：字段处理因通用性问题有缺失，请根据实际情况增加
 * @author: powerbridge@powerbridge.com
 * @Date: 2021年05月28日 11:40:31
 */

@RequestMapping("/acctCurrencyCode")
@RestController
@Api(description="操作接口", tags= {"AcctExchangeRateController"})
public class AcctCurrencyCodeController   {

    @Autowired
    private IAcctCurrencyCodeService acctCurrencyCodeService;

    @PostMapping("/list")
    @ApiOperation(value="列表")
    @ApiResponses({
            @ApiResponse(response= AcctCurrencyCodeDto.class, code = 1, message = "ok")
    })
    public AjaxResult queryAcctCurrencyCodeList() throws BussinessException {

        List<AcctCurrencyCodeDto> currencyList = acctCurrencyCodeService.queryCurrencyList();
        AjaxResult ajaxResult = new AjaxResult();
        ajaxResult.setData(currencyList);
        ajaxResult.setCode(1);
        return ajaxResult;
    }

}
