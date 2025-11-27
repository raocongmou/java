package org.dromara.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.AcctCurrencyDict;
import org.dromara.system.domain.AcctCurrencyDictUserSort;
import org.dromara.system.domain.bo.AcctCurrencyDictBo;
import org.dromara.system.domain.vo.AcctCurrencyDictVo;
import org.dromara.system.mapper.AcctCurrencyDictMapper;
import org.dromara.system.mapper.AcctCurrencyDictUserSortMapper;
import org.dromara.system.service.IAcctCurrencyDictService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 币种字典Service业务层处理
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Slf4j
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class AcctCurrencyDictServiceImpl extends ServiceImpl<AcctCurrencyDictMapper, AcctCurrencyDict> implements IAcctCurrencyDictService {

    private final AcctCurrencyDictMapper baseMapper;
    private final AcctCurrencyDictUserSortMapper acctCurrencyDictUserSortMapper;

    /**
     * 查询币种字典
     *
     * @param currencyCode 主键
     * @return 币种字典
     */
    @Override
    public AcctCurrencyDictVo queryById(String currencyCode) {
        LambdaQueryWrapper<AcctCurrencyDict> lqw = Wrappers.lambdaQuery();
        LambdaQueryWrapper<AcctCurrencyDict> wrapper = lqw.eq(AcctCurrencyDict::getCurrencyCode, currencyCode);

        return baseMapper.selectVoOne(wrapper);
    }

    /**
     * 分页查询币种字典列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 币种字典分页列表
     */
    @Override
    public TableDataInfo<AcctCurrencyDictVo> queryPageList(AcctCurrencyDictBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AcctCurrencyDict> lqw = buildQueryWrapper(bo);
        Page<AcctCurrencyDictVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<AcctCurrencyDictVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的币种字典列表
     *
     * @param bo 查询条件
     * @return 币种字典列表
     */
    @Override
    public List<AcctCurrencyDictVo> queryList(AcctCurrencyDictBo bo) {
        LambdaQueryWrapper<AcctCurrencyDict> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AcctCurrencyDict> buildQueryWrapper(AcctCurrencyDictBo bo) {
        LambdaQueryWrapper<AcctCurrencyDict> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), AcctCurrencyDict::getCurrencyCode, bo.getCurrencyCode());
        lqw.like(StringUtils.isNotBlank(bo.getCurrencyName()), AcctCurrencyDict::getCurrencyName, bo.getCurrencyName());
        lqw.eq(StringUtils.isNotBlank(bo.getCountry()), AcctCurrencyDict::getCountry, bo.getCountry());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencySymbol()), AcctCurrencyDict::getCurrencySymbol, bo.getCurrencySymbol());
        lqw.eq(bo.getUnit() != null, AcctCurrencyDict::getUnit, bo.getUnit());
        lqw.eq(bo.getIsActive() != null, AcctCurrencyDict::getIsActive, bo.getIsActive());
        lqw.like(StringUtils.isNotBlank(bo.getCurrencyEnglishName()), AcctCurrencyDict::getCurrencyEnglishName, bo.getCurrencyEnglishName());
        return lqw;
    }

    /**
     * 新增币种字典
     *
     * @param bo 币种字典
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AcctCurrencyDictBo bo) {
        AcctCurrencyDict add = MapstructUtils.convert(bo, AcctCurrencyDict.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCurrencyCode(add.getCurrencyCode());
        }
        return flag;
    }

    /**
     * 修改币种字典
     *
     * @param bo 币种字典
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AcctCurrencyDictBo bo) {
        AcctCurrencyDict update = MapstructUtils.convert(bo, AcctCurrencyDict.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AcctCurrencyDict entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除币种字典信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        LambdaUpdateWrapper<AcctCurrencyDict> wrapper = new LambdaUpdateWrapper<>();
        return this.update(null, wrapper);
    }

    @Override
    public List<AcctCurrencyDictVo> listDatas(boolean flag) {
        LambdaQueryWrapper<AcctCurrencyDictUserSort> lqw = Wrappers.lambdaQuery();
        if (flag) {
            lqw.eq(AcctCurrencyDictUserSort::getUserId, LoginHelper.getLoginUser().getEmployeeid());
        }
         // 添加user_id条件
        lqw.orderByAsc(AcctCurrencyDictUserSort::getSortOrder); // 添加排序条件
        List<AcctCurrencyDictUserSort> resultList = acctCurrencyDictUserSortMapper.selectList(lqw);
        List<AcctCurrencyDict> acctCurrencyDictList = baseMapper.selectList(null);
        if (CollectionUtils.isNotEmpty(resultList)) {
            Map<String, Long> sortMap = resultList.stream()
                .collect(Collectors.toMap(
                    AcctCurrencyDictUserSort::getCurrencyCode,
                    AcctCurrencyDictUserSort::getSortOrder,
                    (existing, replacement) -> existing // 处理重复键的策略
                ));
            acctCurrencyDictList.sort(Comparator.comparingLong(
                dict -> sortMap.getOrDefault(dict.getCurrencyCode(), Long.MAX_VALUE)
            ));

        } else {
            acctCurrencyDictList.sort(Comparator.comparing(AcctCurrencyDict::getCurrencyCode));
        }

        return acctCurrencyDictList.stream()
            .map(this::convertToVo)
            .collect(Collectors.toList());
    }

    private AcctCurrencyDictVo convertToVo(AcctCurrencyDict acctCurrencyDict) {
        AcctCurrencyDictVo vo = new AcctCurrencyDictVo();
        vo.setCurrencyCode(acctCurrencyDict.getCurrencyCode());
        vo.setCurrencyName(acctCurrencyDict.getCurrencyName());
        vo.setCurrencySymbol(acctCurrencyDict.getCurrencySymbol());
        return vo;
    }
}
