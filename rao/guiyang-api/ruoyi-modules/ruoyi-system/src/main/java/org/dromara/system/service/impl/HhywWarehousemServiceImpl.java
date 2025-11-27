package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywWarehousemBo;
import org.dromara.system.domain.vo.HhywWarehousemVo;
import org.dromara.system.domain.HhywWarehousem;
import org.dromara.system.mapper.HhywWarehousemMapper;
import org.dromara.system.service.IHhywWarehousemService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 创建仓库商品Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-03
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywWarehousemServiceImpl extends ServiceImpl<HhywWarehousemMapper, HhywWarehousem> implements IHhywWarehousemService {

    private final HhywWarehousemMapper baseMapper;

    /**
     * 查询创建仓库商品
     *
     * @param WareHsMId 主键
     * @return 创建仓库商品
     */
    @Override
    public HhywWarehousemVo queryById(Long WareHsMId){
        return baseMapper.selectVoById(WareHsMId);
    }

    /**
     * 分页查询创建仓库商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 创建仓库商品分页列表
     */
    @Override
    public TableDataInfo<HhywWarehousemVo> queryPageList(HhywWarehousemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywWarehousem> lqw = buildQueryWrapper(bo);
        Page<HhywWarehousemVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywWarehousemVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的创建仓库商品列表
     *
     * @param bo 查询条件
     * @return 创建仓库商品列表
     */
    @Override
    public List<HhywWarehousemVo> queryList(HhywWarehousemBo bo) {
        LambdaQueryWrapper<HhywWarehousem> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywWarehousem> buildQueryWrapper(HhywWarehousemBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywWarehousem> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getWareHsMId() != null, HhywWarehousem::getWareHsMId, bo.getWareHsMId());
        lqw.eq(bo.getWareHsId() != null, HhywWarehousem::getWareHsId, bo.getWareHsId());
        lqw.eq(bo.getPdtId() != null, HhywWarehousem::getPdtId, bo.getPdtId());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtno1()), HhywWarehousem::getPdtno1, bo.getPdtno1());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNamec()), HhywWarehousem::getPdtNamec, bo.getPdtNamec());
        lqw.eq(StringUtils.isNotBlank(bo.getLotNo()), HhywWarehousem::getLotNo, bo.getLotNo());
        lqw.eq(StringUtils.isNotBlank(bo.getSpec()), HhywWarehousem::getSpec, bo.getSpec());
        lqw.eq(bo.getAmountps() != null, HhywWarehousem::getAmountps, bo.getAmountps());
        lqw.eq(StringUtils.isNotBlank(bo.getUOM()), HhywWarehousem::getUOM, bo.getUOM());
        lqw.eq(StringUtils.isNotBlank(bo.getUOM1()), HhywWarehousem::getUOM1, bo.getUOM1());
        lqw.eq(bo.getUnitCost() != null, HhywWarehousem::getUnitCost, bo.getUnitCost());
        lqw.eq(bo.getUnitCostNT() != null, HhywWarehousem::getUnitCostNT, bo.getUnitCostNT());
        lqw.eq(bo.getInQnttyItem() != null, HhywWarehousem::getInQnttyItem, bo.getInQnttyItem());
        lqw.eq(bo.getInQnttypiece() != null, HhywWarehousem::getInQnttypiece, bo.getInQnttypiece());
        lqw.eq(bo.getAmntrmbIn() != null, HhywWarehousem::getAmntrmbIn, bo.getAmntrmbIn());
        lqw.eq(bo.getAmntrmbntIn() != null, HhywWarehousem::getAmntrmbntIn, bo.getAmntrmbntIn());
        lqw.eq(bo.getRecQnttyItem() != null, HhywWarehousem::getRecQnttyItem, bo.getRecQnttyItem());
        lqw.eq(bo.getRecQnttyPiece() != null, HhywWarehousem::getRecQnttyPiece, bo.getRecQnttyPiece());
        lqw.eq(bo.getAmountrmb() != null, HhywWarehousem::getAmountrmb, bo.getAmountrmb());
        lqw.eq(bo.getAmountrmbnt() != null, HhywWarehousem::getAmountrmbnt, bo.getAmountrmbnt());
        lqw.eq(bo.getOutQnttyItem1() != null, HhywWarehousem::getOutQnttyItem1, bo.getOutQnttyItem1());
        lqw.eq(bo.getOutQnttyPiece1() != null, HhywWarehousem::getOutQnttyPiece1, bo.getOutQnttyPiece1());
        lqw.eq(bo.getOutFQnttyItem1() != null, HhywWarehousem::getOutFQnttyItem1, bo.getOutFQnttyItem1());
        lqw.eq(bo.getOutFQnttyPiece1() != null, HhywWarehousem::getOutFQnttyPiece1, bo.getOutFQnttyPiece1());
        lqw.eq(bo.getAmntRMB1() != null, HhywWarehousem::getAmntRMB1, bo.getAmntRMB1());
        lqw.eq(bo.getAmntRMBNT1() != null, HhywWarehousem::getAmntRMBNT1, bo.getAmntRMBNT1());
        lqw.eq(bo.getVolume() != null, HhywWarehousem::getVolume, bo.getVolume());
        lqw.eq(bo.getGrossWeight() != null, HhywWarehousem::getGrossWeight, bo.getGrossWeight());
        lqw.eq(StringUtils.isNotBlank(bo.getWareLocNo()), HhywWarehousem::getWareLocNo, bo.getWareLocNo());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywWarehousem::getRemark, bo.getRemark());
        lqw.eq(bo.getDTRA() != null, HhywWarehousem::getDTRA, bo.getDTRA());
        lqw.eq(bo.getDTRC() != null, HhywWarehousem::getDTRC, bo.getDTRC());
        lqw.eq(bo.getUnitCostF1() != null, HhywWarehousem::getUnitCostF1, bo.getUnitCostF1());
        lqw.eq(bo.getAmountFIn1() != null, HhywWarehousem::getAmountFIn1, bo.getAmountFIn1());
        lqw.eq(bo.getTaxamount() != null, HhywWarehousem::getTaxamount, bo.getTaxamount());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorNo()), HhywWarehousem::getVendorNo, bo.getVendorNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCoNameC()), HhywWarehousem::getCoNameC, bo.getCoNameC());
        lqw.eq(bo.getATRAmount() != null, HhywWarehousem::getATRAmount, bo.getATRAmount());
        lqw.eq(bo.getTRCAmount() != null, HhywWarehousem::getTRCAmount, bo.getTRCAmount());
        lqw.eq(bo.getTRCSAmount() != null, HhywWarehousem::getTRCSAmount, bo.getTRCSAmount());
        lqw.eq(bo.getAmntrmb() != null, HhywWarehousem::getAmntrmb, bo.getAmntrmb());
        lqw.eq(bo.getAmntrmbnt() != null, HhywWarehousem::getAmntrmbnt, bo.getAmntrmbnt());
        lqw.eq(StringUtils.isNotBlank(bo.getWareloc()), HhywWarehousem::getWareloc, bo.getWareloc());
        lqw.eq(bo.getOriginalid() != null, HhywWarehousem::getOriginalid, bo.getOriginalid());
        lqw.eq(bo.getTransferamountout() != null, HhywWarehousem::getTransferamountout, bo.getTransferamountout());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywWarehousem::getObjectno, bo.getObjectno());
        lqw.eq(bo.getImpordersid() != null, HhywWarehousem::getImpordersid, bo.getImpordersid());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), HhywWarehousem::getOrderno, bo.getOrderno());
        lqw.eq(bo.getImpnoticsid() != null, HhywWarehousem::getImpnoticsid, bo.getImpnoticsid());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), HhywWarehousem::getInvoiceno, bo.getInvoiceno());
        lqw.eq(bo.getOrdermid() != null, HhywWarehousem::getOrdermid, bo.getOrdermid());
        lqw.eq(bo.getImpnoticmid() != null, HhywWarehousem::getImpnoticmid, bo.getImpnoticmid());
        lqw.eq(bo.getEmpid() != null, HhywWarehousem::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehscode()), HhywWarehousem::getWarehscode, bo.getWarehscode());
        lqw.eq(bo.getUomrate() != null, HhywWarehousem::getUomrate, bo.getUomrate());
        lqw.eq(bo.getYsFlag() != null, HhywWarehousem::getYsFlag, bo.getYsFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), HhywWarehousem::getPdtnamee, bo.getPdtnamee());
        lqw.eq(bo.getTrcst() != null, HhywWarehousem::getTrcst, bo.getTrcst());
        lqw.eq(bo.getTrc() != null, HhywWarehousem::getTrc, bo.getTrc());
        lqw.eq(bo.getAtr() != null, HhywWarehousem::getAtr, bo.getAtr());
        lqw.eq(bo.getOthertaxrate() != null, HhywWarehousem::getOthertaxrate, bo.getOthertaxrate());
        lqw.eq(bo.getOthertaxamount() != null, HhywWarehousem::getOthertaxamount, bo.getOthertaxamount());
        lqw.eq(bo.getPaytaxamount() != null, HhywWarehousem::getPaytaxamount, bo.getPaytaxamount());
        lqw.eq(bo.getKpFlag() != null, HhywWarehousem::getKpFlag, bo.getKpFlag());
        lqw.eq(bo.getYsDate() != null, HhywWarehousem::getYsDate, bo.getYsDate());
        lqw.eq(bo.getHsdj() != null, HhywWarehousem::getHsdj, bo.getHsdj());
        lqw.eq(bo.getBhsdj() != null, HhywWarehousem::getBhsdj, bo.getBhsdj());
        lqw.eq(bo.getWarehsno() != null, HhywWarehousem::getWarehsno, bo.getWarehsno());
        lqw.eq(StringUtils.isNotBlank(bo.getIsno()), HhywWarehousem::getIsno, bo.getIsno());
        lqw.eq(bo.getIsmid() != null, HhywWarehousem::getIsmid, bo.getIsmid());
        lqw.eq(bo.getOriginalsid() != null, HhywWarehousem::getOriginalsid, bo.getOriginalsid());
        lqw.eq(bo.getSotype() != null, HhywWarehousem::getSotype, bo.getSotype());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywWarehousem::getConamejc, bo.getConamejc());
        lqw.eq(bo.getDeptid() != null, HhywWarehousem::getDeptid, bo.getDeptid());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywWarehousem::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getWsAmount() != null, HhywWarehousem::getWsAmount, bo.getWsAmount());
        lqw.eq(bo.getFlag1() != null, HhywWarehousem::getFlag1, bo.getFlag1());
        lqw.eq(bo.getIsmid1() != null, HhywWarehousem::getIsmid1, bo.getIsmid1());
        lqw.eq(StringUtils.isNotBlank(bo.getTradetype()), HhywWarehousem::getTradetype, bo.getTradetype());
        lqw.eq(StringUtils.isNotBlank(bo.getOriginalcountry()), HhywWarehousem::getOriginalcountry, bo.getOriginalcountry());
        lqw.eq(StringUtils.isNotBlank(bo.getPmanufactory()), HhywWarehousem::getPmanufactory, bo.getPmanufactory());
        lqw.eq(StringUtils.isNotBlank(bo.getPackageno()), HhywWarehousem::getPackageno, bo.getPackageno());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketno()), HhywWarehousem::getTicketno, bo.getTicketno());
        lqw.eq(StringUtils.isNotBlank(bo.getSourceObjectno()), HhywWarehousem::getSourceObjectno, bo.getSourceObjectno());
        lqw.eq(bo.getSourceObjid() != null, HhywWarehousem::getSourceObjid, bo.getSourceObjid());
        lqw.eq(StringUtils.isNotBlank(bo.getSourceObjno()), HhywWarehousem::getSourceObjno, bo.getSourceObjno());
        lqw.eq(bo.getSourceObjmid() != null, HhywWarehousem::getSourceObjmid, bo.getSourceObjmid());
        lqw.eq(bo.getSysdate() != null, HhywWarehousem::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增创建仓库商品
     *
     * @param bo 创建仓库商品
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywWarehousemBo bo) {
        HhywWarehousem add = MapstructUtils.convert(bo, HhywWarehousem.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setWareHsMId(add.getWareHsMId());
        }
        return flag;
    }

    /**
     * 修改创建仓库商品
     *
     * @param bo 创建仓库商品
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywWarehousemBo bo) {
        HhywWarehousem update = MapstructUtils.convert(bo, HhywWarehousem.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywWarehousem entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除创建仓库商品信息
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
     * @param HhywWarehousemBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywWarehousemBo> HhywWarehousemBos) {
        List<HhywWarehousem> HhywWarehousems = BeanUtil.copyToList(HhywWarehousemBos, HhywWarehousem.class);
        return baseMapper.saveBatchCom(HhywWarehousems);
    }

    @Override
    public void updateItemData(JSONObject param, HhywWarehousesBo impcontractsBo, HhywWarehouses oldImpcontracts) {
        //更新商品明细
        JSONArray updateRecords = param.getJSONObject("Warehousem").getJSONArray("updateRecords");
        if (CollUtil.isNotEmpty(updateRecords)) {
            List<HhywWarehousemBo> impcontractm_update = BeanUtil.copyToList(updateRecords, HhywWarehousemBo.class);
            CollUtil.map(impcontractm_update, obj -> {
                obj.setWareHsId(oldImpcontracts.getWareHsId());
                return obj;
            }, false);
//            List<IeInvoicemBo> ieInvoicemBos = CollUtil.newArrayList(BeanUtil.toBean(ieInvoicembos_update, IeInvoicemBo.class));
//            this.computeTotal(ieInvoicembos_update, Convert.toDouble(ieInvoicesBo.getExchRate()));
            this.updateBatchById(BeanUtil.copyToList(impcontractm_update, HhywWarehousem.class));
        }

        //插入商品明细
        JSONArray insertRecords = param.getJSONObject("Warehousem").getJSONArray("insertRecords");
        if (CollUtil.isNotEmpty(insertRecords)) {
            List<HhywWarehousemBo> impcontractmbos_insert = BeanUtil.copyToList(insertRecords, HhywWarehousemBo.class);
            CollUtil.map(impcontractmbos_insert, obj -> {
                obj.setWareHsId(oldImpcontracts.getWareHsId());
                return obj;
            }, false);
//            this.computeTotal(ieInvoicembos_insert, Convert.toDouble(ieInvoicesBo.getExchRate()));
            this.insertBatch(impcontractmbos_insert);
        }

        //删除商品明细
        JSONArray removeRecords = param.getJSONObject("Warehousem").getJSONArray("removeRecords");
        if (CollUtil.isNotEmpty(removeRecords)) {
            List<HhywWarehousemBo> ieInvoicembos_del = BeanUtil.copyToList(removeRecords, HhywWarehousemBo.class);
            this.delList(ieInvoicembos_del);
        }
    }

    @Override
    public HhywWarehousemVo selectDetail(Long wareHsMId) {
        return baseMapper.selectDetail(wareHsMId);
    }

    @Override
    public List<HhywWarehousemVo> getDetailByImpordersid(Long wareHsId) {
        return baseMapper.getDetailByImpordersid(wareHsId);
    }

    @Override
    public List<HhywWarehousemVo> getDetailByImpordersid2(Long wareHsId) {
        return baseMapper.getDetailByImpordersid2(wareHsId);
    }

    @Override
    public Map<String, BigDecimal> sumHistoryOutQty(Set<String> keys) {
        List<Map<String, Object>> rawList = baseMapper.sumHistoryOutGroupByOriginal();
        return rawList.stream()
            .filter(map -> keys.contains(Convert.toStr(map.get("key"))))
            .collect(Collectors.toMap(
                map -> Convert.toStr(map.get("key")),
                map -> Convert.toBigDecimal(map.get("qty"), BigDecimal.ZERO)
            ));
    }

    @Override
    public Map<String, BigDecimal> sumHistoryOutItem(Set<String> keys) {
        List<Map<String, Object>> rawList = baseMapper.sumHistoryOutGroupByOriginal();
        return rawList.stream()
            .filter(map -> keys.contains(Convert.toStr(map.get("key"))))
            .collect(Collectors.toMap(
                map -> Convert.toStr(map.get("key")),
                map -> Convert.toBigDecimal(map.get("piece"), BigDecimal.ZERO)
            ));
    }

    public void delList(List<HhywWarehousemBo> impcontractmbosDel) {
        /*Long impordersid = impcontractmbosDel.get(0).getWareHsId();
        List<String> refNo = CollUtil.getFieldValues(impcontractmbosDel, "RefNo", String.class);
        if (CollUtil.isEmpty(refNo)) {
            throw new ServiceException("删除的明细中缺少RefNo内容，无法删除");
        }
        QueryWrapper<HhywWarehousem> qw = new QueryWrapper<>();
        qw.eq("WareHsId", impordersid);
        baseMapper.delete(qw);*/

        //循环删除商品明细，根据主键ordermid字段
        for (HhywWarehousemBo impcontractmBo : impcontractmbosDel){
            baseMapper.deleteById(impcontractmBo.getWareHsMId());
        }
    }

    /**
     * 根据商品ID和进口订单ID统计已实入库数量（排除指定入库单，且按审核状态过滤）
     * @param impordersid 进口订单ID
     * @param pdtId 商品ID
     * @param excludeWareHsId 排除的入库单ID
     * @param auditStatus 审核状态过滤条件
     * @return 已实入库数量总和
     */
    @Override
    public BigDecimal sumReceivedQtyByProduct(Long impordersid, Long pdtId, Long excludeWareHsId, String auditStatus) {
        LambdaQueryWrapper<HhywWarehousem> lqw = Wrappers.lambdaQuery();
        lqw.eq(HhywWarehousem::getImpordersid, impordersid)
            .eq(HhywWarehousem::getPdtId, pdtId)
            .ne(HhywWarehousem::getWareHsId, excludeWareHsId);

        // 如果指定了审核状态，需要关联主表查询审核状态
        if (StrUtil.isNotBlank(auditStatus)) {
            // 子查询获取符合审核状态的入库单ID
            List<HhywWarehouses> approvedWarehouses = Db.list(
                Wrappers.lambdaQuery(HhywWarehouses.class)
                    .eq(HhywWarehouses::getAuditStatus, auditStatus)
                    .select(HhywWarehouses::getWareHsId)
            );

            if (CollUtil.isEmpty(approvedWarehouses)) {
                return BigDecimal.ZERO;
            }

            List<Long> approvedWareHsIds = approvedWarehouses.stream()
                .map(HhywWarehouses::getWareHsId)
                .collect(Collectors.toList());

            lqw.in(HhywWarehousem::getWareHsId, approvedWareHsIds);
        }

        List<HhywWarehousem> warehousemList = this.list(lqw);

        return warehousemList.stream()
            .map(item -> item.getRecQnttyPiece() == null ? BigDecimal.ZERO : item.getRecQnttyPiece())
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
