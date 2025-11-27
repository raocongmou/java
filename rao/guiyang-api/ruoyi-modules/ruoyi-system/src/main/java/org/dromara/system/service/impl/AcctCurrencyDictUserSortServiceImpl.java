package org.dromara.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.AcctCurrencyDictUserSort;
import org.dromara.system.domain.bo.AcctCurrencyDictUserSortBatchBo;
import org.dromara.system.domain.bo.AcctCurrencyDictUserSortBo;
import org.dromara.system.domain.vo.AcctCurrencyDictUserSortVo;
import org.dromara.system.mapper.AcctCurrencyDictUserSortMapper;
import org.dromara.system.service.IAcctCurrencyDictUserSortService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 用户货币字典设置Service业务层处理
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class AcctCurrencyDictUserSortServiceImpl extends ServiceImpl<AcctCurrencyDictUserSortMapper, AcctCurrencyDictUserSort> implements IAcctCurrencyDictUserSortService {

    private final AcctCurrencyDictUserSortMapper baseMapper;

    /**
     * 查询用户货币字典设置
     *
     * @param id 主键
     * @return 用户货币字典设置
     */
    @Override
    public AcctCurrencyDictUserSortVo queryById(Long id){
        LambdaQueryWrapper<AcctCurrencyDictUserSort> lqw = Wrappers.lambdaQuery();
        LambdaQueryWrapper<AcctCurrencyDictUserSort> wrapper = lqw.eq(AcctCurrencyDictUserSort::getId, id);

        return baseMapper.selectVoOne(wrapper);
    }

    /**
     * 分页查询用户货币字典设置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户货币字典设置分页列表
     */
    @Override
    public TableDataInfo<AcctCurrencyDictUserSortVo> queryPageList(AcctCurrencyDictUserSortBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AcctCurrencyDictUserSort> lqw = buildQueryWrapper(bo);
        Page<AcctCurrencyDictUserSortVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户货币字典设置列表
     *
     * @param bo 查询条件
     * @return 用户货币字典设置列表
     */
    @Override
    public List<AcctCurrencyDictUserSortVo> queryList(AcctCurrencyDictUserSortBo bo) {
        LambdaQueryWrapper<AcctCurrencyDictUserSort> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AcctCurrencyDictUserSort> buildQueryWrapper(AcctCurrencyDictUserSortBo bo) {
        LambdaQueryWrapper<AcctCurrencyDictUserSort> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, AcctCurrencyDictUserSort::getId, bo.getId());
        lqw.eq(bo.getUserId() != null, AcctCurrencyDictUserSort::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), AcctCurrencyDictUserSort::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getSortOrder() != null, AcctCurrencyDictUserSort::getSortOrder, bo.getSortOrder());
        lqw.eq(AcctCurrencyDictUserSort::getUserId, LoginHelper.getLoginUser().getEmployeeid());
        return lqw;
    }

    /**
     * 新增用户货币字典设置
     *
     * @param bo 用户货币字典设置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AcctCurrencyDictUserSortBo bo) {
        AcctCurrencyDictUserSort add = MapstructUtils.convert(bo, AcctCurrencyDictUserSort.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改用户货币字典设置
     *
     * @param bo 用户货币字典设置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AcctCurrencyDictUserSortBo bo) {
        AcctCurrencyDictUserSort update = MapstructUtils.convert(bo, AcctCurrencyDictUserSort.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AcctCurrencyDictUserSort entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户货币字典设置信息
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
        LambdaUpdateWrapper<AcctCurrencyDictUserSort> wrapper = new LambdaUpdateWrapper<>();
        return this.update(null, wrapper);
    }

    @Override
    public boolean batchInsertByBos(AcctCurrencyDictUserSortBatchBo bos) {
        if (bos == null || bos.getUserId() == null || CollectionUtils.isEmpty(bos.getCurrencySortList())) {
            return false;
        }

        // 1. 删除当前用户的所有设置数据
        LambdaQueryWrapper<AcctCurrencyDictUserSort> deleteWrapper = Wrappers.lambdaQuery();
        deleteWrapper.eq(AcctCurrencyDictUserSort::getUserId, bos.getUserId());
        baseMapper.delete(deleteWrapper);

        List<AcctCurrencyDictUserSortBo> currencySortList = bos.getCurrencySortList();
        currencySortList.stream().forEach(bo -> {bo.setUserId(bos.getUserId());});

        // 将业务对象转换为实体对象
        List<AcctCurrencyDictUserSort> entities = MapstructUtils.convert(currencySortList,AcctCurrencyDictUserSort.class);

        // 调用Mapper批量插入方法
        return baseMapper.insertBatch(entities);
    }

    @Override
    public Map<String, Long> querySortByUserId() {
        LambdaQueryWrapper<AcctCurrencyDictUserSort> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(AcctCurrencyDictUserSort::getUserId, LoginHelper.getLoginUser().getEmployeeid());
        return baseMapper.selectList(wrapper).stream()
            .collect(Collectors.toMap(
                AcctCurrencyDictUserSort::getCurrencyCode,
                AcctCurrencyDictUserSort::getSortOrder,
                (existing, replacement) -> existing)
            );
    }
}
