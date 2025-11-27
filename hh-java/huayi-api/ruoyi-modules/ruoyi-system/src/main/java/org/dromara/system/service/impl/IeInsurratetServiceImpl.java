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
import org.dromara.system.domain.IeInsurratet;
import org.dromara.system.domain.bo.IeInsurratetBo;
import org.dromara.system.domain.vo.IeInsurratetVo;
import org.dromara.system.mapper.IeInsurratetMapper;
import org.dromara.system.service.IIeInsurratetService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 保险公司保险费率Service业务层处理
 *
 * @author skype
 * @date 2025-03-10
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeInsurratetServiceImpl extends ServiceImpl<IeInsurratetMapper, IeInsurratet> implements IIeInsurratetService {

    private final IeInsurratetMapper baseMapper;

    /**
     * 查询保险公司保险费率
     *
     * @param InsurRateID 主键
     * @return 保险公司保险费率
     */
    @Override
    public IeInsurratetVo queryById(Long InsurRateID){
        return baseMapper.selectVoById(InsurRateID);
    }

    /**
     * 分页查询保险公司保险费率列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险公司保险费率分页列表
     */
    @Override
    public TableDataInfo<IeInsurratetVo> queryPageList(IeInsurratetBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInsurratet> lqw = buildQueryWrapper(bo);
        Page<IeInsurratetVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInsurratetVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的保险公司保险费率列表
     *
     * @param bo 查询条件
     * @return 保险公司保险费率列表
     */
    @Override
    public List<IeInsurratetVo> queryList(IeInsurratetBo bo) {
        LambdaQueryWrapper<IeInsurratet> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInsurratet> buildQueryWrapper(IeInsurratetBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInsurratet> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getInsurRateID() != null, IeInsurratet::getInsurRateID, bo.getInsurRateID());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurCoNo()), IeInsurratet::getInsurCoNo, bo.getInsurCoNo());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurType()), IeInsurratet::getInsurType, bo.getInsurType());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurRegion()), IeInsurratet::getInsurRegion, bo.getInsurRegion());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurGoods()), IeInsurratet::getInsurGoods, bo.getInsurGoods());
        lqw.eq(bo.getInsurRate() != null, IeInsurratet::getInsurRate, bo.getInsurRate());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurTerm()), IeInsurratet::getInsurTerm, bo.getInsurTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeInsurratet::getRemark, bo.getRemark());
        return lqw;
    }

    /**
     * 新增保险公司保险费率
     *
     * @param bo 保险公司保险费率
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInsurratetBo bo) {
        IeInsurratet add = MapstructUtils.convert(bo, IeInsurratet.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInsurRateID(add.getInsurRateID());
        }
        return flag;
    }

    /**
     * 修改保险公司保险费率
     *
     * @param bo 保险公司保险费率
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInsurratetBo bo) {
        IeInsurratet update = MapstructUtils.convert(bo, IeInsurratet.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInsurratet entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除保险公司保险费率信息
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
     * @param IeInsurratetBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeInsurratetBo> IeInsurratetBos) {
        List<IeInsurratet> IeInsurratets = BeanUtil.copyToList(IeInsurratetBos, IeInsurratet.class);
        return baseMapper.saveBatchCom(IeInsurratets);
    }

    @Override
    public boolean updateBatch(List<IeInsurratetBo> updateRateList) {
        List<IeInsurratet> IeInsurratets = BeanUtil.copyToList(updateRateList, IeInsurratet.class);
        return baseMapper.updateBatchById(IeInsurratets);
    }
}
