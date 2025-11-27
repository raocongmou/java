package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.AcctExchangerate;
import org.dromara.system.domain.bo.AcctExchangerateBo;
import org.dromara.system.domain.vo.AcctExchangerateVo;
import org.dromara.system.mapper.AcctExchangerateMapper;
import org.dromara.system.service.IAcctExchangerateService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 汇率Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-02
 */
@RequiredArgsConstructor
@Service
@DS("sqlserverdb")
@Transactional(rollbackFor = Exception.class)
public class AcctExchangerateServiceImpl implements IAcctExchangerateService {

    private final AcctExchangerateMapper baseMapper;

    /**
     * 查询汇率
     *
     * @param pkid 主键
     * @return 汇率
     */
    @Override
    public AcctExchangerateVo queryById(Long pkid){
        AcctExchangerateVo acctExchangerateVo = baseMapper.selectVoById(pkid);
        CommTools.clearStrBlankone(acctExchangerateVo);
        return acctExchangerateVo;
    }

    /**
     * 分页查询汇率列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 汇率分页列表
     */
    @Override
    public TableDataInfo<AcctExchangerateVo> queryPageList(AcctExchangerateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AcctExchangerate> lqw = buildQueryWrapper(bo);
        Page<AcctExchangerateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<AcctExchangerateVo> records = result.getRecords();
        CommTools.clearStrBlank(records);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的汇率列表
     *
     * @param bo 查询条件
     * @return 汇率列表
     */
    @Override
    public List<AcctExchangerateVo> queryList(AcctExchangerateBo bo) {
        LambdaQueryWrapper<AcctExchangerate> lqw = buildQueryWrapper(bo);
        List<AcctExchangerateVo> acctExchangerateVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(acctExchangerateVos);
        return acctExchangerateVos;
    }

    private LambdaQueryWrapper<AcctExchangerate> buildQueryWrapper(AcctExchangerateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AcctExchangerate> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), AcctExchangerate::getCurrencycode, bo.getCurrencycode());
        lqw.eq(StringUtils.isNotBlank(bo.getRatedate()), AcctExchangerate::getRatedate, bo.getRatedate());
        lqw.eq(bo.getRateforrmb1() != null, AcctExchangerate::getRateforrmb1, bo.getRateforrmb1());
        lqw.eq(bo.getInputdate() != null, AcctExchangerate::getInputdate, bo.getInputdate());
        lqw.between(params.get("beginInputdate") != null && params.get("endInputdate") != null, AcctExchangerate::getInputdate, params.get("beginInputdate"), params.get("endInputdate"));
        lqw.between(params.get("beginRatedate") != null && params.get("endRatedate") != null, AcctExchangerate::getRatedate, params.get("beginRatedate"), params.get("endRatedate"));
        return lqw;
    }

    /**
     * 新增汇率
     *
     * @param bo 汇率
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AcctExchangerateBo bo) {
        AcctExchangerate add = MapstructUtils.convert(bo, AcctExchangerate.class);
        validEntityBeforeSave(add);
        add.setInputdate(new Date());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCurrencycode(add.getCurrencycode());
        }
        return flag;
    }

    /**
     * 修改汇率
     *
     * @param bo 汇率
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AcctExchangerateBo bo) {
        AcctExchangerate update = MapstructUtils.convert(bo, AcctExchangerate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AcctExchangerate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除汇率信息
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
    @Autowired
    private CommFuncServiceImpl commFuncService;
    @Override
    public HashMap<String, Object> queryBycode(String code) {

        HashMap<String, Object> exchangeRate = commFuncService.getExchangeRate("to", code);
        return exchangeRate;
    }
}
