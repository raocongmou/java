package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.alibaba.nacos.shaded.com.google.common.base.Preconditions;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.system.domain.IeBanks;
import org.dromara.system.domain.IeInsurCoT;
import org.dromara.system.domain.IeTable3x;
import org.dromara.system.domain.bo.IeBanksBo;
import org.dromara.system.domain.bo.IeInsurCoTBo;
import org.dromara.system.domain.bo.IeInsurcocontacttBo;
import org.dromara.system.domain.bo.IeInsurratetBo;
import org.dromara.system.domain.condition.BaseValueCondition;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.IeTransportcotItemEnum;
import org.dromara.system.mapper.IeBanksMapper;
import org.dromara.system.mapper.IeInsurCoTMapper;
import org.dromara.system.mapper.IeTable3xMapper;
import org.dromara.system.service.IIeInsurCoTService;
import org.dromara.system.service.IIeInsurcocontacttService;
import org.dromara.system.service.IIeInsurratetService;
import org.dromara.system.tools.CommTools;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 保险公司Service业务层处理
 *
 * @author skype
 * @date 2025-02-17
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInsurCoTServiceImpl extends ServiceImpl<IeInsurCoTMapper, IeInsurCoT> implements IIeInsurCoTService {

    private final IeInsurCoTMapper baseMapper;

    @Autowired
    private final IIeInsurcocontacttService ieInsurcocontacttService;

    @Autowired
    private final IIeInsurratetService ieInsurratetService;

    @Autowired
    private final CommFuncServiceImpl commFuncService;


    private final IeBanksMapper ieBanksMapper;

    private final IeTable3xMapper ieTable3xMapper;


    /**
     * 查询保险公司
     *
     * @param InsurCoNo 主键
     * @return 保险公司
     */
    @Override
    public IeInsurCoTVo queryById(String InsurCoNo) {
        IeInsurCoTVo ieInsurCoTVo = baseMapper.selectVoById(InsurCoNo);
        IeInsurcocontacttBo ieInsurcocontacttBo = new IeInsurcocontacttBo();
        ieInsurcocontacttBo.setInsurCoNo(InsurCoNo);
        List<IeInsurcocontacttVo> contactList = ieInsurcocontacttService.queryList(ieInsurcocontacttBo);
        ieInsurCoTVo.setContactList(contactList);
        IeInsurratetBo ieInsurratetBo = new IeInsurratetBo();
        ieInsurratetBo.setInsurCoNo(InsurCoNo);
        List<IeInsurratetVo> rateList = ieInsurratetService.queryList(ieInsurratetBo);
        ieInsurCoTVo.setRateList(rateList);
        LambdaQueryWrapper<IeBanks> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeBanks::getCustNo, InsurCoNo);
        List<IeBanksVo> ieBanks = ieBanksMapper.selectVoList(lqw);
        ieInsurCoTVo.setAccountNoList(ieBanks);
        LambdaQueryWrapper<IeTable3x> table3xLqw = Wrappers.lambdaQuery();
        table3xLqw.eq(IeTable3x::getRefObj, "InsPrpty");
        table3xLqw.eq(IeTable3x::getRefvalueE, ieInsurCoTVo.getInsurCoType());
        IeTable3xVo ieTable3xVo = ieTable3xMapper.selectVoOne(table3xLqw);
        if (ObjectUtils.isNotEmpty(ieTable3xVo)) {
            ieInsurCoTVo.setInsurCoTypeName(ieTable3xVo.getRefValue());
        }
        CommTools.clearStrBlankone(ieInsurCoTVo);
        return ieInsurCoTVo;
    }

    /**
     * 分页查询保险公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险公司分页列表
     */
    @Override
    public TableDataInfo<IeInsurCoTVo> queryPageList(IeInsurCoTBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInsurCoT> lqw = buildQueryWrapper(bo);
        Page<IeInsurCoTVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        LambdaQueryWrapper<IeTable3x> table3xLqw = Wrappers.lambdaQuery();
        table3xLqw.eq(IeTable3x::getRefObj, "InsPrpty");
        List<IeTable3x> gradeList = ieTable3xMapper.selectList(table3xLqw);
        Map<String, IeTable3x> insPrptyMap = gradeList.stream().collect(Collectors.toMap(IeTable3x::getRefvalueE, o -> o));
        List<IeInsurCoTVo> listre = result.getRecords();
        for (IeInsurCoTVo ieInsurCoTVo : listre) {
            ieInsurCoTVo.setInsurCoTypeName(insPrptyMap.get(ieInsurCoTVo.getInsurCoType()) == null ? "" : insPrptyMap.get(ieInsurCoTVo.getInsurCoType()).getRefValue());
        }
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的保险公司列表
     *
     * @param bo 查询条件
     * @return 保险公司列表
     */
    @Override
    public List<IeInsurCoTVo> queryList(IeInsurCoTBo bo) {
        LambdaQueryWrapper<IeInsurCoT> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInsurCoT> buildQueryWrapper(IeInsurCoTBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInsurCoT> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getInsurCoNo()), IeInsurCoT::getInsurCoNo, bo.getInsurCoNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCoNameE()), IeInsurCoT::getCoNameE, bo.getCoNameE());
        lqw.like(StringUtils.isNotBlank(bo.getCoNameC()), IeInsurCoT::getCoNameC, bo.getCoNameC());
        lqw.eq(StringUtils.isNotBlank(bo.getCoAddrE()), IeInsurCoT::getCoAddrE, bo.getCoAddrE());
        lqw.eq(StringUtils.isNotBlank(bo.getCoAddrC()), IeInsurCoT::getCoAddrC, bo.getCoAddrC());
        lqw.eq(StringUtils.isNotBlank(bo.getCityE()), IeInsurCoT::getCityE, bo.getCityE());
        lqw.eq(StringUtils.isNotBlank(bo.getCityC()), IeInsurCoT::getCityC, bo.getCityC());
        lqw.eq(StringUtils.isNotBlank(bo.getStateE()), IeInsurCoT::getStateE, bo.getStateE());
        lqw.eq(StringUtils.isNotBlank(bo.getStateC()), IeInsurCoT::getStateC, bo.getStateC());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryE()), IeInsurCoT::getCountryE, bo.getCountryE());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryC()), IeInsurCoT::getCountryC, bo.getCountryC());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IeInsurCoT::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), IeInsurCoT::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), IeInsurCoT::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getWWW()), IeInsurCoT::getWWW, bo.getWWW());
        lqw.eq(StringUtils.isNotBlank(bo.getZipCode()), IeInsurCoT::getZipCode, bo.getZipCode());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurCoType()), IeInsurCoT::getInsurCoType, bo.getInsurCoType());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurCoverage()), IeInsurCoT::getInsurCoverage, bo.getInsurCoverage());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), IeInsurCoT::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getControl1()), IeInsurCoT::getControl1, bo.getControl1());
        lqw.eq(StringUtils.isNotBlank(bo.getControl2()), IeInsurCoT::getControl2, bo.getControl2());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeInsurCoT::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getAccountNo()), IeInsurCoT::getAccountNo, bo.getAccountNo());
        lqw.like(StringUtils.isNotBlank(bo.getBankName()), IeInsurCoT::getBankName, bo.getBankName());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), IeInsurCoT::getTaxno, bo.getTaxno());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnbank()), IeInsurCoT::getOwnbank, bo.getOwnbank());
        return lqw;
    }

    /**
     * 新增保险公司
     *
     * @param bo 保险公司
     * @return 是否新增成功
     */
    @Override
    public String insertByBo(IeInsurCoTBo bo) {
        IeInsurCoT add = MapstructUtils.convert(bo, IeInsurCoT.class);
        LambdaQueryWrapper<IeInsurCoT> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInsurCoT::getCoNameC, add.getCoNameC());
        Long l = baseMapper.selectCount(lqw);
        Preconditions.checkArgument(l == 0, "公司名称已存在，不能添加");
        Object nextObjno = commFuncService.getNextObjno("IS01", "");
        add.setInsurCoNo(nextObjno.toString());
        validEntityBeforeSave(add);
        if (CollectionUtils.isNotEmpty(bo.getInsertContactList())) {
            bo.getInsertContactList().forEach(item -> {
                item.setInsurCoNo(add.getInsurCoNo());
            });
            ieInsurcocontacttService.insertBatch(bo.getInsertContactList());
        }
        if (CollectionUtils.isNotEmpty(bo.getInsertRateList())) {
            bo.getInsertRateList().forEach(item -> {
                item.setInsurCoNo(add.getInsurCoNo());
            });
            ieInsurratetService.insertBatch(bo.getInsertRateList());
        }

        List<IeBanksBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(accountNoList, IeBanks.class);
            convert.forEach(item -> {
                item.setCustNo(add.getInsurCoNo());
                Long nextObjid = (Long) commFuncService.getNextObjid("IE_BANKS_ID");
                item.setBandNo(nextObjid);
                item.setItem1(IeTransportcotItemEnum.INSURCOT.getCode());
            });
            add.setAccountNo(convert.get(0).getAccountNo());
            ieBanksMapper.saveBatchCom(convert);
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInsurCoNo(add.getInsurCoNo());
        }

        return add.getInsurCoNo();
    }

    /**
     * 修改保险公司
     *
     * @param bo 保险公司
     * @return 是否修改成功
     */
    @Override
    public String updateByBo(IeInsurCoTBo bo) {
        IeInsurCoT update = MapstructUtils.convert(bo, IeInsurCoT.class);
        validEntityBeforeSave(update);
        LambdaQueryWrapper<IeInsurCoT> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInsurCoT::getCoNameC, update.getCoNameC());
        lqw.ne(IeInsurCoT::getInsurCoNo, update.getInsurCoNo());
        Long l = baseMapper.selectCount(lqw);
        Preconditions.checkArgument(l == 0, "公司名称已存在，不能添加");
        if (CollectionUtils.isNotEmpty(bo.getInsertContactList())) {
            bo.getInsertContactList().forEach(item -> {
                item.setInsurCoNo(update.getInsurCoNo());
            });
            ieInsurcocontacttService.insertBatch(bo.getInsertContactList());
        }
        if (CollectionUtils.isNotEmpty(bo.getUpdateContactList())) {
            ieInsurcocontacttService.updateBatch(bo.getUpdateContactList());
        }
        if (CollectionUtils.isNotEmpty(bo.getDeleteContactList())) {
            ieInsurcocontacttService.deleteWithValidByIds(bo.getDeleteContactList(), false);
        }
        if (CollectionUtils.isNotEmpty(bo.getInsertRateList())) {
            bo.getInsertRateList().forEach(item -> {
                item.setInsurCoNo(update.getInsurCoNo());
            });
            ieInsurratetService.insertBatch(bo.getInsertRateList());
        }
        if (CollectionUtils.isNotEmpty(bo.getUpdateRateList())) {
            ieInsurratetService.updateBatch(bo.getUpdateRateList());
        }
        if (CollectionUtils.isNotEmpty(bo.getDeleteRateList())) {
            ieInsurratetService.deleteWithValidByIds(bo.getDeleteRateList(), false);
        }
        List<IeBanksBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(accountNoList, IeBanks.class);
            convert.forEach(item -> {
                item.setCustNo(update.getInsurCoNo());
                Long nextObjid = (Long) commFuncService.getNextObjid("IE_BANKS_ID");
                item.setBandNo(nextObjid);
                item.setItem1(IeTransportcotItemEnum.INSURCOT.getCode());
            });
            ieBanksMapper.saveBatchCom(convert);
        }
        List<IeBanksBo> updateAccountNoList = bo.getUpdateAccountNoList();
        if (CollectionUtils.isNotEmpty(updateAccountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(updateAccountNoList, IeBanks.class);
            ieBanksMapper.updateBatchById(convert);
        }
        List<String> deleteAccountNoList = bo.getDeleteAccountNoList();
        if (CollectionUtils.isNotEmpty(deleteAccountNoList)) {
            ieBanksMapper.deleteBatchIds(deleteAccountNoList);
        }
        baseMapper.updateById(update);
        return update.getInsurCoNo();
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInsurCoT entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除保险公司信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        Boolean flag = true;
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        try {
            baseMapper.deleteByIds(ids);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeInsurCoTBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeInsurCoTBo> IeInsurCoTBos) {
        List<IeInsurCoT> IeInsurCoTs = BeanUtil.copyToList(IeInsurCoTBos, IeInsurCoT.class);
        return baseMapper.saveBatchCom(IeInsurCoTs);
    }

    public Page<IeInsurCoT> selectPageForPay(BaseValueCondition baseValueCondition) {
        Page<IeInsurCoT> page = new Page<>(baseValueCondition.getPageNum(), baseValueCondition.getPageSize());
        QueryWrapper<IeInsurCoT> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(baseValueCondition.getValue())) {
            queryWrapper.like("CoNameC", baseValueCondition.getValue())
                .or().like("InsurCoNo", baseValueCondition.getValue());
        }
        return page(page, queryWrapper);
    }

    public IeInsurCoT selectByNameNo(String companyNo, String rcvCoName) {
        QueryWrapper<IeInsurCoT> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("CoNameC", rcvCoName).eq("InsurCoNo", companyNo);
        return getOne(queryWrapper);
    }
}

