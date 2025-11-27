package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IePurchaseSet;
import org.dromara.system.domain.bo.IePurchaseSetBo;
import org.dromara.system.domain.vo.IePurchaseSetVo;
import org.dromara.system.mapper.IePurchaseSetMapper;
import org.dromara.system.service.IIePurchaseSetService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内采购合同-预计收汇Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IePurchaseSetServiceImpl extends ServiceImpl<IePurchaseSetMapper, IePurchaseSet> implements IIePurchaseSetService {

    private final IePurchaseSetMapper baseMapper;

    /**
     * 查询国内采购合同-预计收汇
     *
     * @param MID 主键
     * @return 国内采购合同-预计收汇
     */
    @Override
    public IePurchaseSetVo queryById(Long MID){
        return baseMapper.selectVoById(MID);
    }

    /**
     * 分页查询国内采购合同-预计收汇列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同-预计收汇分页列表
     */
    @Override
    public TableDataInfo<IePurchaseSetVo> queryPageList(IePurchaseSetBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePurchaseSet> lqw = buildQueryWrapper(bo);
        Page<IePurchaseSetVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IePurchaseSetVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内采购合同-预计收汇列表
     *
     * @param bo 查询条件
     * @return 国内采购合同-预计收汇列表
     */
    @Override
    public List<IePurchaseSetVo> queryList(IePurchaseSetBo bo) {
        LambdaQueryWrapper<IePurchaseSet> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IePurchaseSet> buildQueryWrapper(IePurchaseSetBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePurchaseSet> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getSettlementdate() != null, IePurchaseSet::getSettlementdate, bo.getSettlementdate());
        lqw.eq(bo.getExchangerate() != null, IePurchaseSet::getExchangerate, bo.getExchangerate());
        lqw.eq(bo.getSetusdamount() != null, IePurchaseSet::getSetusdamount, bo.getSetusdamount());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), IePurchaseSet::getNote, bo.getNote());
        lqw.eq(StringUtils.isNotBlank(bo.getPono()), IePurchaseSet::getPono, bo.getPono());
        return lqw;
    }

    /**
     * 新增国内采购合同-预计收汇
     *
     * @param bo 国内采购合同-预计收汇
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePurchaseSetBo bo) {
        IePurchaseSet add = MapstructUtils.convert(bo, IePurchaseSet.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMID(add.getMID());
        }
        return flag;
    }

    /**
     * 修改国内采购合同-预计收汇
     *
     * @param bo 国内采购合同-预计收汇
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePurchaseSetBo bo) {
        IePurchaseSet update = MapstructUtils.convert(bo, IePurchaseSet.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePurchaseSet entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内采购合同-预计收汇信息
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

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IePurchaseSetBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IePurchaseSetBo> IePurchaseSetBos) {
        List<IePurchaseSet> IePurchaseSets = BeanUtil.copyToList(IePurchaseSetBos, IePurchaseSet.class);
        return baseMapper.saveBatchCom(IePurchaseSets);
    }
}
