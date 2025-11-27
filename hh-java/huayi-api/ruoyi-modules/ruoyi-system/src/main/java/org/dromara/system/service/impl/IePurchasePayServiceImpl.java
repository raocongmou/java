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
import org.dromara.system.domain.IePurchasePay;
import org.dromara.system.domain.bo.IePurchasePayBo;
import org.dromara.system.domain.vo.IePurchasePayVo;
import org.dromara.system.mapper.IePurchasePayMapper;
import org.dromara.system.service.IIePurchasePayService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内采购合同-预计付款Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IePurchasePayServiceImpl extends ServiceImpl<IePurchasePayMapper, IePurchasePay> implements IIePurchasePayService {

    private final IePurchasePayMapper baseMapper;

    /**
     * 查询国内采购合同-预计付款
     *
     * @param MID 主键
     * @return 国内采购合同-预计付款
     */
    @Override
    public IePurchasePayVo queryById(Long MID){
        return baseMapper.selectVoById(MID);
    }

    /**
     * 分页查询国内采购合同-预计付款列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同-预计付款分页列表
     */
    @Override
    public TableDataInfo<IePurchasePayVo> queryPageList(IePurchasePayBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePurchasePay> lqw = buildQueryWrapper(bo);
        Page<IePurchasePayVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IePurchasePayVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内采购合同-预计付款列表
     *
     * @param bo 查询条件
     * @return 国内采购合同-预计付款列表
     */
    @Override
    public List<IePurchasePayVo> queryList(IePurchasePayBo bo) {
        LambdaQueryWrapper<IePurchasePay> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IePurchasePay> buildQueryWrapper(IePurchasePayBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePurchasePay> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPono()), IePurchasePay::getPono, bo.getPono());
        lqw.like(StringUtils.isNotBlank(bo.getRcvconame()), IePurchasePay::getRcvconame, bo.getRcvconame());
        lqw.eq(bo.getPayusdamount() != null, IePurchasePay::getPayusdamount, bo.getPayusdamount());
        lqw.eq(bo.getPayrmbamount() != null, IePurchasePay::getPayrmbamount, bo.getPayrmbamount());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), IePurchasePay::getNote, bo.getNote());
        return lqw;
    }

    /**
     * 新增国内采购合同-预计付款
     *
     * @param bo 国内采购合同-预计付款
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePurchasePayBo bo) {
        IePurchasePay add = MapstructUtils.convert(bo, IePurchasePay.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMID(add.getMID());
        }
        return flag;
    }

    /**
     * 修改国内采购合同-预计付款
     *
     * @param bo 国内采购合同-预计付款
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePurchasePayBo bo) {
        IePurchasePay update = MapstructUtils.convert(bo, IePurchasePay.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePurchasePay entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内采购合同-预计付款信息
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
     * @param IePurchasePayBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IePurchasePayBo> IePurchasePayBos) {
        List<IePurchasePay> IePurchasePays = BeanUtil.copyToList(IePurchasePayBos, IePurchasePay.class);
        return baseMapper.saveBatchCom(IePurchasePays);
    }
}
