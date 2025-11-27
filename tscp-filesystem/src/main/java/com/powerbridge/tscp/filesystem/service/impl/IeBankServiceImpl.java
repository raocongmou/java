
package com.powerbridge.tscp.filesystem.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.powerbridge.core.service.impl.BaseServiceImpl;
import com.powerbridge.tscp.filesystem.dao.IeBankMapper;
import com.powerbridge.tscp.filesystem.dto.*;
import com.powerbridge.tscp.filesystem.entity.IeBank;
import com.powerbridge.tscp.filesystem.exception.BusinessException;
import com.powerbridge.tscp.filesystem.enums.CommonResultEnum;

import com.powerbridge.tscp.filesystem.service.IIeBankService;
import com.powerbridge.tscp.filesystem.service.IIeSequenceService;
import com.powerbridge.tscp.filesystem.utils.CheckParamUtil;
import com.powerbridge.tscp.filesystem.utils.StringUtils;
//import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//@Slf4j
@Service
public class IeBankServiceImpl extends BaseServiceImpl<IeBankMapper, IeBank> implements IIeBankService {

    @Autowired
    private IeBankMapper ieBankMapper;
    @Autowired
    private IIeSequenceService sequenceService;
    private static final Logger logger = LoggerFactory.getLogger(IeBankServiceImpl.class);

    /**
     * 分页查询
     *
     * @param page 分页
     * @param bankDto
     * @return Page<CcpOptUser>
     */
    @Override
    public Page<IeBankDto> queryBankList(Page<IeBankDto> page, IeBankDto bankDto) {
        return page.setRecords(ieBankMapper.queryBankList(page, bankDto));
    }
    /**
     * 列表
     *
     */
    @Override
    public List<IeBankDto> getBankList() {
        return ieBankMapper.getBankList();
    }

    /**
     * 批量删除
     * @param idList 主键集合
     * @return
     */
    @Transactional
    public boolean deleteBySeqNoList(List<String> idList)  throws BusinessException{

        if(idList!=null && idList.size() > 0){
            logger.info("银行第一值  ,{}",idList.get(0).toString());
            logger.info("银行记录  ,{}",idList.toArray().toString());

            //throw new BusinessException("银行记录存在");
        }
        EntityWrapper entityWrapper = new EntityWrapper();
        entityWrapper.in("pkid",idList);
        logger.info("银行记录  ,{}",entityWrapper.toString());
        int count = ieBankMapper.selectCount(entityWrapper);
//        int count = 0;
//        if ( count > 0 ) {
//            throw new BusinessException("平台公司已被员工表使用");
//        }

//        boolean flag = retBool(ieBankMapper.delete(entityWrapper));
        boolean flag = true;
        return flag;
    }

    /**
     * 根据单据编号 判断单据是否存在
     * @param bankCode
     * @return
     */
    public boolean isExistBsc(String bankCode){
        EntityWrapper entityWrapper = new EntityWrapper();
        entityWrapper.eq("bankCode",bankCode);
        int count = ieBankMapper.selectCount(entityWrapper);
        if(count == 0)
            return false;
        return  true;
    }

    /**
     * 删除
     * @param pkid
     */
    @Override
    public void deleteBank(Integer pkid) throws BusinessException{
//        Map<String,Object> paramMap = new HashMap<>();
//        paramMap.put("pkid", pkid);
//        List<HrEmployee> employees = hrEmployeeMapper.selectByMap(paramMap);
//        if(employees!=null && employees.size() > 0){
//            throw new BusinessException("平台公司已被员工表使用");
//        }

        ieBankMapper.deleteBank(pkid);

    }

    /**
     * 添加数据
     * @param BankDto
     * @throws BusinessException
     */
    private void checkData(IeBankDto BankDto) throws BusinessException{

        logger.info("zzzzzzzzzzzzzzzzzzzzzz={}", JSONObject.toJSON(BankDto));
        //参数校验
        CheckParamUtil.getInstance()
                .put(BankDto.getBankCode(), "银行编码")
                .put(BankDto.getBankNameC(), "银行名称")
                .put(BankDto.getBanknameE(), "银行英文名称")
                .checkParameter();
    }

    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT,timeout=3600,rollbackFor=Exception.class)
    @Override
    public IeBankDto insertBank(IeBankDto bankDto) throws BusinessException {
        //检查数据
         checkData(bankDto);


        if (bankDto.getPkid() == null) {
            Integer pkid = sequenceService.getNextNumber("bankid");
            bankDto.setPkid(pkid);
        }
        Map<String,Object> paramMap = new HashMap<>();
        paramMap.put("bankNameC",bankDto.getBankNameC());
//        List<IeBank> banks1 =  ieBankMapper.selectByMap(paramMap);
//
//        if(banks1!=null && banks1.size() > 0){
//            logger.info("银行名称  ,{}",banks1.get(0).toString());
//            logger.info("银行名称  ,{}",banks1.toArray().toString());
//
//            throw new BussinessException("银行名称已存在");
//        }
        IeBank bank = new IeBank();
        BeanUtils.copyProperties(bankDto, bank);

        ieBankMapper.insertBank(bank);



        return bankDto;
    }


    /**
     * 管理 - 修改
     * @methodName updateOptUser
     * @param bankDto
     * @return
     * @throws BusinessException
     * @author SUNWENHAO
     * @date 2019年7月29日 下午1:41:45
     */
    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT,timeout=3600,rollbackFor=Exception.class)
    @Override
    public IeBankDto updateBank(IeBankDto bankDto) throws BusinessException {
        //参数校验
        CheckParamUtil.getInstance()
                .put(bankDto.getBankCode(), "银行编码")
                .put(bankDto.getBankNameC(), "银行名称")
                .checkParameter();

        IeBank bank = ieBankMapper.getBankInfo(bankDto.getPkid());
        if(bank == null) {
            throw new BusinessException(CommonResultEnum.COMMON_ERROR_605);
        }
//        if(!bankDto.getBankNameC().equals(bankDto.getBankNameC())){
//            //检测新的编码是否存在
//            Map<String,Object> paramMap = new HashMap<>();
//            paramMap.put("bankname", bankDto.getBankNameC());
//            List<IeBank> banks = ieBankMapper.selectByMap(paramMap);
//            if(banks!=null && banks.size() > 0){
//                throw new BussinessException("银行名称已被使用");
//            }
//        }
        BeanUtils.copyProperties(bankDto, bank);

        ieBankMapper.updateBank(bank);


        return bankDto;
    }

    /**
     * 查询详情
     * @methodName getOptUserInfo
     * @param pkid
     * @return
     * @throws BusinessException
     * @author SUNWENHAO
     * @date 2019年7月29日 下午2:12:38
     */
    @Override
    public IeBankDto getBankInfo(Integer pkid) throws BusinessException {

        if(StringUtils.isNullToObj(pkid)) {
            throw new BusinessException(CommonResultEnum.COMMON_ERROR_603,"id");
        }

        IeBankDto bankInfo = ieBankMapper.getBankInfo(pkid);


        return bankInfo;
    }


}
