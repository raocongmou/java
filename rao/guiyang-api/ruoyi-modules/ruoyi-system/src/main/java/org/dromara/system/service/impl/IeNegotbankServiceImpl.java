package org.dromara.system.service.impl;


import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeNegotbank;
import org.dromara.system.domain.bo.IeNegotbankBo;
import org.dromara.system.domain.vo.IeNegotbankVo;
import org.dromara.system.mapper.IeNegotbankMapper;
import org.dromara.system.service.IAcctCurrencycodeService;
import org.dromara.system.service.IIeCmpytinfotService;
import org.dromara.system.service.IIeNegotbankService;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-27
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeNegotbankServiceImpl extends ServiceImpl<IeNegotbankMapper, IeNegotbank> implements IIeNegotbankService {

    private final IeNegotbankMapper baseMapper;
    private final IIeCmpytinfotService ieCmpytinfotService;
    private final IAcctCurrencycodeService iAcctCurrencycodeService;

    /**
     * 查询【请填写功能名称】
     *
     * @param NegoBankAbb 主键
     * @return 【请填写功能名称】
     */
    @Override
    public IeNegotbankVo queryById(String NegoBankAbb){
        IeNegotbankVo ieNegotbankVo = baseMapper.selectVoById(NegoBankAbb);
        transition(List.of(ieNegotbankVo));
        return ieNegotbankVo;
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<IeNegotbankVo> queryPageList(IeNegotbankBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeNegotbank> lqw = buildQueryWrapper(bo);
        Page<IeNegotbankVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeNegotbankVo> listre = result.getRecords();
        transition(listre);
        return TableDataInfo.build(result);
    }

    private void transition(List<IeNegotbankVo> listre) {
        Set<String> coNameJcSet = new HashSet<>();
        Set<String> currencyCodeSet = new HashSet<>();

        listre.forEach(item -> {
            if (StringUtils.isNotEmpty(item.getConamejc())) {
                coNameJcSet.add(item.getConamejc());
            }
            if (StringUtils.isNotEmpty(item.getCurrencyCode())) {
                currencyCodeSet.add(item.getCurrencyCode());
            }
        });


        Map<String, String> coNameJcMap = ieCmpytinfotService.queryNameByCoNameJc(coNameJcSet);
        Map<String, String> currencyNameMap = iAcctCurrencycodeService.queryNameByCode(currencyCodeSet);

        listre.forEach(item -> {
           if (StringUtils.isNotEmpty(item.getUsageFlag())) {
               item.setUsageFlagName(ObjectUtil.equals("Y", item.getUsageFlag()) ? "使用" : ObjectUtil.equal("N", item.getUsageFlag()) ? "不使用" : "未知");
           }
           if (StringUtils.isNotEmpty(item.getCSflag())) {
               item.setCSflagName(ObjectUtil.equals("Y", item.getCSflag()) ? "授信" : ObjectUtil.equal("N", item.getCSflag()) ? "不授信" : "未知");
           }
           if (ObjectUtil.isNotEmpty(item.getConamejc()) && coNameJcMap.containsKey(item.getConamejc())) {
               item.setConamejcName(coNameJcMap.get(item.getConamejc()));
           }
           if (ObjectUtil.isNotEmpty(item.getCurrencyCode()) && currencyNameMap.containsKey(item.getCurrencyCode())) {
               item.setCurrencyCodeName(currencyNameMap.get(item.getCurrencyCode()));
           }
        });
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<IeNegotbankVo> queryList(IeNegotbankBo bo) {
        LambdaQueryWrapper<IeNegotbank> lqw = buildQueryWrapper(bo);
        List<IeNegotbankVo> list = baseMapper.selectVoList(lqw);
        transition(list);
        return list;
    }

    private LambdaQueryWrapper<IeNegotbank> buildQueryWrapper(IeNegotbankBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeNegotbank> lqw = Wrappers.lambdaQuery();

        if (CollectionUtils.isNotEmpty(bo.getExportIdList())) {
            lqw.in(IeNegotbank::getNegoBankAbb, bo.getExportIdList());
            return lqw;
        }

        lqw.likeRight(StringUtils.isNotEmpty(bo.getAccountNo()), IeNegotbank::getAccountNo, bo.getAccountNo());
        lqw.eq(StringUtils.isNotEmpty(bo.getConamejc()), IeNegotbank::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getNegoBankAbb()), IeNegotbank::getNegoBankAbb, bo.getNegoBankAbb());
        lqw.eq(StringUtils.isNotBlank(bo.getKembm()), IeNegotbank::getKembm, bo.getKembm());
        lqw.likeRight(StringUtils.isNotBlank(bo.getNegoBankNameC()), IeNegotbank::getNegoBankNameC, bo.getNegoBankNameC());
        lqw.eq(ObjectUtil.isNotEmpty(bo.getCurrencyCode()), IeNegotbank::getCurrencyCode, bo.getCurrencyCode());
        lqw.likeRight(StringUtils.isNotBlank(bo.getNegoBankNameE()), IeNegotbank::getNegoBankNameE, bo.getNegoBankNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getUsageFlag()), IeNegotbank::getUsageFlag, bo.getUsageFlag());
        lqw.eq(bo.getCriditSum() != null, IeNegotbank::getCriditSum, bo.getCriditSum());
        lqw.eq(StringUtils.isNotBlank(bo.getCsFlag()), IeNegotbank::getCSflag, bo.getCsFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnbank()), IeNegotbank::getOwnbank, bo.getOwnbank());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public void insertByBo(IeNegotbankBo bo) {
        IeNegotbank add = MapstructUtils.convert(bo, IeNegotbank.class);
        validEntityBeforeSave(add, bo);
        add.setUsageFlag("Y");
        add.setCSflag("N");
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setNegoBankAbb(add.getNegoBankAbb());
        }
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public void updateByBo(IeNegotbankBo bo) {
        IeNegotbank update = MapstructUtils.convert(bo, IeNegotbank.class);
        validEntityBeforeSave(update, bo);
        baseMapper.updateById(update);
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeNegotbank entity, IeNegotbankBo bo){
        //TODO 做一些数据校验,如唯一约束
        entity.setCSflag(bo.getCsFlag());
        entity.setCSDate(bo.getCsDate());
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
