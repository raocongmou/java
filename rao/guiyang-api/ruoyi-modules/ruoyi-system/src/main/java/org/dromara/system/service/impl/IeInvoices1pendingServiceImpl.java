package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeInvoices1pendingBo;
import org.dromara.system.domain.vo.IeInvoices1pendingVo;
import org.dromara.system.domain.IeInvoices1pending;
import org.dromara.system.mapper.IeInvoices1pendingMapper;
import org.dromara.system.service.IIeInvoices1pendingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 单证受理额外信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-01
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvoices1pendingServiceImpl extends ServiceImpl<IeInvoices1pendingMapper, IeInvoices1pending> implements IIeInvoices1pendingService {

    private final IeInvoices1pendingMapper baseMapper;

    /**
     * 查询单证受理额外信息
     *
     * @param InvoiceNo 主键
     * @return 单证受理额外信息
     */
    @Override
    public IeInvoices1pendingVo queryById(String InvoiceNo){
        return baseMapper.selectVoById(InvoiceNo);
    }

    /**
     * 分页查询单证受理额外信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理额外信息分页列表
     */
    @Override
    public TableDataInfo<IeInvoices1pendingVo> queryPageList(IeInvoices1pendingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoices1pending> lqw = buildQueryWrapper(bo);
        Page<IeInvoices1pendingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInvoices1pendingVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的单证受理额外信息列表
     *
     * @param bo 查询条件
     * @return 单证受理额外信息列表
     */
    @Override
    public List<IeInvoices1pendingVo> queryList(IeInvoices1pendingBo bo) {
        LambdaQueryWrapper<IeInvoices1pending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvoices1pending> buildQueryWrapper(IeInvoices1pendingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvoices1pending> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增单证受理额外信息
     *
     * @param bo 单证受理额外信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoices1pendingBo bo) {
        IeInvoices1pending add = MapstructUtils.convert(bo, IeInvoices1pending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInvoiceNo(add.getInvoiceNo());
        }
        return flag;
    }

    /**
     * 修改单证受理额外信息
     *
     * @param bo 单证受理额外信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoices1pendingBo bo) {
        IeInvoices1pending update = MapstructUtils.convert(bo, IeInvoices1pending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoices1pending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单证受理额外信息信息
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
     * @param IeInvoices1pendingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeInvoices1pendingBo> IeInvoices1pendingBos) {
        List<IeInvoices1pending> IeInvoices1pendings = BeanUtil.copyToList(IeInvoices1pendingBos, IeInvoices1pending.class);
        return baseMapper.saveBatchCom(IeInvoices1pendings);
    }


    @Override
    public IeInvoices1pendingVo queryByUniqueid(Integer invsid) {
        LambdaQueryWrapper<IeInvoices1pending> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInvoices1pending::getUniqueid, invsid);
        IeInvoices1pendingVo ieInvoices1Vo = baseMapper.selectVoOne(lqw);

        return ieInvoices1Vo;
    }

    /**
     * 更新
     * @param ieInvoices1
     * @return
     */
    @Override
    public boolean update(IeInvoices1pending ieInvoices1) {

        UpdateWrapper<IeInvoices1pending> qw = new UpdateWrapper<>();
        qw.eq("uniqueid", ieInvoices1.getUniqueid());
        IeInvoices1pending clone = ObjectUtil.clone(ieInvoices1);
        clone.setUniqueid(null);
        return baseMapper.update(clone, qw) > 0;
    }


    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoices1pending> qw = new QueryWrapper<>();
        qw.in("InvoiceNo", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }

    @Override
    public IeInvoices1pending getInvoices1Byno(String invoiceNo) {
        LambdaQueryWrapper<IeInvoices1pending> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInvoices1pending::getInvoiceNo, invoiceNo);
        IeInvoices1pending ieInvoices1pending = baseMapper.selectOne(lqw, false);
        return ieInvoices1pending;
    }
}
