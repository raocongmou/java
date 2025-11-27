package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.IeInvcontactinfo;
import org.dromara.system.domain.bo.HhywImpcontractsBo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywImpcontractmBo;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.system.domain.HhywImpcontractm;
import org.dromara.system.mapper.HhywImpcontractmMapper;
import org.dromara.system.service.IHhywImpcontractmService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-22
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywImpcontractmServiceImpl extends ServiceImpl<HhywImpcontractmMapper, HhywImpcontractm> implements IHhywImpcontractmService {

    private final HhywImpcontractmMapper baseMapper;

    /**
     * 查询商品明细
     *
     * @param ordermid 主键
     * @return 商品明细
     */
    @Override
    public HhywImpcontractmVo queryById(Long ordermid){
        return baseMapper.selectVoById(ordermid);
    }

    /**
     * 分页查询商品明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品明细分页列表
     */
    @Override
    public TableDataInfo<HhywImpcontractmVo> queryPageList(HhywImpcontractmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpcontractm> lqw = buildQueryWrapper(bo);
        Page<HhywImpcontractmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpcontractmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品明细列表
     *
     * @param bo 查询条件
     * @return 商品明细列表
     */
    @Override
    public List<HhywImpcontractmVo> queryList(HhywImpcontractmBo bo) {
        LambdaQueryWrapper<HhywImpcontractm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpcontractm> buildQueryWrapper(HhywImpcontractmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpcontractm> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPdtid() != null, HhywImpcontractm::getPdtid, bo.getPdtid());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtno1()), HhywImpcontractm::getPdtno1, bo.getPdtno1());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtcodec()), HhywImpcontractm::getPdtcodec, bo.getPdtcodec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamec()), HhywImpcontractm::getPdtnamec, bo.getPdtnamec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), HhywImpcontractm::getPdtnamee, bo.getPdtnamee());
        lqw.eq(StringUtils.isNotBlank(bo.getSpec()), HhywImpcontractm::getSpec, bo.getSpec());
        lqw.eq(StringUtils.isNotBlank(bo.getUom()), HhywImpcontractm::getUom, bo.getUom());
        lqw.eq(bo.getUnitprice() != null, HhywImpcontractm::getUnitprice, bo.getUnitprice());
        lqw.eq(bo.getQuantity() != null, HhywImpcontractm::getQuantity, bo.getQuantity());
        lqw.eq(bo.getSubprice() != null, HhywImpcontractm::getSubprice, bo.getSubprice());
        lqw.eq(bo.getOverage() != null, HhywImpcontractm::getOverage, bo.getOverage());
        lqw.eq(bo.getShortage() != null, HhywImpcontractm::getShortage, bo.getShortage());
        lqw.eq(StringUtils.isNotBlank(bo.getPortshipping()), HhywImpcontractm::getPortshipping, bo.getPortshipping());
        lqw.eq(StringUtils.isNotBlank(bo.getPortdestination()), HhywImpcontractm::getPortdestination, bo.getPortdestination());
        lqw.eq(bo.getKzFlag() != null, HhywImpcontractm::getKzFlag, bo.getKzFlag());
        lqw.eq(bo.getDdFlag() != null, HhywImpcontractm::getDdFlag, bo.getDdFlag());
        lqw.eq(bo.getRkFlag() != null, HhywImpcontractm::getRkFlag, bo.getRkFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywImpcontractm::getRemark, bo.getRemark());
        lqw.eq(bo.getOrdermid() != null, HhywImpcontractm::getOrdermid, bo.getOrdermid());
        lqw.eq(bo.getImpordersid() != null, HhywImpcontractm::getImpordersid, bo.getImpordersid());
        lqw.eq(StringUtils.isNotBlank(bo.getUom1()), HhywImpcontractm::getUom1, bo.getUom1());
        lqw.eq(bo.getAmountps() != null, HhywImpcontractm::getAmountps, bo.getAmountps());
        lqw.eq(bo.getUnitpricea() != null, HhywImpcontractm::getUnitpricea, bo.getUnitpricea());
        lqw.eq(bo.getSubpricea() != null, HhywImpcontractm::getSubpricea, bo.getSubpricea());
        lqw.eq(bo.getVolume() != null, HhywImpcontractm::getVolume, bo.getVolume());
        lqw.eq(bo.getGrossweight() != null, HhywImpcontractm::getGrossweight, bo.getGrossweight());
        lqw.eq(bo.getNetweight() != null, HhywImpcontractm::getNetweight, bo.getNetweight());
        lqw.eq(StringUtils.isNotBlank(bo.getVolumeuom()), HhywImpcontractm::getVolumeuom, bo.getVolumeuom());
        lqw.eq(StringUtils.isNotBlank(bo.getWeightuom()), HhywImpcontractm::getWeightuom, bo.getWeightuom());
        lqw.eq(bo.getAtr() != null, HhywImpcontractm::getAtr, bo.getAtr());
        lqw.eq(bo.getDtra() != null, HhywImpcontractm::getDtra, bo.getDtra());
        lqw.eq(bo.getTrcst() != null, HhywImpcontractm::getTrcst, bo.getTrcst());
        lqw.eq(bo.getTrc() != null, HhywImpcontractm::getTrc, bo.getTrc());
        lqw.eq(bo.getDtrc() != null, HhywImpcontractm::getDtrc, bo.getDtrc());
        lqw.eq(bo.getPieces() != null, HhywImpcontractm::getPieces, bo.getPieces());
        lqw.eq(bo.getDdSl() != null, HhywImpcontractm::getDdSl, bo.getDdSl());
        lqw.eq(bo.getDdSl1() != null, HhywImpcontractm::getDdSl1, bo.getDdSl1());
        lqw.eq(bo.getRkSl() != null, HhywImpcontractm::getRkSl, bo.getRkSl());
        lqw.eq(bo.getRkSl1() != null, HhywImpcontractm::getRkSl1, bo.getRkSl1());
        lqw.eq(bo.getKzSl() != null, HhywImpcontractm::getKzSl, bo.getKzSl());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), HhywImpcontractm::getOrderno, bo.getOrderno());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditstatus()), HhywImpcontractm::getAuditstatus, bo.getAuditstatus());
        lqw.eq(bo.getYdSl() != null, HhywImpcontractm::getYdSl, bo.getYdSl());
        lqw.eq(bo.getYdSl1() != null, HhywImpcontractm::getYdSl1, bo.getYdSl1());
        lqw.eq(bo.getBhSl() != null, HhywImpcontractm::getBhSl, bo.getBhSl());
        lqw.eq(bo.getZtSl() != null, HhywImpcontractm::getZtSl, bo.getZtSl());
        lqw.eq(bo.getKydSl() != null, HhywImpcontractm::getKydSl, bo.getKydSl());
        lqw.eq(bo.getRkAmount() != null, HhywImpcontractm::getRkAmount, bo.getRkAmount());
        lqw.eq(bo.getRkAmount1() != null, HhywImpcontractm::getRkAmount1, bo.getRkAmount1());
        lqw.eq(bo.getFlag1() != null, HhywImpcontractm::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywImpcontractm::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, HhywImpcontractm::getFlag3, bo.getFlag3());
        return lqw;
    }

    /**
     * 新增商品明细
     *
     * @param bo 商品明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpcontractmBo bo) {
        HhywImpcontractm add = MapstructUtils.convert(bo, HhywImpcontractm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setOrdermid(add.getOrdermid());
        }
        return flag;
    }

    /**
     * 修改商品明细
     *
     * @param bo 商品明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpcontractmBo bo) {
        HhywImpcontractm update = MapstructUtils.convert(bo, HhywImpcontractm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpcontractm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品明细信息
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
     * @param HhywImpcontractmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpcontractmBo> HhywImpcontractmBos) {
//        List<HhywImpcontractm> HhywImpcontractms = BeanUtil.copyToList(HhywImpcontractmBos, HhywImpcontractm.class);
//        return baseMapper.saveBatchCom(HhywImpcontractms);
        if (CollUtil.isEmpty(HhywImpcontractmBos)) {
            return true; // 空列表直接返回 true，避免异常
        }
        // Bo -> Entity 映射
        List<HhywImpcontractm> entities = BeanUtil.copyToList(HhywImpcontractmBos, HhywImpcontractm.class);

        // 使用 ServiceImpl 提供的标准批量保存方法
        return this.saveBatch(entities);
    }

    @Override
    public HhywImpcontractmVo selectDetail(Long ordermid) {
        return baseMapper.selectDetail(ordermid);
    }

    @Override
    public Page<HhywImpcontractmVo> getDetailByImpordersid(Page<?> page, Long impordersid) {
        return baseMapper.getDetailByImpordersid(page, impordersid);
    }

    @Override
    public void updateItemData(JSONObject param, HhywImpcontractsBo impcontractsBo, HhywImpcontracts oldImpcontracts) {
        //更新商品明细
        JSONArray updateRecords = param.getJSONObject("Impcontractm").getJSONArray("updateRecords");
        if (CollUtil.isNotEmpty(updateRecords)) {
            List<HhywImpcontractmBo> impcontractm_update = BeanUtil.copyToList(updateRecords, HhywImpcontractmBo.class);
            CollUtil.map(impcontractm_update, obj -> {
                obj.setImpordersid(oldImpcontracts.getImpordersid());
                return obj;
            }, false);
//            List<IeInvoicemBo> ieInvoicemBos = CollUtil.newArrayList(BeanUtil.toBean(ieInvoicembos_update, IeInvoicemBo.class));
//            this.computeTotal(ieInvoicembos_update, Convert.toDouble(ieInvoicesBo.getExchRate()));
            this.updateBatchById(BeanUtil.copyToList(impcontractm_update, HhywImpcontractm.class));
        }

        //插入商品明细
        JSONArray insertRecords = param.getJSONObject("Impcontractm").getJSONArray("insertRecords");
        if (CollUtil.isNotEmpty(insertRecords)) {
            List<HhywImpcontractmBo> impcontractmbos_insert = BeanUtil.copyToList(insertRecords, HhywImpcontractmBo.class);
            CollUtil.map(impcontractmbos_insert, obj -> {
                obj.setImpordersid(oldImpcontracts.getImpordersid());
                return obj;
            }, false);
//            this.computeTotal(ieInvoicembos_insert, Convert.toDouble(ieInvoicesBo.getExchRate()));
            this.insertBatch(impcontractmbos_insert);
        }

        //删除商品明细
        JSONArray removeRecords = param.getJSONObject("Impcontractm").getJSONArray("removeRecords");
        if (CollUtil.isNotEmpty(removeRecords)) {
            List<HhywImpcontractmBo> ieInvoicembos_del = BeanUtil.copyToList(removeRecords, HhywImpcontractmBo.class);
            this.delList(ieInvoicembos_del);
        }

        //让数据库触发器来实现 TOdo 暂时让前端计算，后端保存
//        this.computeAllTotal(BeanUtil.toBean(ieInvoicesBo,IeInvoices.class));
//        if (CollUtil.isNotEmpty(removeRecords) || CollUtil.isNotEmpty(insertRecords) || CollUtil.isNotEmpty(updateRecords)) {
//            this.resortContrla(ieInvoicesBo.getInvoiceNo());
//        }
    }

    @Override
    public void delList(List<HhywImpcontractmBo> impcontractmbosDel) {
        /*Long impordersid = impcontractmbosDel.get(0).getImpordersid();
        List<String> refNo = CollUtil.getFieldValues(impcontractmbosDel, "RefNo", String.class);
        if (CollUtil.isEmpty(refNo)) {
            throw new ServiceException("删除的明细中缺少RefNo内容，无法删除");
        }*/

        /*QueryWrapper<HhywImpcontractm> qw = new QueryWrapper<>();
        qw.eq("impordersid", impordersid);
        baseMapper.delete(qw);*/

        //循环删除商品明细，根据主键ordermid字段
        for (HhywImpcontractmBo impcontractmBo : impcontractmbosDel){
            baseMapper.deleteById(impcontractmBo.getOrdermid());
        }
    }

    @Override
    public void removeallByImpordersids(String[] impordersids) {
        QueryWrapper<HhywImpcontractm> qw = new QueryWrapper<>();
        qw.in("impordersid", impordersids);
        baseMapper.delete(qw);
    }
}
