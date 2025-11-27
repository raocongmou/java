package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeVendorsManagerBo;
import org.dromara.system.domain.vo.IeVendorsManagerVo;
import org.dromara.system.domain.IeVendorsManager;
import org.dromara.system.mapper.IeVendorsManagerMapper;
import org.dromara.system.service.IIeVendorsManagerService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 启信宝主要人员Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-04
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsManagerServiceImpl extends ServiceImpl<IeVendorsManagerMapper, IeVendorsManager> implements IIeVendorsManagerService {

    private final IeVendorsManagerMapper baseMapper;

    /**
     * 查询启信宝主要人员
     *
     * @param infoid 主键
     * @return 启信宝主要人员
     */
    @Override
    public IeVendorsManagerVo queryById(Long infoid){
        return baseMapper.selectVoById(infoid);
    }

    /**
     * 分页查询启信宝主要人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝主要人员分页列表
     */
    @Override
    public TableDataInfo<IeVendorsManagerVo> queryPageList(IeVendorsManagerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsManager> lqw = buildQueryWrapper(bo);
        Page<IeVendorsManagerVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsManagerVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的启信宝主要人员列表
     *
     * @param bo 查询条件
     * @return 启信宝主要人员列表
     */
    @Override
    public List<IeVendorsManagerVo> queryList(IeVendorsManagerBo bo) {
        LambdaQueryWrapper<IeVendorsManager> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsManager> buildQueryWrapper(IeVendorsManagerBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsManager> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getInfoid() != null, IeVendorsManager::getInfoid, bo.getInfoid());
        lqw.eq(StringUtils.isNotBlank(bo.getEid()), IeVendorsManager::getEid, bo.getEid());
        lqw.like(StringUtils.isNotBlank(bo.getChangeTablename()), IeVendorsManager::getChangeTablename, bo.getChangeTablename());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), IeVendorsManager::getChangeType, bo.getChangeType());
        lqw.eq(StringUtils.isNotBlank(bo.getIsHistory()), IeVendorsManager::getIsHistory, bo.getIsHistory());
        lqw.eq(StringUtils.isNotBlank(bo.getJobTitle()), IeVendorsManager::getJobTitle, bo.getJobTitle());
        lqw.like(StringUtils.isNotBlank(bo.getName()), IeVendorsManager::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getPercent1()), IeVendorsManager::getPercent1, bo.getPercent1());
        lqw.eq(StringUtils.isNotBlank(bo.getStockType()), IeVendorsManager::getStockType, bo.getStockType());
        lqw.eq(StringUtils.isNotBlank(bo.getTotalShouldCapiNew()), IeVendorsManager::getTotalShouldCapiNew, bo.getTotalShouldCapiNew());
        lqw.eq(StringUtils.isNotBlank(bo.getShouldCurrencyUnit()), IeVendorsManager::getShouldCurrencyUnit, bo.getShouldCurrencyUnit());
        return lqw;
    }

    /**
     * 新增启信宝主要人员
     *
     * @param bo 启信宝主要人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsManagerBo bo) {
        IeVendorsManager add = MapstructUtils.convert(bo, IeVendorsManager.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInfoid(add.getInfoid());
        }
        return flag;
    }

    /**
     * 修改启信宝主要人员
     *
     * @param bo 启信宝主要人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsManagerBo bo) {
        IeVendorsManager update = MapstructUtils.convert(bo, IeVendorsManager.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsManager entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除启信宝主要人员信息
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
     * @param IeVendorsManagerBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsManagerBo> IeVendorsManagerBos) {
        List<IeVendorsManager> IeVendorsManagers = MapstructUtils.convert(IeVendorsManagerBos, IeVendorsManager.class);
        return baseMapper.saveBatchCom(IeVendorsManagers);
    }
}
