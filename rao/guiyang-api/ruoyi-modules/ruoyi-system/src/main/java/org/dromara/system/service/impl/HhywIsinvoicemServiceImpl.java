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
import org.dromara.system.domain.bo.HhywIsinvoicemBo;
import org.dromara.system.domain.vo.HhywIsinvoicemVo;
import org.dromara.system.domain.HhywIsinvoicem;
import org.dromara.system.mapper.HhywIsinvoicemMapper;
import org.dromara.system.service.IHhywIsinvoicemService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 国内销售开票主表Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-30
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywIsinvoicemServiceImpl extends ServiceImpl<HhywIsinvoicemMapper, HhywIsinvoicem> implements IHhywIsinvoicemService {

    private final HhywIsinvoicemMapper baseMapper;

    /**
     * 查询国内销售开票主表
     *
     * @param ISMId 主键
     * @return 国内销售开票主表
     */
    @Override
    public HhywIsinvoicemVo queryById(Long ISMId){
        return baseMapper.selectVoById(ISMId);
    }

    /**
     * 分页查询国内销售开票主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内销售开票主表分页列表
     */
    @Override
    public TableDataInfo<HhywIsinvoicemVo> queryPageList(HhywIsinvoicemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywIsinvoicem> lqw = buildQueryWrapper(bo);
        Page<HhywIsinvoicemVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywIsinvoicemVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内销售开票主表列表
     *
     * @param bo 查询条件
     * @return 国内销售开票主表列表
     */
    @Override
    public List<HhywIsinvoicemVo> queryList(HhywIsinvoicemBo bo) {
        LambdaQueryWrapper<HhywIsinvoicem> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywIsinvoicem> buildQueryWrapper(HhywIsinvoicemBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywIsinvoicem> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getISMId() != null, HhywIsinvoicem::getISMId, bo.getISMId());
        lqw.eq(bo.getDocentry() != null, HhywIsinvoicem::getDocentry, bo.getDocentry());
        lqw.eq(StringUtils.isNotBlank(bo.getISInvoiceNo()), HhywIsinvoicem::getISInvoiceNo, bo.getISInvoiceNo());
        lqw.like(StringUtils.isNotBlank(bo.getPdtName()), HhywIsinvoicem::getPdtName, bo.getPdtName());
        lqw.eq(bo.getQuantity() != null, HhywIsinvoicem::getQuantity, bo.getQuantity());
        lqw.eq(bo.getUnitCost() != null, HhywIsinvoicem::getUnitCost, bo.getUnitCost());
        lqw.eq(bo.getUnitCostNt() != null, HhywIsinvoicem::getUnitCostNt, bo.getUnitCostNt());
        lqw.eq(bo.getSubSumValue() != null, HhywIsinvoicem::getSubSumValue, bo.getSubSumValue());
        lqw.eq(bo.getTaxtAmount() != null, HhywIsinvoicem::getTaxtAmount, bo.getTaxtAmount());
        lqw.eq(bo.getTaxrate() != null, HhywIsinvoicem::getTaxrate, bo.getTaxrate());
        lqw.eq(bo.getTotalAmount() != null, HhywIsinvoicem::getTotalAmount, bo.getTotalAmount());
        lqw.eq(bo.getSysdate() != null, HhywIsinvoicem::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增国内销售开票主表
     *
     * @param bo 国内销售开票主表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywIsinvoicemBo bo) {
        HhywIsinvoicem add = MapstructUtils.convert(bo, HhywIsinvoicem.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setISMId(add.getISMId());
        }
        return flag;
    }

    /**
     * 修改国内销售开票主表
     *
     * @param bo 国内销售开票主表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywIsinvoicemBo bo) {
        HhywIsinvoicem update = MapstructUtils.convert(bo, HhywIsinvoicem.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywIsinvoicem entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内销售开票主表信息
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
     * @param HhywIsinvoicemBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywIsinvoicemBo> HhywIsinvoicemBos) {
        List<HhywIsinvoicem> HhywIsinvoicems = BeanUtil.copyToList(HhywIsinvoicemBos, HhywIsinvoicem.class);
        return baseMapper.saveBatchCom(HhywIsinvoicems);
    }
}
