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
import org.dromara.system.domain.HhywEmpcontractsaccept;
import org.dromara.system.domain.HhywImpcontractm;
import org.dromara.system.domain.bo.HhywEmpcontractsacceptBo;
import org.dromara.system.domain.bo.HhywImpcontractmBo;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywEmpcontractmBo;
import org.dromara.system.domain.vo.HhywEmpcontractmVo;
import org.dromara.system.domain.HhywEmpcontractm;
import org.dromara.system.mapper.HhywEmpcontractmMapper;
import org.dromara.system.service.IHhywEmpcontractmService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 进口订单受理商品明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-11-11
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywEmpcontractmServiceImpl extends ServiceImpl<HhywEmpcontractmMapper, HhywEmpcontractm> implements IHhywEmpcontractmService {

    private final HhywEmpcontractmMapper baseMapper;

    /**
     * 查询进口订单受理商品明细
     *
     * @param empordermId 主键
     * @return 进口订单受理商品明细
     */
    @Override
    public HhywEmpcontractmVo queryById(Long empordermId){
        return baseMapper.selectVoById(empordermId);
    }

    /**
     * 分页查询进口订单受理商品明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口订单受理商品明细分页列表
     */
    @Override
    public TableDataInfo<HhywEmpcontractmVo> queryPageList(HhywEmpcontractmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywEmpcontractm> lqw = buildQueryWrapper(bo);
        Page<HhywEmpcontractmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywEmpcontractmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进口订单受理商品明细列表
     *
     * @param bo 查询条件
     * @return 进口订单受理商品明细列表
     */
    @Override
    public List<HhywEmpcontractmVo> queryList(HhywEmpcontractmBo bo) {
        LambdaQueryWrapper<HhywEmpcontractm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywEmpcontractm> buildQueryWrapper(HhywEmpcontractmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywEmpcontractm> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getEmpOrdermId() != null, HhywEmpcontractm::getEmpOrdermId, bo.getEmpOrdermId());
        lqw.eq(StringUtils.isNotBlank(bo.getSerialNo()), HhywEmpcontractm::getSerialNo, bo.getSerialNo());
        lqw.eq(bo.getPdtId() != null, HhywEmpcontractm::getPdtId, bo.getPdtId());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNo1()), HhywEmpcontractm::getPdtNo1, bo.getPdtNo1());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtCodec()), HhywEmpcontractm::getPdtCodec, bo.getPdtCodec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNamec()), HhywEmpcontractm::getPdtNamec, bo.getPdtNamec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNamee()), HhywEmpcontractm::getPdtNamee, bo.getPdtNamee());
        lqw.eq(StringUtils.isNotBlank(bo.getSpec()), HhywEmpcontractm::getSpec, bo.getSpec());
        lqw.eq(StringUtils.isNotBlank(bo.getUom()), HhywEmpcontractm::getUom, bo.getUom());
        lqw.eq(bo.getUnitPrice() != null, HhywEmpcontractm::getUnitPrice, bo.getUnitPrice());
        lqw.eq(bo.getQuantity() != null, HhywEmpcontractm::getQuantity, bo.getQuantity());
        lqw.eq(bo.getSubPrice() != null, HhywEmpcontractm::getSubPrice, bo.getSubPrice());
        lqw.eq(bo.getOverAge() != null, HhywEmpcontractm::getOverAge, bo.getOverAge());
        lqw.eq(bo.getShortAge() != null, HhywEmpcontractm::getShortAge, bo.getShortAge());
        lqw.eq(StringUtils.isNotBlank(bo.getPortShipping()), HhywEmpcontractm::getPortShipping, bo.getPortShipping());
        lqw.eq(StringUtils.isNotBlank(bo.getPortDestination()), HhywEmpcontractm::getPortDestination, bo.getPortDestination());
        lqw.eq(bo.getKzFlag() != null, HhywEmpcontractm::getKzFlag, bo.getKzFlag());
        lqw.eq(bo.getDdFlag() != null, HhywEmpcontractm::getDdFlag, bo.getDdFlag());
        lqw.eq(bo.getRkFlag() != null, HhywEmpcontractm::getRkFlag, bo.getRkFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getReMark()), HhywEmpcontractm::getReMark, bo.getReMark());
        lqw.eq(bo.getEmpOrdersId() != null, HhywEmpcontractm::getEmpOrdersId, bo.getEmpOrdersId());
        lqw.eq(StringUtils.isNotBlank(bo.getUom1()), HhywEmpcontractm::getUom1, bo.getUom1());
        lqw.eq(bo.getAmountps() != null, HhywEmpcontractm::getAmountps, bo.getAmountps());
        lqw.eq(bo.getUnitPricea() != null, HhywEmpcontractm::getUnitPricea, bo.getUnitPricea());
        lqw.eq(bo.getSubPricea() != null, HhywEmpcontractm::getSubPricea, bo.getSubPricea());
        lqw.eq(bo.getVolume() != null, HhywEmpcontractm::getVolume, bo.getVolume());
        lqw.eq(bo.getGrossWeight() != null, HhywEmpcontractm::getGrossWeight, bo.getGrossWeight());
        lqw.eq(bo.getNetWeight() != null, HhywEmpcontractm::getNetWeight, bo.getNetWeight());
        lqw.eq(StringUtils.isNotBlank(bo.getVolumeUom()), HhywEmpcontractm::getVolumeUom, bo.getVolumeUom());
        lqw.eq(StringUtils.isNotBlank(bo.getWeightUom()), HhywEmpcontractm::getWeightUom, bo.getWeightUom());
        lqw.eq(bo.getAtr() != null, HhywEmpcontractm::getAtr, bo.getAtr());
        lqw.eq(bo.getDtra() != null, HhywEmpcontractm::getDtra, bo.getDtra());
        lqw.eq(bo.getTrcst() != null, HhywEmpcontractm::getTrcst, bo.getTrcst());
        lqw.eq(bo.getTrc() != null, HhywEmpcontractm::getTrc, bo.getTrc());
        lqw.eq(bo.getDtrc() != null, HhywEmpcontractm::getDtrc, bo.getDtrc());
        lqw.eq(bo.getPieces() != null, HhywEmpcontractm::getPieces, bo.getPieces());
        lqw.eq(bo.getDdSl() != null, HhywEmpcontractm::getDdSl, bo.getDdSl());
        lqw.eq(bo.getDdSl1() != null, HhywEmpcontractm::getDdSl1, bo.getDdSl1());
        lqw.eq(bo.getRkSl() != null, HhywEmpcontractm::getRkSl, bo.getRkSl());
        lqw.eq(bo.getRkSl1() != null, HhywEmpcontractm::getRkSl1, bo.getRkSl1());
        lqw.eq(bo.getKzSl() != null, HhywEmpcontractm::getKzSl, bo.getKzSl());
        lqw.eq(StringUtils.isNotBlank(bo.getEmpOrderNo()), HhywEmpcontractm::getEmpOrderNo, bo.getEmpOrderNo());
        lqw.eq(bo.getYdSl() != null, HhywEmpcontractm::getYdSl, bo.getYdSl());
        lqw.eq(bo.getYdSl1() != null, HhywEmpcontractm::getYdSl1, bo.getYdSl1());
        lqw.eq(bo.getBhSl() != null, HhywEmpcontractm::getBhSl, bo.getBhSl());
        lqw.eq(bo.getZtSl() != null, HhywEmpcontractm::getZtSl, bo.getZtSl());
        lqw.eq(bo.getKydSl() != null, HhywEmpcontractm::getKydSl, bo.getKydSl());
        lqw.eq(bo.getRkAmount() != null, HhywEmpcontractm::getRkAmount, bo.getRkAmount());
        lqw.eq(bo.getRkAmount1() != null, HhywEmpcontractm::getRkAmount1, bo.getRkAmount1());
        lqw.eq(bo.getFlag1() != null, HhywEmpcontractm::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywEmpcontractm::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, HhywEmpcontractm::getFlag3, bo.getFlag3());
        return lqw;
    }

    /**
     * 新增进口订单受理商品明细
     *
     * @param bo 进口订单受理商品明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywEmpcontractmBo bo) {
        HhywEmpcontractm add = MapstructUtils.convert(bo, HhywEmpcontractm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEmpOrdermId(add.getEmpOrdermId());
        }
        return flag;
    }

    /**
     * 修改进口订单受理商品明细
     *
     * @param bo 进口订单受理商品明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywEmpcontractmBo bo) {
        HhywEmpcontractm update = MapstructUtils.convert(bo, HhywEmpcontractm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywEmpcontractm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进口订单受理商品明细信息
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
     * @param HhywEmpcontractmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywEmpcontractmBo> HhywEmpcontractmBos) {
        List<HhywEmpcontractm> HhywEmpcontractms = BeanUtil.copyToList(HhywEmpcontractmBos, HhywEmpcontractm.class);

        return baseMapper.saveBatchCom(HhywEmpcontractms);
    }

    @Override
    public void updateItemData(JSONObject param, HhywEmpcontractsacceptBo empcontractsacceptBo, HhywEmpcontractsaccept oldEmpcontracts) {
        //更新商品明细
        JSONArray updateRecords = param.getJSONObject("Impcontractm").getJSONArray("updateRecords");
        if (CollUtil.isNotEmpty(updateRecords)) {
            List<HhywEmpcontractmBo> Empcontractm_update = BeanUtil.copyToList(updateRecords, HhywEmpcontractmBo.class);
            CollUtil.map(Empcontractm_update, obj -> {
                obj.setEmpOrdersId(oldEmpcontracts.getEmpOrderSid());
                return obj;
            }, false);
//            List<IeInvoicemBo> ieInvoicemBos = CollUtil.newArrayList(BeanUtil.toBean(ieInvoicembos_update, IeInvoicemBo.class));
//            this.computeTotal(ieInvoicembos_update, Convert.toDouble(ieInvoicesBo.getExchRate()));
            this.updateBatchById(BeanUtil.copyToList(Empcontractm_update, HhywEmpcontractm.class));
        }

        //插入商品明细
        JSONArray insertRecords = param.getJSONObject("Impcontractm").getJSONArray("insertRecords");
        if (CollUtil.isNotEmpty(insertRecords)) {
            List<HhywEmpcontractmBo> Empcontractmbos_insert = BeanUtil.copyToList(insertRecords, HhywEmpcontractmBo.class);
            CollUtil.map(Empcontractmbos_insert, obj -> {
                obj.setEmpOrdersId(oldEmpcontracts.getEmpOrderSid());
                return obj;
            }, false);
//            this.computeTotal(ieInvoicembos_insert, Convert.toDouble(ieInvoicesBo.getExchRate()));
            this.insertBatch(Empcontractmbos_insert);
        }

        //删除商品明细
        JSONArray removeRecords = param.getJSONObject("Impcontractm").getJSONArray("removeRecords");
        if (CollUtil.isNotEmpty(removeRecords)) {
            List<HhywEmpcontractmBo> ieInvoicembos_del = BeanUtil.copyToList(removeRecords, HhywEmpcontractmBo.class);
            this.delList(ieInvoicembos_del);
        }

        //让数据库触发器来实现 TOdo 暂时让前端计算，后端保存
//        this.computeAllTotal(BeanUtil.toBean(ieInvoicesBo,IeInvoices.class));
//        if (CollUtil.isNotEmpty(removeRecords) || CollUtil.isNotEmpty(insertRecords) || CollUtil.isNotEmpty(updateRecords)) {
//            this.resortContrla(ieInvoicesBo.getInvoiceNo());
//        }
    }

    @Override
    public void delList(List<HhywEmpcontractmBo> ieInvoicembosDel) {
              /*Long impordersid = impcontractmbosDel.get(0).getImpordersid();
        List<String> refNo = CollUtil.getFieldValues(impcontractmbosDel, "RefNo", String.class);
        if (CollUtil.isEmpty(refNo)) {
            throw new ServiceException("删除的明细中缺少RefNo内容，无法删除");
        }*/

        /*QueryWrapper<HhywImpcontractm> qw = new QueryWrapper<>();
        qw.eq("impordersid", impordersid);
        baseMapper.delete(qw);*/

        //循环删除商品明细，根据主键ordermid字段
        for (HhywEmpcontractmBo EmpcontractmBo : ieInvoicembosDel){
            baseMapper.deleteById(EmpcontractmBo.getEmpOrdermId());
        }
    }

    @Override
    public void removeallByEmpordersids(Long[] empOrderSids) {
        QueryWrapper<HhywEmpcontractm> qw = new QueryWrapper<>();
        qw.in("empordersid", empOrderSids);
        baseMapper.delete(qw);
    }

    @Override
    public List<HhywEmpcontractmVo> getDetailByImpordersid(Long empordermids) {
        return baseMapper.getDetailByImpordersid(empordermids);
    }


}
