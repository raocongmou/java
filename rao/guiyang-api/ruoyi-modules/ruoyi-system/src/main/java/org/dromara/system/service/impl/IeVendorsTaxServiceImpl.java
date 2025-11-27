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
import org.dromara.system.domain.bo.IeVendorsTaxBo;
import org.dromara.system.domain.vo.IeVendorsTaxVo;
import org.dromara.system.domain.IeVendorsTax;
import org.dromara.system.mapper.IeVendorsTaxMapper;
import org.dromara.system.service.IIeVendorsTaxService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 启信宝税务信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-04
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsTaxServiceImpl extends ServiceImpl<IeVendorsTaxMapper, IeVendorsTax> implements IIeVendorsTaxService {

    private final IeVendorsTaxMapper baseMapper;

    /**
     * 查询启信宝税务信息
     *
     * @param infoid 主键
     * @return 启信宝税务信息
     */
    @Override
    public IeVendorsTaxVo queryById(Long infoid){
        return baseMapper.selectVoById(infoid);
    }

    /**
     * 分页查询启信宝税务信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝税务信息分页列表
     */
    @Override
    public TableDataInfo<IeVendorsTaxVo> queryPageList(IeVendorsTaxBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsTax> lqw = buildQueryWrapper(bo);
        Page<IeVendorsTaxVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsTaxVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的启信宝税务信息列表
     *
     * @param bo 查询条件
     * @return 启信宝税务信息列表
     */
    @Override
    public List<IeVendorsTaxVo> queryList(IeVendorsTaxBo bo) {
        LambdaQueryWrapper<IeVendorsTax> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsTax> buildQueryWrapper(IeVendorsTaxBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsTax> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getInfoid() != null, IeVendorsTax::getInfoid, bo.getInfoid());
        lqw.eq(StringUtils.isNotBlank(bo.getEid()), IeVendorsTax::getEid, bo.getEid());
        lqw.eq(StringUtils.isNotBlank(bo.getHasQualific()), IeVendorsTax::getHasQualific, bo.getHasQualific());
        lqw.eq(bo.getJudgeDate() != null, IeVendorsTax::getJudgeDate, bo.getJudgeDate());
        lqw.eq(StringUtils.isNotBlank(bo.getManageOrgan()), IeVendorsTax::getManageOrgan, bo.getManageOrgan());
        lqw.eq(StringUtils.isNotBlank(bo.getQualification()), IeVendorsTax::getQualification, bo.getQualification());
        lqw.eq(StringUtils.isNotBlank(bo.getYear1()), IeVendorsTax::getYear1, bo.getYear1());
        lqw.like(StringUtils.isNotBlank(bo.getChangeTablename()), IeVendorsTax::getChangeTablename, bo.getChangeTablename());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), IeVendorsTax::getChangeType, bo.getChangeType());
        return lqw;
    }

    /**
     * 新增启信宝税务信息
     *
     * @param bo 启信宝税务信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsTaxBo bo) {
        IeVendorsTax add = MapstructUtils.convert(bo, IeVendorsTax.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInfoid(add.getInfoid());
        }
        return flag;
    }

    /**
     * 修改启信宝税务信息
     *
     * @param bo 启信宝税务信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsTaxBo bo) {
        IeVendorsTax update = MapstructUtils.convert(bo, IeVendorsTax.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsTax entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除启信宝税务信息信息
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
     * @param IeVendorsTaxBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsTaxBo> IeVendorsTaxBos) {
        List<IeVendorsTax> IeVendorsTaxs = MapstructUtils.convert(IeVendorsTaxBos, IeVendorsTax.class);
        return baseMapper.saveBatchCom(IeVendorsTaxs);
    }
}
