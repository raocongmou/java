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
import org.dromara.system.domain.bo.IeVendorsGszmBo;
import org.dromara.system.domain.vo.IeVendorsGszmVo;
import org.dromara.system.domain.IeVendorsGszm;
import org.dromara.system.mapper.IeVendorsGszmMapper;
import org.dromara.system.service.IIeVendorsGszmService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 启信宝主Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-03
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsGszmServiceImpl extends ServiceImpl<IeVendorsGszmMapper, IeVendorsGszm> implements IIeVendorsGszmService {

    private final IeVendorsGszmMapper baseMapper;

    /**
     * 查询启信宝主
     *
     * @param eid 主键
     * @return 启信宝主
     */
    @Override
    public IeVendorsGszmVo queryById(String eid){
        return baseMapper.selectVoById(eid);
    }

    /**
     * 分页查询启信宝主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝主分页列表
     */
    @Override
    public TableDataInfo<IeVendorsGszmVo> queryPageList(IeVendorsGszmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsGszm> lqw = buildQueryWrapper(bo);
        Page<IeVendorsGszmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsGszmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的启信宝主列表
     *
     * @param bo 查询条件
     * @return 启信宝主列表
     */
    @Override
    public List<IeVendorsGszmVo> queryList(IeVendorsGszmBo bo) {
        LambdaQueryWrapper<IeVendorsGszm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsGszm> buildQueryWrapper(IeVendorsGszmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsGszm> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getEid()), IeVendorsGszm::getEid, bo.getEid());
        lqw.eq(StringUtils.isNotBlank(bo.getRegNo()), IeVendorsGszm::getRegNo, bo.getRegNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCreditNo()), IeVendorsGszm::getCreditNo, bo.getCreditNo());
        lqw.like(StringUtils.isNotBlank(bo.getName()), IeVendorsGszm::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getEconKind()), IeVendorsGszm::getEconKind, bo.getEconKind());
        lqw.eq(StringUtils.isNotBlank(bo.getScope()), IeVendorsGszm::getScope, bo.getScope());
        lqw.eq(bo.getTermStart() != null, IeVendorsGszm::getTermStart, bo.getTermStart());
        lqw.eq(bo.getTermEnd() != null, IeVendorsGszm::getTermEnd, bo.getTermEnd());
        lqw.like(StringUtils.isNotBlank(bo.getOperName()), IeVendorsGszm::getOperName, bo.getOperName());
        lqw.eq(bo.getStartDate() != null, IeVendorsGszm::getStartDate, bo.getStartDate());
        lqw.eq(StringUtils.isNotBlank(bo.getRegistCapiNew()), IeVendorsGszm::getRegistCapiNew, bo.getRegistCapiNew());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyUnit()), IeVendorsGszm::getCurrencyUnit, bo.getCurrencyUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getNewStatusCode()), IeVendorsGszm::getNewStatusCode, bo.getNewStatusCode());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), IeVendorsGszm::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IeVendorsGszm::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), IeVendorsGszm::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getWebUrl()), IeVendorsGszm::getWebUrl, bo.getWebUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getDomain()), IeVendorsGszm::getDomain, bo.getDomain());
        lqw.like(StringUtils.isNotBlank(bo.getSubsidiaryName()), IeVendorsGszm::getSubsidiaryName, bo.getSubsidiaryName());
        return lqw;
    }

    /**
     * 新增启信宝主
     *
     * @param bo 启信宝主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsGszmBo bo) {
        IeVendorsGszm add = MapstructUtils.convert(bo, IeVendorsGszm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEid(add.getEid());
        }
        return flag;
    }

    /**
     * 修改启信宝主
     *
     * @param bo 启信宝主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsGszmBo bo) {
        IeVendorsGszm update = MapstructUtils.convert(bo, IeVendorsGszm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsGszm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除启信宝主信息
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

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeVendorsGszmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsGszmBo> IeVendorsGszmBos) {
        List<IeVendorsGszm> IeVendorsGszms = MapstructUtils.convert(IeVendorsGszmBos, IeVendorsGszm.class);
        return baseMapper.saveBatchCom(IeVendorsGszms);
    }
}
