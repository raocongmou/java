package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.alibaba.nacos.shaded.com.google.common.base.Preconditions;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.bo.IePaymentsBo;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.mapper.IeVendorsMapper;
import org.dromara.system.service.IIePaymentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeVendorsChangeBo;
import org.dromara.system.domain.vo.IeVendorsChangeVo;
import org.dromara.system.domain.IeVendorsChange;
import org.dromara.system.mapper.IeVendorsChangeMapper;
import org.dromara.system.service.IIeVendorsChangeService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 更名信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-07
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsChangeServiceImpl extends ServiceImpl<IeVendorsChangeMapper, IeVendorsChange> implements IIeVendorsChangeService {

    private final IeVendorsChangeMapper baseMapper;

    private final IeVendorsMapper ieVendorsMapper;


    @Autowired
    private IIePaymentsService iePaymentsService;


    /**
     * 查询更名信息
     *
     * @param pkid 主键
     * @return 更名信息
     */
    @Override
    public IeVendorsChangeVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询更名信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 更名信息分页列表
     */
    @Override
    public TableDataInfo<IeVendorsChangeVo> queryPageList(IeVendorsChangeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsChange> lqw = buildQueryWrapper(bo);
        Page<IeVendorsChangeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsChangeVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的更名信息列表
     *
     * @param bo 查询条件
     * @return 更名信息列表
     */
    @Override
    public List<IeVendorsChangeVo> queryList(IeVendorsChangeBo bo) {
        LambdaQueryWrapper<IeVendorsChange> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsChange> buildQueryWrapper(IeVendorsChangeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsChange> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeVendorsChange::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorno()), IeVendorsChange::getVendorno, bo.getVendorno());
        lqw.eq(StringUtils.isNotBlank(bo.getConamec()), IeVendorsChange::getConamec, bo.getConamec());
        lqw.like(StringUtils.isNotBlank(bo.getNewname()), IeVendorsChange::getNewname, bo.getNewname());
        lqw.eq(StringUtils.isNotBlank(bo.getNewabb()), IeVendorsChange::getNewabb, bo.getNewabb());
        lqw.eq(bo.getEmpid() != null, IeVendorsChange::getEmpid, bo.getEmpid());
        lqw.eq(bo.getSysdate() != null, IeVendorsChange::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增更名信息
     *
     * @param bo 更名信息
     * @return 是否新增成功
     */
    @Override
    public String  insertByBo(IeVendorsChangeBo bo) {
        IeVendorsChange add = MapstructUtils.convert(bo, IeVendorsChange.class);
        int i = ieVendorsMapper.selectCountByPurchaseOrder(add.getVendorno());
        Preconditions.checkArgument(!(i >= 1), "已被采购单关联，不能被修改");
        int i1 = ieVendorsMapper.selectCountByPoinvoiceS(add.getVendorno());
        Preconditions.checkArgument(!(i1 >= 1), "已被采购发票关联，不能被修改");
        IePaymentsBo iePaymentsBo = new IePaymentsBo();
        iePaymentsBo.setCompanyNo(add.getVendorno());
        iePaymentsBo.setCotype("T");
        List<IePaymentsVo> iePaymentsVos = iePaymentsService.queryList(iePaymentsBo);
        Preconditions.checkArgument(!(CollectionUtils.isNotEmpty(iePaymentsVos)),"该记录被使用，不能删除");
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return bo.getVendorno() ;
    }

    /**
     * 修改更名信息
     *
     * @param bo 更名信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsChangeBo bo) {
        IeVendorsChange update = MapstructUtils.convert(bo, IeVendorsChange.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsChange entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除更名信息信息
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
     * @param IeVendorsChangeBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsChangeBo> IeVendorsChangeBos) {
        List<IeVendorsChange> IeVendorsChanges = MapstructUtils.convert(IeVendorsChangeBos, IeVendorsChange.class);
        return baseMapper.saveBatchCom(IeVendorsChanges);
    }
}
