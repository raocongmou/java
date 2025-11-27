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
import org.dromara.system.domain.bo.IeVendorsBaseBo;
import org.dromara.system.domain.vo.IeVendorsBaseVo;
import org.dromara.system.domain.IeVendorsBase;
import org.dromara.system.mapper.IeVendorsBaseMapper;
import org.dromara.system.service.IIeVendorsBaseService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 启信宝经营信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-05
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsBaseServiceImpl extends ServiceImpl<IeVendorsBaseMapper, IeVendorsBase> implements IIeVendorsBaseService {

    private final IeVendorsBaseMapper baseMapper;

    /**
     * 查询启信宝经营信息
     *
     * @param infoid 主键
     * @return 启信宝经营信息
     */
    @Override
    public IeVendorsBaseVo queryById(Long infoid){
        return baseMapper.selectVoById(infoid);
    }

    /**
     * 分页查询启信宝经营信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝经营信息分页列表
     */
    @Override
    public TableDataInfo<IeVendorsBaseVo> queryPageList(IeVendorsBaseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsBase> lqw = buildQueryWrapper(bo);
        Page<IeVendorsBaseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsBaseVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的启信宝经营信息列表
     *
     * @param bo 查询条件
     * @return 启信宝经营信息列表
     */
    @Override
    public List<IeVendorsBaseVo> queryList(IeVendorsBaseBo bo) {
        LambdaQueryWrapper<IeVendorsBase> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsBase> buildQueryWrapper(IeVendorsBaseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsBase> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getInfoid() != null, IeVendorsBase::getInfoid, bo.getInfoid());
        lqw.like(StringUtils.isNotBlank(bo.getChangeTablename()), IeVendorsBase::getChangeTablename, bo.getChangeTablename());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), IeVendorsBase::getChangeType, bo.getChangeType());
        lqw.eq(StringUtils.isNotBlank(bo.getEid()), IeVendorsBase::getEid, bo.getEid());
        lqw.eq(StringUtils.isNotBlank(bo.getNumber()), IeVendorsBase::getNumber, bo.getNumber());
        lqw.like(StringUtils.isNotBlank(bo.getName()), IeVendorsBase::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getBrief()), IeVendorsBase::getBrief, bo.getBrief());
        lqw.eq(bo.getDate1() != null, IeVendorsBase::getDate1, bo.getDate1());
        lqw.eq(StringUtils.isNotBlank(bo.getTypeName1()), IeVendorsBase::getTypeName1, bo.getTypeName1());
        return lqw;
    }

    /**
     * 新增启信宝经营信息
     *
     * @param bo 启信宝经营信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsBaseBo bo) {
        IeVendorsBase add = MapstructUtils.convert(bo, IeVendorsBase.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInfoid(add.getInfoid());
        }
        return flag;
    }

    /**
     * 修改启信宝经营信息
     *
     * @param bo 启信宝经营信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsBaseBo bo) {
        IeVendorsBase update = MapstructUtils.convert(bo, IeVendorsBase.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsBase entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除启信宝经营信息信息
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
     * @param IeVendorsBaseBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsBaseBo> IeVendorsBaseBos) {
        List<IeVendorsBase> IeVendorsBases = MapstructUtils.convert(IeVendorsBaseBos, IeVendorsBase.class);
        return baseMapper.saveBatchCom(IeVendorsBases);
    }
}
