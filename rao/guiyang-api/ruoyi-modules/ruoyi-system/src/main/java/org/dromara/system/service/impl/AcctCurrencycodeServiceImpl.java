package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.AcctCurrencycode;
import org.dromara.system.domain.bo.AcctCurrencycodeBo;
import org.dromara.system.domain.vo.AcctCurrencycodeVo;
import org.dromara.system.mapper.AcctCurrencycodeMapper;
import org.dromara.system.service.IAcctCurrencyDictService;
import org.dromara.system.service.IAcctCurrencycodeService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 币种Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Slf4j
@RequiredArgsConstructor
@Service
@DS("kingbase")
@Transactional(rollbackFor = Exception.class)
public class AcctCurrencycodeServiceImpl extends ServiceImpl<AcctCurrencycodeMapper, AcctCurrencycode> implements IAcctCurrencycodeService {

    private final AcctCurrencycodeMapper baseMapper;
    private final IAcctCurrencyDictService currencyDictService;

    /**
     * 查询币种
     *
     * @param currencycode 主键
     * @return 币种
     */
    @Override
    public AcctCurrencycodeVo queryById(String currencycode){
        LambdaQueryWrapper<AcctCurrencycode> lqw = Wrappers.lambdaQuery();
        lqw.eq(AcctCurrencycode::getCurrencycode, currencycode);
        AcctCurrencycodeVo acctCurrencycodeVo = baseMapper.selectVoOne(lqw);
        CommTools.clearStrBlankone(acctCurrencycodeVo);
        return acctCurrencycodeVo;
    }

    /**
     * 分页查询币种列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 币种分页列表
     */
    @Override
    public TableDataInfo<AcctCurrencycodeVo> queryPageList(AcctCurrencycodeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AcctCurrencycode> lqw = buildQueryWrapper(bo);
        Page<AcctCurrencycodeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<AcctCurrencycodeVo> records = result.getRecords();
        CommTools.clearStrBlank(records);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的币种列表
     *
     * @param bo 查询条件
     * @return 币种列表
     */
    @Override
    public List<AcctCurrencycodeVo> queryList(AcctCurrencycodeBo bo) {
        LambdaQueryWrapper<AcctCurrencycode> lqw = buildQueryWrapper(bo);
        List<AcctCurrencycodeVo> acctCurrencycodeVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(acctCurrencycodeVos);
        return acctCurrencycodeVos;
    }

    private LambdaQueryWrapper<AcctCurrencycode> buildQueryWrapper(AcctCurrencycodeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AcctCurrencycode> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), AcctCurrencycode::getCurrencycode, bo.getCurrencycode());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencysym()), AcctCurrencycode::getCurrencysym, bo.getCurrencysym());
        lqw.like(StringUtils.isNotBlank(bo.getCurrencyname()), AcctCurrencycode::getCurrencyname, bo.getCurrencyname());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencynameE()), AcctCurrencycode::getCurrencynameE, bo.getCurrencynameE());
        lqw.eq(StringUtils.isNotBlank(bo.getJiz()), AcctCurrencycode::getJiz, bo.getJiz());
        lqw.eq(bo.getCurrencyunit() != null, AcctCurrencycode::getCurrencyunit, bo.getCurrencyunit());
        lqw.eq(bo.getIntsid() != null, AcctCurrencycode::getIntsid, bo.getIntsid());
        lqw.eq(StringUtils.isNotBlank(bo.getEcomcode()), AcctCurrencycode::getEcomcode, bo.getEcomcode());
        return lqw;
    }

    /**
     * 新增币种
     *
     * @param bo 币种
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AcctCurrencycodeBo bo) {
        AcctCurrencycode add = MapstructUtils.convert(bo, AcctCurrencycode.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCurrencycode(add.getCurrencycode());
        }
        return flag;
    }

    /**
     * 修改币种
     *
     * @param bo 币种
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AcctCurrencycodeBo bo) {
        AcctCurrencycode update = MapstructUtils.convert(bo, AcctCurrencycode.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AcctCurrencycode entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除币种信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Map<String, String> queryNameByCode(Collection<String> codeList) {
        if (CollectionUtils.isEmpty(codeList)) {
            return Map.of();
        }

        LambdaQueryWrapper<AcctCurrencycode> wrapper = Wrappers.lambdaQuery();
        wrapper.in(AcctCurrencycode::getCurrencycode, codeList);
        wrapper.select(AcctCurrencycode::getCurrencycode, AcctCurrencycode::getCurrencyname);

        return baseMapper.selectVoList(wrapper).stream().collect(Collectors.toMap(AcctCurrencycodeVo::getCurrencycode, AcctCurrencycodeVo::getCurrencyname,
            (existing, replacement) -> existing));
    }
}
