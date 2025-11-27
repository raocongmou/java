
package com.powerbridge.tscp.filesystem.controller;
import com.baomidou.mybatisplus.plugins.Page;
import com.powerbridge.core.constants.MessageConstants;
import com.powerbridge.core.controller.BaseController;
import com.powerbridge.core.dto.AjaxResult;
//import com.powerbridge.core.dto.AjaxResult;
import com.powerbridge.tscp.filesystem.dto.*;
import com.powerbridge.tscp.filesystem.entity.IeBank;
import com.powerbridge.tscp.filesystem.exception.BusinessException;
import com.powerbridge.tscp.filesystem.service.IIeBankService;
import io.swagger.annotations.*;
//import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**
 * @Description: IeBank控制层
 * 注意：该类通过平台代码自动生成，有些地方如：字段处理因通用性问题有缺失，请根据实际情况增加
 * @author: powerbridge@powerbridge.com
 * @Date: 2021年05月28日 11:40:31
 */
//@Slf4j
@RequestMapping("/bank")
@RestController
@Api(description="银行资料  操作接口", tags= {"IeBankController"})
public class IeBankController extends BaseController<IIeBankService, IeBank>   {

    @Autowired
    private IIeBankService ieBankService;

    /**
     * 银行 - 增加
     * @param bankDto
     * @return
     * @throws BusinessException
     * @author SUNWENHAO
     * @date 2021年5月28日 下午2:29:09
     */
    @PostMapping("/add")
    @ApiOperation(value="银行 - 增加")
    @ApiResponses({
            @ApiResponse(response=IeBankDto.class, code = 1, message = "ok")
    })
    public AjaxResult insertBank(@RequestBody IeBankDto bankDto) throws BusinessException {

        IeBankDto ieBankDto = ieBankService.insertBank(bankDto);
        AjaxResult ajaxResult = new AjaxResult();
        ajaxResult.setData(ieBankDto);
        ajaxResult.setCode(1);
        return ajaxResult;
//        return json(MessageConstants.PB_STATUS_SUCCESS, ieBankDto);
    }

    @PostMapping("/delete")
    @ApiOperation(value="银行 - 删除")
    @ApiResponses({
            @ApiResponse(response=Boolean.class, code = 1, message = "ok")
    })
    public AjaxResult deleteBank(@RequestParam("pkid") Integer pkid) throws BusinessException {
        try {
            ieBankService.deleteBank(pkid);
        } catch (BusinessException e) {
            return null;
        }
        AjaxResult ajaxResult = new AjaxResult();
        ajaxResult.setData(null);
        ajaxResult.setCode(1);
        return ajaxResult;
//        return result(MessageConstants.PB_STATUS_SUCCESS);
    }

    @DeleteMapping("/deleteByList")
    @ApiOperation(value="银行 -批量删除")
    @ApiResponses({
            @ApiResponse(response=Boolean.class, code = 1, message = "ok")
    })
    public AjaxResult deleteBankByList(@ApiParam(value="idList", name="idList", required=true)  @RequestParam String idList) {
        AjaxResult ajaxResult = new AjaxResult();
        try {
            //获取前台传输的oid集合
            boolean flag = ieBankService.deleteBySeqNoList(Arrays.asList(idList.split(",")));
            if (flag) {
                ajaxResult.setCode(1);
            } else {
                ajaxResult.setCode(0);
            }
        } catch (Exception e) {
            ajaxResult.setCode(0);
            //log.error("deleteBankByList()--err", e);
        }
        return ajaxResult;
    }
    /**
     * 银行列表
     */

    @GetMapping("/list")
    @ApiOperation(value="银行-列表")
    @ApiResponses({
            @ApiResponse(response= IeBankDto.class, code = 1, message = "ok")
    })
    public AjaxResult queryBankList(IeBankDto bankDto) throws BusinessException {

        Page<IeBankDto> page = getPage();  // 分页

        Page<IeBankDto> IeBankPage = ieBankService.queryBankList(page, bankDto);
        int total = (int) page.getTotal();
        return json(MessageConstants.PB_STATUS_SUCCESS, IeBankPage.getRecords(), total);
    }
    /**
     * 银行 - 详情
     * @param pkid
     * @return
     * @throws BusinessException
     * @author SUNWENHAO
     * @date 2021年5月28日 下午2:14:47
     */
    @GetMapping("/bankInfo")
    @ApiOperation(value="银行 - 详情")
    @ApiResponses({
            @ApiResponse(response=IeBank.class, code = 1, message = "ok")
    })
    public AjaxResult getBankInfo(@RequestParam("pkid") Integer pkid) throws BusinessException {

        IeBankDto bankDto = ieBankService.getBankInfo(pkid);

        return json(MessageConstants.PB_STATUS_SUCCESS, bankDto);
    }



    /**
     * 银行 - 修改
     * @param bankDto
     * @return
     * @throws BusinessException
     * @author SUNWENHAO
     * @date 2021年5月28日 下午2:17:10
     */
    @PostMapping("/update")
    @ApiOperation(value="银行 - 修改")
    @ApiResponses({
            @ApiResponse(response=IeBankDto.class, code = 1, message = "ok")
    })
    public AjaxResult updateBank(@RequestBody IeBankDto bankDto) throws BusinessException {

        IeBankDto result;
        result = ieBankService.updateBank(bankDto);

        return json(MessageConstants.PB_STATUS_SUCCESS, result);
    }




}
