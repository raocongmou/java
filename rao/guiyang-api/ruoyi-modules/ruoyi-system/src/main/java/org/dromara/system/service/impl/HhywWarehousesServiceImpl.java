package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.constant.HhywConstant;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.HhywImpnoticsVo;
import org.dromara.system.domain.vo.HhywWarehouseInventoryVo;
import org.dromara.system.domain.vo.HhywWarehousesVo;
import org.dromara.system.mapper.*;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 仓库业务主Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-03
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywWarehousesServiceImpl extends ServiceImpl<HhywWarehousesMapper, HhywWarehouses>
    implements IHhywWarehousesService {

    private final HhywWarehousesMapper baseMapper;
    @Autowired
    CommFuncServiceImpl commFuncServicebean;
    @Autowired
    private IHhywCheckoutDetailService iHhywCheckoutDetailService;
    @Autowired
    private IHhywCheckinStockService iHhywCheckinStockService;
    @Autowired
    private IHhywWarehousemService iHhywWarehousemService;
    @Autowired
    private IHhywWarehouseFlowTraceService hhywWarehouseFlowTraceService;
    @Autowired
    private final IeFilesuploadServiceImpl ieFilesuploadService;
    private final IIeFileprocessService ieFileprocessService;
    private final CommFuncServiceImpl commFuncServiceImpl;
    @Autowired
    private HhywImpcontractmMapper hhywImpcontractmMapper;
    @Autowired
    private HhywImpnoticmMapper hhywImpnoticmMapper;
    @Autowired
    private HhywImpnoticsMapper hhywImpnoticsMapper;
    @Autowired
    private HhywWarehousemMapper hhywWarehousemMapper;
    @Autowired
    private HhywCheckinStockMapper hhywCheckinStockMapper;
    @Autowired
    private HhywImpcontractsMapper hhywImpcontractsMapper;
    @Autowired
    private HhywCheckoutDetailMapper hhywCheckoutDetailMapper;
    @Autowired
    private HhywCheckoutDetailServiceImpl hhywCheckoutDetailServiceImpl;

    /**
     * 查询仓库业务主
     *
     * @param WareHsId 主键
     * @return 仓库业务主
     */
    @Override
    public HhywWarehousesVo queryById(Long WareHsId) {
        return baseMapper.selectVoById(WareHsId);
    }

    /**
     * 分页查询仓库业务主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 仓库业务主分页列表
     */
    @Override
    public TableDataInfo<HhywWarehousesVo> queryPageList(HhywWarehousesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywWarehouses> lqw = buildQueryWrapper(bo);
        Page<HhywWarehousesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywWarehousesVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的仓库业务主列表
     *
     * @param bo 查询条件
     * @return 仓库业务主列表
     */
    @Override
    public List<HhywWarehousesVo> queryList(HhywWarehousesBo bo) {
        LambdaQueryWrapper<HhywWarehouses> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywWarehouses> buildQueryWrapper(HhywWarehousesBo bo) {
        Map<String, Object> params = bo.getParams();
        LoginUser loginUser = LoginHelper.getLoginUser();
        String tenantId = loginUser.getTenantId();
        LambdaQueryWrapper<HhywWarehouses> lqw = Wrappers.<HhywWarehouses>lambdaQuery(HhywWarehouses.class)
            .eq(StringUtils.isNotBlank(tenantId), HhywWarehouses::getTenantId, tenantId);

        lqw.eq(bo.getWareHsId() != null, HhywWarehouses::getWareHsId, bo.getWareHsId());
        lqw.eq(bo.getWareHsId1() != null, HhywWarehouses::getWareHsId1, bo.getWareHsId1());
        lqw.eq(StringUtils.isNotBlank(bo.getWareHsW()), HhywWarehouses::getWareHsW, bo.getWareHsW());
        lqw.eq(bo.getWareHsNo() != null, HhywWarehouses::getWareHsNo, bo.getWareHsNo());
        lqw.eq(bo.getWareHsType() != null, HhywWarehouses::getWareHsType, bo.getWareHsType());
        lqw.eq(StringUtils.isNotBlank(bo.getWareHscode()), HhywWarehouses::getWareHscode, bo.getWareHscode());
        lqw.eq(StringUtils.isNotBlank(bo.getWareHsClss()), HhywWarehouses::getWareHsClss, bo.getWareHsClss());
        lqw.eq(bo.getWareDate() != null, HhywWarehouses::getWareDate, bo.getWareDate());
        lqw.eq(bo.getGetDate() != null, HhywWarehouses::getGetDate, bo.getGetDate());
        lqw.eq(bo.getRecieveDate() != null, HhywWarehouses::getRecieveDate, bo.getRecieveDate());
        lqw.eq(StringUtils.isNotBlank(bo.getWareLocNo()), HhywWarehouses::getWareLocNo, bo.getWareLocNo());
        lqw.eq(StringUtils.isNotBlank(bo.getWareLoc()), HhywWarehouses::getWareLoc, bo.getWareLoc());
        lqw.eq(bo.getWareHsNo1() != null, HhywWarehouses::getWareHsNo1, bo.getWareHsNo1());
        lqw.eq(StringUtils.isNotBlank(bo.getRcvPrt()), HhywWarehouses::getRcvPrt, bo.getRcvPrt());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywWarehouses::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getPurchaseNo()), HhywWarehouses::getPurchaseNo, bo.getPurchaseNo());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorNo()), HhywWarehouses::getVendorNo, bo.getVendorNo());
        lqw.like(StringUtils.isNotBlank(bo.getVendorName()), HhywWarehouses::getVendorName, bo.getVendorName());
        lqw.eq(StringUtils.isNotBlank(bo.getCustNo()), HhywWarehouses::getCustNo, bo.getCustNo());
        lqw.like(StringUtils.isNotBlank(bo.getCustname()), HhywWarehouses::getCustname, bo.getCustname());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), HhywWarehouses::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getExchangRt() != null, HhywWarehouses::getExchangRt, bo.getExchangRt());
        lqw.eq(bo.getTransFee() != null, HhywWarehouses::getTransFee, bo.getTransFee());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditStatus()), HhywWarehouses::getAuditStatus, bo.getAuditStatus());
        lqw.eq(bo.getAuditdate() != null, HhywWarehouses::getAuditdate, bo.getAuditdate());
        lqw.eq(bo.getAuditorid() != null, HhywWarehouses::getAuditorid, bo.getAuditorid());
        lqw.eq(bo.getCustodian() != null, HhywWarehouses::getCustodian, bo.getCustodian());
        lqw.eq(bo.getEmployeeId() != null, HhywWarehouses::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getDeptId() != null, HhywWarehouses::getDeptId, bo.getDeptId());
        lqw.eq(bo.getSaleperson() != null, HhywWarehouses::getSaleperson, bo.getSaleperson());
        lqw.eq(bo.getAmntRmb() != null, HhywWarehouses::getAmntRmb, bo.getAmntRmb());
        lqw.eq(bo.getAmntRmbNT() != null, HhywWarehouses::getAmntRmbNT, bo.getAmntRmbNT());
        lqw.eq(bo.getExpNoticsId() != null, HhywWarehouses::getExpNoticsId, bo.getExpNoticsId());
        lqw.eq(StringUtils.isNotBlank(bo.getExpNoticNo()), HhywWarehouses::getExpNoticNo, bo.getExpNoticNo());
        lqw.eq(bo.getRPAmount() != null, HhywWarehouses::getRPAmount, bo.getRPAmount());
        lqw.eq(bo.getRPDate() != null, HhywWarehouses::getRPDate, bo.getRPDate());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNo()), HhywWarehouses::getRefNo, bo.getRefNo());
        lqw.eq(bo.getRRDate() != null, HhywWarehouses::getRRDate, bo.getRRDate());
        lqw.eq(StringUtils.isNotBlank(bo.getOutType()), HhywWarehouses::getOutType, bo.getOutType());
        lqw.eq(StringUtils.isNotBlank(bo.getWareLoc1()), HhywWarehouses::getWareLoc1, bo.getWareLoc1());
        lqw.eq(StringUtils.isNotBlank(bo.getCustName1()), HhywWarehouses::getCustName1, bo.getCustName1());
        lqw.eq(StringUtils.isNotBlank(bo.getFeepayer()), HhywWarehouses::getFeepayer, bo.getFeepayer());
        lqw.eq(bo.getValidate() != null, HhywWarehouses::getValidate, bo.getValidate());
        lqw.eq(bo.getYsFlag() != null, HhywWarehouses::getYsFlag, bo.getYsFlag());
        lqw.eq(bo.getKpFlag() != null, HhywWarehouses::getKpFlag, bo.getKpFlag());
        lqw.eq(bo.getKpAmount() != null, HhywWarehouses::getKpAmount, bo.getKpAmount());
        lqw.eq(bo.getFhFlag() != null, HhywWarehouses::getFhFlag, bo.getFhFlag());
        lqw.eq(bo.getFhDate() != null, HhywWarehouses::getFhDate, bo.getFhDate());
        lqw.eq(StringUtils.isNotBlank(bo.getTranscono()), HhywWarehouses::getTranscono, bo.getTranscono());
        lqw.eq(StringUtils.isNotBlank(bo.getTransco()), HhywWarehouses::getTransco, bo.getTransco());
        lqw.eq(bo.getInqnttypiece() != null, HhywWarehouses::getInqnttypiece, bo.getInqnttypiece());
        lqw.eq(bo.getRecqnttypiece() != null, HhywWarehouses::getRecqnttypiece, bo.getRecqnttypiece());
        lqw.eq(bo.getIndate() != null, HhywWarehouses::getIndate, bo.getIndate());
        lqw.eq(bo.getOutdate() != null, HhywWarehouses::getOutdate, bo.getOutdate());
        lqw.eq(bo.getStorecharge() != null, HhywWarehouses::getStorecharge, bo.getStorecharge());
        lqw.eq(bo.getIncidental() != null, HhywWarehouses::getIncidental, bo.getIncidental());
        lqw.eq(bo.getExtracharge() != null, HhywWarehouses::getExtracharge, bo.getExtracharge());
        lqw.eq(bo.getIncidentalamt() != null, HhywWarehouses::getIncidentalamt, bo.getIncidentalamt());
        lqw.eq(bo.getSotype() != null, HhywWarehouses::getSotype, bo.getSotype());
        lqw.eq(bo.getPrintflag() != null, HhywWarehouses::getPrintflag, bo.getPrintflag());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywWarehouses::getConamejc, bo.getConamejc());
        lqw.eq(bo.getEmpid() != null, HhywWarehouses::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getShipmemo()), HhywWarehouses::getShipmemo, bo.getShipmemo());
        lqw.eq(bo.getRkFlag() != null, HhywWarehouses::getRkFlag, bo.getRkFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode1()), HhywWarehouses::getCurrencycode1, bo.getCurrencycode1());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywWarehouses::getObjectno, bo.getObjectno());
        lqw.eq(bo.getFlag1() != null, HhywWarehouses::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywWarehouses::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, HhywWarehouses::getFlag3, bo.getFlag3());
        lqw.eq(StringUtils.isNotBlank(bo.getFhtype()), HhywWarehouses::getFhtype, bo.getFhtype());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno3()), HhywWarehouses::getObjectno3, bo.getObjectno3());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno1()), HhywWarehouses::getRefno1, bo.getRefno1());
        lqw.eq(StringUtils.isNotBlank(bo.getWareEntryno()), HhywWarehouses::getWareEntryno, bo.getWareEntryno());
        lqw.eq(bo.getSysdate() != null, HhywWarehouses::getSysdate, bo.getSysdate());
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), HhywWarehouses::getAuditStatus, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        return lqw;
    }

    /**
     * 新增仓库业务主
     *
     * @return 是否新增成功
     */
    @Override
    @Transactional
    public HhywWarehousesBo insertByBo(JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 1. 主表处理
        HhywWarehousesBo warehousesBo = BeanUtil.toBean(param.get("Warehouses"), HhywWarehousesBo.class);
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        warehousesBo.setEmpid(loginUser.getEmployeeid());
        Date sysdate = DateUtil.date();
        warehousesBo.setSysdate(sysdate);
        warehousesBo.setWareDate(sysdate);

        String wareHsType = Convert.toStr(warehousesBo.getWareHsType());

        // 判断并生成单据号
        if (StrUtil.equals(wareHsType, "1")) {
            warehousesBo.setWareHsNo(convertToLong(commFuncServiceImpl.getNextObjid("SquWareIn")));
        } else if (StrUtil.equals(wareHsType, "2")) {
            warehousesBo.setWareHsNo(convertToLong(commFuncServiceImpl.getNextObjid("SquWareOut")));
        }

        // 重复单号校验
        if (StrUtil.isNotBlank(warehousesBo.getWareHsNo() + "")) {
            LambdaQueryWrapper<HhywWarehouses> lqwCheck = Wrappers.lambdaQuery(HhywWarehouses.class)
                .eq(HhywWarehouses::getWareHsNo, warehousesBo.getWareHsNo());
            if (Db.count(lqwCheck) >= 1) {
                throw new ServiceException("数据库存在重复单据号");
            }
        }

        HhywWarehouses entity = new HhywWarehouses();
        BeanUtil.copyProperties(warehousesBo, entity, CopyOptions.create().ignoreNullValue());
        entity.setCustodian(LoginHelper.getLoginUser().getEmployeeid());
        baseMapper.insert(entity);
        warehousesBo.setWareHsId(entity.getWareHsId());
        Long wareHsId = entity.getWareHsId();

        // 2. 子表处理（商品明细）
        List<HhywWarehousemBo> warehousemBos = BeanUtil.copyToList(
            param.getJSONObject("Warehousem").getJSONArray("insertRecords"), HhywWarehousemBo.class);

        if (StrUtil.equals(wareHsType, "1")) {
            // ========= 入库数量校验 =========
            for (HhywWarehousemBo item : warehousemBos) {
                if (item.getImpnoticmid() == null) {
                    throw new ServiceException("商品 [" + item.getPdtNamec() + "] 缺少到单明细ID");
                }

                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(item.getImpnoticmid());
                if (impnoticm == null) {
                    throw new ServiceException("未找到商品 [" + item.getPdtNamec() + "] 对应的到单明细记录");
                }

                BigDecimal ddSl = Convert.toBigDecimal(impnoticm.getQuantity(), BigDecimal.ZERO);
                BigDecimal hisInQty = Convert.toBigDecimal(
                    hhywWarehousemMapper.sumHistoryInQtyByImpNoticMid(item.getImpnoticmid()), BigDecimal.ZERO);
                BigDecimal remainQty = ddSl.subtract(hisInQty).max(BigDecimal.ZERO);
                BigDecimal currentInQty = Convert.toBigDecimal(item.getRecQnttyPiece(), BigDecimal.ZERO);

                if (currentInQty.compareTo(remainQty) > 0) {
                    throw new ServiceException(StrUtil.format(
                        "商品 [{}] 入库数量超限：本次入库 [{}] 超过剩余可入库 [{}] (到单总量={}，历史已入库={})",
                        item.getPdtNamec(),
                        currentInQty.stripTrailingZeros().toPlainString(),
                        remainQty.stripTrailingZeros().toPlainString(),
                        ddSl.stripTrailingZeros().toPlainString(),
                        hisInQty.stripTrailingZeros().toPlainString()
                    ));
                }
            }

            // ========= 插入明细 + 回写 krk_sl =========
            for (HhywWarehousemBo bo : warehousemBos) {
                bo.setWareHsId(wareHsId);
                bo.setWarehsno(warehousesBo.getWareHsNo());
                bo.setEmpid(loginUser.getEmployeeid());
                bo.setSysdate(sysdate);
                bo.setCurrencycode(warehousesBo.getCurrencyCode());
                bo.setOriginalsid(entity.getWareHsId());
                bo.setOriginalid(bo.getWareHsMId());
                iHhywWarehousemService.insertByBo(bo);

                // 此时 WareHsMId 已经生成并回填
                if (bo.getWareHsMId() != null) {
                    bo.setOriginalid(bo.getWareHsMId());

                    // 二次更新 originalid 字段
                    LambdaUpdateWrapper<HhywWarehousem> updateWrapper = Wrappers.lambdaUpdate(HhywWarehousem.class)
                        .set(HhywWarehousem::getOriginalid, bo.getWareHsMId())
                        .eq(HhywWarehousem::getWareHsMId, bo.getWareHsMId());
                    hhywWarehousemMapper.update(null, updateWrapper);
                } else {
                    throw new ServiceException("生成 WareHsMId 失败，无法回填 originalid");
                }

            }

            // krk_sl 回写
            Set<Long> impnoticmIds = warehousemBos.stream()
                .map(HhywWarehousemBo::getImpnoticmid).filter(Objects::nonNull).collect(Collectors.toSet());

            for (Long impnoticmid : impnoticmIds) {
                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(impnoticmid);
                if (impnoticm == null) continue;

                BigDecimal ddQty = Convert.toBigDecimal(impnoticm.getQuantity(), BigDecimal.ZERO);
                BigDecimal hisQty = Convert.toBigDecimal(
                    hhywWarehousemMapper.sumHistoryInQtyByImpNoticMid(impnoticmid), BigDecimal.ZERO);

                BigDecimal krkSl = ddQty.subtract(hisQty).max(BigDecimal.ZERO);
                HhywImpnoticm update = new HhywImpnoticm();
                update.setImpnoticmid(impnoticmid);
                update.setKrkSl(krkSl);
                hhywImpnoticmMapper.updateById(update);
            }

            // ========= 插入辅助表 =========
            List<HhywCheckinStockBo> checkinStockBos = BeanUtil.copyToList(
                param.getJSONObject("Warehousem").getJSONArray("insertRecords"), HhywCheckinStockBo.class);

            if (warehousemBos.size() != checkinStockBos.size()) {
                throw new ServiceException("商品明细与入库辅助表记录数量不一致");
            }

            for (int i = 0; i < checkinStockBos.size(); i++) {
                HhywWarehousemBo mBo = warehousemBos.get(i);
                HhywCheckinStockBo sBo = checkinStockBos.get(i);

                if (mBo.getWareHsMId() == null) {
                    throw new ServiceException("明细 WareHsMId 不能为空");
                }

                sBo.setWarehsid(wareHsId);
                sBo.setWarehsmid(mBo.getWareHsMId());
                sBo.setEmpid(loginUser.getEmployeeid());
                sBo.setSysdate(sysdate);
                sBo.setWarehsno(warehousesBo.getWareHsNo());
                sBo.setOriginalid(mBo.getWareHsMId());
                sBo.setOriginalsid(wareHsId);



                sBo.setPdtid(mBo.getPdtId());
                sBo.setPdtno1(mBo.getPdtno1());
                sBo.setLotno(mBo.getLotNo());
                sBo.setOrderno(mBo.getOrderno());
                sBo.setOrdermid(mBo.getOrdermid());
                sBo.setUomrate(mBo.getUomrate());
                sBo.setCbj(mBo.getUnitCost());
                sBo.setBhscbj(mBo.getUnitCostNT());
                sBo.setUom(mBo.getUOM());
                sBo.setYrkJs(mBo.getInQnttyItem());
                sBo.setYrkSl(mBo.getInQnttypiece());
                sBo.setPkSl(mBo.getAmountFIn1());
                sBo.setPkJs(mBo.getAmountrmb());
                sBo.setPkSl1(mBo.getAmountrmbnt());
                sBo.setPkJs1(mBo.getATRAmount());
                sBo.setImpnoticmid(mBo.getImpnoticmid()); // 注意是 ImpNoticMid，不是 PdtId

                // 主表字段
                sBo.setWarehscode(warehousesBo.getWareHscode());
                sBo.setWarelocno(warehousesBo.getWareLocNo());
                sBo.setWareloc(warehousesBo.getWareLoc());
                sBo.setYsFlag(warehousesBo.getYsFlag());
                sBo.setYsDate(warehousesBo.getRecieveDate());
                sBo.setInvoiceno(warehousesBo.getPurchaseNo());
                sBo.setImpnoticsid(warehousesBo.getExpNoticsId()); // 补充
                sBo.setDeptid(warehousesBo.getDeptId());
                sBo.setCurrencycode(warehousesBo.getCurrencyCode());
                sBo.setExchrate(warehousesBo.getExchangRt());
                sBo.setTradetype(warehousesBo.getObjectno());
                sBo.setRkdate(warehousesBo.getSysdate());
            }

            iHhywCheckinStockService.insertBatch(checkinStockBos);
        }

        // ========= 附件 =========
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(warehousesBo.getWareHsId());
                obj.setObjno(String.valueOf(warehousesBo.getWareHsNo()));
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        return warehousesBo;

    }

    /**
     * 修改仓库业务主
     *
     * @param bo 仓库业务主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywWarehousesBo bo) {
        HhywWarehouses update = MapstructUtils.convert(bo, HhywWarehouses.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywWarehouses entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除仓库业务主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HhywWarehousesBos
     * @return
     */
    @Override
    public boolean insertBatch(List<HhywWarehousesBo> HhywWarehousesBos) {
        List<HhywWarehouses> HhywWarehousess = BeanUtil.copyToList(HhywWarehousesBos, HhywWarehouses.class);
        return baseMapper.saveBatchCom(HhywWarehousess);
    }

    @Override
    public TableDataInfo<HhywWarehousesVo> getImpcontractsList(int userid, HhywWarehousesBo bo, PageQuery pageQuery) {
        //1：入库；2：出库
        Long WareHsType = bo.getWareHsType();
        //判断WareHsType是否为空或者不存在
        if (WareHsType == null || WareHsType < 1 || WareHsType > 2) {
            throw new ServiceException("单据类型不存在");
        }
        String objectno = "";
        if (WareHsType == 1) {
            objectno = HhywConstant.PM07;
        } else if (WareHsType == 2) {
            objectno = HhywConstant.PM08;
        }

        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "hhyw_warehouses.employeeid", "hhyw_warehouses.empid");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String field = "";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<HhywWarehouses> impcontractsLambdaQueryWrapper = buildQueryWrapper(bo);

        LoginUser loginUser = LoginHelper.getLoginUser();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        } else {
//            sd01 = StrUtil.format("(v_ie_invoices.EmployeeId = {} or v_ie_invoices.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());
            impcontractsLambdaQueryWrapper.eq(HhywWarehouses::getEmployeeId, loginUser.getEmployeeid());
        }

        if (StrUtil.isNotBlank(impcontractsLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
//            whereOr = StrUtil.replace(sd01, "IE_INVOICES", "v_ie_invoices");
        } else {
            //没有查询条件  一般情况下

//            whereOr = StrUtil.replace(StrUtil.format("{} AND {} AND {}", "UPPER ( hhyw_impcontracts.AUDITSTATU ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", StrUtil.trim(IniQuerySyntax1), sd01), "hhyw_impcontracts", "hhyw_impcontracts");
        }

        Page<HhywWarehousesVo> impcontractsVos = baseMapper.getImpcontractsList(field, whereOr, pageQuery.build(), impcontractsLambdaQueryWrapper);
        CommTools.clearStrBlank(impcontractsVos.getRecords());

//        IPage<HhywWarehousesVo> voPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        if (CollUtil.isEmpty(impcontractsVos.getRecords())) {
            return TableDataInfo.build();
        }
        return TableDataInfo.build(impcontractsVos);
    }

    @Override
    public HhywWarehousesVo selectDetail(Long wareHsId) {
        String tenantId = LoginHelper.getLoginUser().getTenantId();
        return baseMapper.selectDetail(wareHsId, tenantId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public HhywWarehousesBo addin(JSONObject param, boolean b) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 1. 处理主表数据及单据号重复校验
        HhywWarehousesBo warehousesBo = BeanUtil.toBean(param.get("Warehouses"), HhywWarehousesBo.class);
        if (StrUtil.isNotBlank(warehousesBo.getWareHsNo() + "")) {
            LambdaQueryWrapper<HhywWarehouses> lqwCheck = Wrappers.lambdaQuery(HhywWarehouses.class);
            lqwCheck.eq(HhywWarehouses::getWareHsNo, warehousesBo.getWareHsNo());
            long count = Db.count(lqwCheck);
            if (count >= 1) {
                throw new ServiceException("数据库存在重复单据号");
            }
        }

        // 超级管理员默认员工ID设置
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        warehousesBo.setEmpid(loginUser.getEmployeeid());
        Date sysdate = DateUtil.date();
        warehousesBo.setSysdate(sysdate);
        String wareHsType = warehousesBo.getWareHsType() + "";
        if (StrUtil.equals(wareHsType, "1")) {
            Object nextObjid = commFuncServiceImpl.getNextObjid("SquWareIn");
            //nextObjid转成Long类型
            warehousesBo.setWareHsNo(convertToLong(nextObjid));
        } else if (StrUtil.equals(wareHsType, "2")) {
            Object nextObjid = commFuncServiceImpl.getNextObjid("SquWareOut");
            warehousesBo.setWareHsNo(convertToLong(nextObjid));
        }



        // 2. 处理商品明细（Warehousem）
        JSONObject warehousemJson = param.getJSONObject("Warehousem");
        List<HhywWarehousemBo> warehousemBos = BeanUtil.copyToList(
            warehousemJson.getJSONArray("insertRecords"),
            HhywWarehousemBo.class
        );
        if (StrUtil.equals(wareHsType, "1")) {//入库
            // =========  入库数量校验逻辑 BEGIN =========
            for (HhywWarehousemBo item : warehousemBos) {
                // 校验商品关联的到单明细ID是否存在
                if (item.getImpnoticmid()== null) {
                    throw new ServiceException("商品 [" + item.getPdtNamec() + "] 缺少到单明细ID，无法判断可入库数量");
                }

                //  查询到单明细的“到单数量”
                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(item.getImpnoticmid());
                if (impnoticm == null) {
                    throw new ServiceException("未找到商品 [" + item.getPdtNamec() + "] 对应的到单明细记录");
                }
                BigDecimal ddSl = impnoticm.getQuantity() != null ? impnoticm.getQuantity() : BigDecimal.ZERO;

                //  查询该商品历史累计入库数量（所有入库单）
                BigDecimal hisInQty = hhywWarehousemMapper.sumHistoryInQtyByImpNoticMid(item.getImpnoticmid());
                if (hisInQty == null) {
                    hisInQty = BigDecimal.ZERO;
                }

                // 计算剩余可入库数量
                BigDecimal remainQty = ddSl.subtract(hisInQty);
                if (remainQty.compareTo(BigDecimal.ZERO) < 0) {
                    remainQty = BigDecimal.ZERO;
                }

                //  校验当前入库数量是否超限
                BigDecimal currentInQty = item.getRecQnttyPiece() != null ? item.getRecQnttyPiece() : BigDecimal.ZERO;
                if (currentInQty.compareTo(remainQty) > 0) {
                    throw new ServiceException(StrUtil.format(
                        "商品 [{}] 入库数量超限：本次入库 [{}] 超过剩余可入库数量 [{}] (到单总量={}，历史已入库={})",
                        item.getPdtNamec(),
                        currentInQty.stripTrailingZeros().toPlainString(),
                        remainQty.stripTrailingZeros().toPlainString(),
                        ddSl.stripTrailingZeros().toPlainString(),
                        hisInQty.stripTrailingZeros().toPlainString()
                    ));
                }
            }

            // ========= 🔍 入库数量校验逻辑 END =========


//            this.insertByBo(warehousesBo);
            Long mainId = Long.valueOf(warehousesBo.getWareHsId());

             if (CollUtil.isNotEmpty(warehousemBos)) {
            // 关联主表ID并批量保存
            warehousemBos.forEach(bo -> {
                bo.setWareHsId(Long.valueOf(mainId));
                bo.setWarehsno(warehousesBo.getWareHsNo());
                bo.setEmpid(loginUser.getEmployeeid());
                bo.setSysdate(sysdate);
                bo.setOriginalid(Long.valueOf(warehousesBo.getWareHsId()));
            });
                 for (HhywWarehousemBo bo : warehousemBos) {
                     iHhywWarehousemService.insertByBo(bo);
                 }
        }



            // ========= 回写可入库数量到进口到单明细 BEGIN =========
            Set<Long> impnoticmIdsToUpdate = warehousemBos.stream()
                .map(HhywWarehousemBo::getImpnoticmid)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            for (Long impnoticmid : impnoticmIdsToUpdate) {
                // 1. 查询到单明细
                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(impnoticmid);
                if (impnoticm == null) continue;

                // 2. 获取到单数量
                BigDecimal impQty = Convert.toBigDecimal(impnoticm.getQuantity(), BigDecimal.ZERO);

                // 3. 获取历史已入库数量
                BigDecimal hisInQty = hhywWarehousemMapper.sumHistoryInQtyByImpNoticMid(impnoticmid);
                if (hisInQty == null) hisInQty = BigDecimal.ZERO;

                // 4. 计算剩余可入库数量
                BigDecimal remainQty = impQty.subtract(hisInQty);
                if (remainQty.compareTo(BigDecimal.ZERO) < 0) {
                    remainQty = BigDecimal.ZERO;
                }

                // 5. 回写更新
                HhywImpnoticm updateObj = new HhywImpnoticm();
                updateObj.setImpnoticmid(impnoticmid);
                updateObj.setKrkSl(remainQty);
                hhywImpnoticmMapper.updateById(updateObj);
            }

            // =========  回写可入库数量 END =========
            // 3. 处理辅助表（CheckinStock）- 与商品明细一对一关联
            JSONObject checkinStockJson = param.getJSONObject("Warehousem");
            List<HhywCheckinStockBo> checkinStockBos = BeanUtil.copyToList(
                checkinStockJson.getJSONArray("insertRecords"),
                HhywCheckinStockBo.class
            );


            // 校验商品明细与辅助表数量是否一致
            if (CollUtil.isNotEmpty(warehousemBos) && CollUtil.isNotEmpty(checkinStockBos)) {
                if (warehousemBos.size() != checkinStockBos.size()) {
                    throw new ServiceException("商品明细与入库辅助表记录数量不一致，无法关联");
                }

                // 循环建立 warehsmid 关联关系（假设一一对应）
                for (int i = 0; i < checkinStockBos.size(); i++) {
                    HhywCheckinStockBo checkinStock = checkinStockBos.get(i);
                    HhywWarehousemBo warehousem = warehousemBos.get(i);

                    // 校验主键是否已生成
                    if (warehousem.getWareHsMId() == null) {
                        throw new ServiceException("商品明细主键 WareHsMId 不能为空，请确保商品明细已先保存");
                    }

                    // 设置关联字段
                    checkinStock.setWarehsid(Long.valueOf(mainId));                   // 主表ID
                    checkinStock.setWarehsmid(warehousem.getWareHsMId());             // 明细表主键
                    checkinStock.setEmpid(loginUser.getEmployeeid());                 // 制单人
                    checkinStock.setSysdate(sysdate);                                 // 系统时间
                    checkinStock.setWarehsno(warehousesBo.getWareHsNo());             // 单号
                    checkinStock.setOriginalid(warehousem.getWareHsMId());            // 原始明细ID
                    checkinStock.setOriginalsid(Long.valueOf(warehousesBo.getWareHsId())); // 原始主表ID

                    // 可选计算逻辑（结余数量/可预定数量等）
                    // BigDecimal srkSl = ObjectUtil.defaultIfNull(checkinStock.getSrkSl(), BigDecimal.ZERO);
                    // BigDecimal ckysSl = ObjectUtil.defaultIfNull(checkinStock.getCkysSl(), BigDecimal.ZERO);
                    // BigDecimal ckysSl1 = ObjectUtil.defaultIfNull(checkinStock.getCkysSl1(), BigDecimal.ZERO);
                    // BigDecimal amountps = ObjectUtil.defaultIfNull(checkinStock.getAmountps(), BigDecimal.ONE);
                    // BigDecimal jySl = srkSl.subtract(ckysSl);
                    // checkinStock.setJySl(jySl);
                    // BigDecimal jyJs = amountps.compareTo(BigDecimal.ZERO) > 0
                    //         ? jySl.divide(amountps, 2, RoundingMode.HALF_UP)
                    //         : BigDecimal.ZERO;
                    // checkinStock.setJyJs(jyJs);
                    // BigDecimal kydSl = jySl.subtract(ckysSl1);
                    // checkinStock.setKydSl(kydSl);
                    // BigDecimal kydJs = amountps.compareTo(BigDecimal.ZERO) > 0
                    //         ? kydSl.divide(amountps, 2, RoundingMode.HALF_UP)
                    //         : BigDecimal.ZERO;
                    // checkinStock.setKydJs(kydJs);
                }

                // 批量保存辅助表
                iHhywCheckinStockService.insertBatch(checkinStockBos);

            } else if (CollUtil.isNotEmpty(warehousemBos) != CollUtil.isNotEmpty(checkinStockBos)) {
                // 一方有数据另一方无数据时报错
                throw new ServiceException("商品明细与入库辅助表记录必须同时存在或同时为空");
            }

            //推送回写数据到进口到单
           // iHhywImpnoticsService.updateDetailOpenStatus(warehousesBo.getExpNoticsId(),"add",checkinStockBos);
        }

        // 4. 处理附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(
            param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"),
            IeFilesuploadBo.class
        );

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            ieFilesuploads.forEach(obj -> {
                obj.setDocentry(warehousesBo.getWareHsId());
                obj.setObjno(warehousesBo.getWareHsNo() + "");
            });
            ieFilesuploadService.addall(ieFilesuploads);
        }

        return warehousesBo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public HhywWarehouses addout(JSONObject param, boolean b) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 1. 处理主表数据及单据号重复校验
        HhywWarehouses warehouses = BeanUtil.toBean(param.get("Warehouses"), HhywWarehouses.class);
        if (StrUtil.isNotBlank(warehouses.getWareHsNo() + "")) {
            LambdaQueryWrapper<HhywWarehouses> lqwCheck = Wrappers.lambdaQuery(HhywWarehouses.class);
            lqwCheck.eq(HhywWarehouses::getWareHsNo, warehouses.getWareHsNo());
            long count = Db.count(lqwCheck);
            if (count >= 1) {
                throw new ServiceException("数据库存在重复单据号");
            }
        }

        // 超级管理员默认员工ID设置
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        warehouses.setEmpid(loginUser.getEmployeeid());
        Date sysdate = DateUtil.date();
        warehouses.setSysdate(sysdate);
        String wareHsType = warehouses.getWareHsType() + "";
        if (StrUtil.equals(wareHsType, "1")) {
            Object nextObjid = commFuncServiceImpl.getNextObjid("SquWareIn");
            //nextObjid转成Long类型
            warehouses.setWareHsNo(convertToLong(nextObjid));
        } else if (StrUtil.equals(wareHsType, "2")) {
            Object nextObjid = commFuncServiceImpl.getNextObjid("SquWareOut");
            warehouses.setWareHsNo(convertToLong(nextObjid));
        }
//        this.insertByBo(warehousesBo);

        baseMapper.insert(warehouses);
        Long mainId = Long.valueOf(warehouses.getWareHsId()); // 获取主表主键




        if (StrUtil.equals(wareHsType, "2")) {//入库
            // 3. 处理辅助表（CheckinStock）- 与商品明细一对一关联

            JSONObject warehousemJsonObj = param.getJSONObject("Warehousem");
            JSONObject checkoutDetailJson = param.getJSONObject("Warehousem");

            List<HhywWarehousemBo> warehousemBos = BeanUtil.copyToList(
                warehousemJsonObj.getJSONArray("insertRecords"),
                HhywWarehousemBo.class
            );

            List<HhywCheckoutDetailBo> checkoutDetailBos = BeanUtil.copyToList(
                checkoutDetailJson.getJSONArray("insertRecords"),
                HhywCheckoutDetailBo.class
            );

            if (warehousemBos.size() != checkoutDetailBos.size()) {
                throw new ServiceException("出库明细与出库辅助表记录数量不一致");
            }

            if (CollUtil.isNotEmpty(warehousemBos)) {
                // 关联主表ID并批量保存
                warehousemBos.forEach(bo -> {
                    bo.setWareHsId(mainId);
                    bo.setWarehsno(warehouses.getWareHsNo());
                    bo.setEmpid(loginUser.getEmployeeid());
                    bo.setSysdate(sysdate);
                });
                for (HhywWarehousemBo bo : warehousemBos) {
                    bo.setOriginalsid(bo.getOriginalsid());
                    bo.setOriginalid(bo.getOriginalid());
                    bo.setSotype(0L);
                    bo.setCurrencycode(warehouses.getCurrencyCode());
                    bo.setPdtno1(bo.getPdtno1());
                    bo.setCoNameC(warehouses.getCustname());

                    iHhywWarehousemService.insertByBo(bo); // insertByBo 方法内部使用 insert 会自动回写 WareHsMId
                }

                for (HhywWarehousemBo bo : warehousemBos) {
                    LambdaQueryWrapper<HhywWarehousem> query = Wrappers.lambdaQuery();
                    query.eq(HhywWarehousem::getWareHsId, mainId)
                        .eq(HhywWarehousem::getPdtId, bo.getPdtId())
                        .eq(HhywWarehousem::getOriginalid, bo.getOriginalid())
                        .orderByDesc(HhywWarehousem::getSysdate)  // 避免查到旧记录
                        .last("limit 1");
                    HhywWarehousem inserted = hhywWarehousemMapper.selectOne(query);
                    if (inserted != null && inserted.getWareHsMId() != null) {
                        bo.setWareHsMId(inserted.getWareHsMId());  //
                    } else {
                        throw new ServiceException("未获取到刚插入的出库明细主键，校验无法进行");
                    }
                }

            }
            List<HhywCheckoutDetailBo> checkoutDetails = new ArrayList<>();

            Set<Long> originalIds = warehousemBos.stream()
                .map(HhywWarehousemBo::getOriginalid)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            Map<Long, HhywWarehousem> originalMap = new HashMap<>();
            if (CollUtil.isNotEmpty(originalIds)) {
                List<HhywWarehousem> originalList = hhywWarehousemMapper.selectBatchIds(originalIds);
                originalMap = originalList.stream().collect(Collectors.toMap(HhywWarehousem::getWareHsMId, Function.identity()));
            }

            for (HhywWarehousemBo bo : warehousemBos) {
                Long originalMid = bo.getOriginalid();
                if (originalMid == null || !originalMap.containsKey(originalMid)) {
                    throw new ServiceException("商品 [" + bo.getPdtNamec() + "] 缺少 originalid，无法生成出库辅助表");
                }


                HhywWarehousem inItem = originalMap.get(originalMid);

                HhywCheckoutDetailBo detail = new HhywCheckoutDetailBo();
                detail.setWarehsidO(warehouses.getWareHsId());                  // 出库主表ID
                detail.setWarehsmidO(bo.getWareHsMId());                          // 出库明细ID
                detail.setYsFlag(warehouses.getYsFlag());
                detail.setYsDate(warehouses.getRecieveDate());
                detail.setFhFlag(warehouses.getFhFlag());
                detail.setFhDate(warehouses.getFhDate());
                detail.setWarelocno(warehouses.getWareLocNo());
                detail.setWareloc(warehouses.getWareLoc());
                detail.setCustno(warehouses.getCustNo());
                detail.setCustname(warehouses.getCustname());
                detail.setEmpid(warehouses.getEmpid());

                detail.setDeptid(warehouses.getDeptId());
                detail.setConamejc(warehouses.getConamejc());
                detail.setInvoiceno(warehouses.getPurchaseNo());
                detail.setTradetype(warehouses.getObjectno());
                detail.setCurrencycode(warehouses.getCurrencyCode());
                detail.setImpnoticsid(warehouses.getExpNoticsId());
                detail.setWarehsnoO(Long.valueOf(Convert.toInt(warehouses.getWareHsNo())));  // 出库单号
                detail.setWarehscode(String.valueOf(warehouses.getWareHsType()));              // 出库类型

                detail.setWarehsidI(inItem.getWareHsId());// 入库主表ID
                detail.setOriginalid(inItem.getWareHsId());// 入库主表IDoriginalid
                detail.setOriginalsid(inItem.getWareHsMId());
                detail.setWarehscode1(inItem.getWarehscode());
                detail.setInvoiceno(inItem.getInvoiceno());
                detail.setObjectno(inItem.getObjectno());
                detail.setOrdermid(inItem.getOrdermid());
                detail.setImpordersid(inItem.getImpordersid());
                detail.setOrderno(inItem.getOrderno());
                detail.setPdtid(bo.getPdtId());
                detail.setPdtno1(bo.getPdtno1());
                detail.setPdtnamec(bo.getPdtNamec());
                detail.setPdtnamee(bo.getPdtnamee());
                detail.setSpec(bo.getSpec());
                detail.setLotno(bo.getLotNo());
                detail.setUom(bo.getUOM());
                detail.setUomrate(bo.getUomrate());
                detail.setCbj(bo.getUnitCost());
                detail.setBhscbj(bo.getUnitCostNT());
                detail.setHsdj(bo.getHsdj());
                detail.setBhsdj(bo.getBhsdj());
                detail.setAtr(bo.getATRAmount());
                detail.setAmount(bo.getTransferamountout());
                detail.setAmountps(bo.getAmountps());
                detail.setYckSl(bo.getOutQnttyPiece1());
                detail.setYckJs(bo.getOutQnttyItem1());
                detail.setSckSl(bo.getOutFQnttyPiece1());
                detail.setSckJs(bo.getOutFQnttyItem1());



                detail.setOrderno(inItem.getOrderno());

                detail.setImpnoticmid(inItem.getOrdermid());
                detail.setWarehsmidI(inItem.getWareHsMId());                     // 入库明细ID
                detail.setWarehsnoI(Long.valueOf(Convert.toInt(inItem.getWarehsno())));        // 入库单号

                detail.setEmpid(loginUser.getEmployeeid());
                detail.setSysdate(sysdate);

                checkoutDetails.add(detail);
            }
            if (CollUtil.isNotEmpty(checkoutDetails)) {
                iHhywCheckoutDetailService.insertBatch(checkoutDetails);
            }

            // 校验商品明细与辅助表记录的数量一致性

            if (CollUtil.isNotEmpty(warehousemBos) && CollUtil.isNotEmpty(checkoutDetailBos)) {
                for (int i = 0; i < warehousemBos.size(); i++) {
                    HhywWarehousemBo wm = warehousemBos.get(i);
                    HhywCheckoutDetailBo cd = checkoutDetailBos.get(i);
                    cd.setWarehsmidO(wm.getWareHsMId()); // 先补上
                }


                for (HhywCheckoutDetailBo checkoutDetail : checkoutDetailBos) {
                    Long warehsmid = checkoutDetail.getWarehsmidO();

                    checkoutDetail.setWarehsidI(warehouses.getWareHsId());
                    checkoutDetail.setWarehsmidI(warehsmid);
                    checkoutDetail.setWarehsnoI(warehouses.getWareHsNo1());
                    checkoutDetail.setEmpid(loginUser.getEmployeeid());
                    checkoutDetail.setSysdate(sysdate);

                    if (warehsmid == null) {
                        throw new ServiceException("出库辅助表缺少商品明细主键 warehsmid，无法关联");
                    }
                }

                for (HhywWarehousemBo item : warehousemBos) {
                    if (item.getOriginalid() == null) {
                        throw new ServiceException("商品 [" + item.getPdtNamec() + "] 缺少 originalid，无法校验出库数量");
                    }
                    HhywWarehousem inItem = hhywWarehousemMapper.selectById(item.getOriginalid());
                    if (inItem == null) {
                        throw new ServiceException("商品 [" + item.getPdtNamec() + "] 无法找到对应入库明细");
                    }
                    validateOutStockLimit(item, inItem);
                }

            } else if (CollUtil.isNotEmpty(warehousemBos) != CollUtil.isNotEmpty(checkoutDetailBos)) {
                // 处理一方有数据另一方无数据的异常情况
                throw new ServiceException("商品明细与出库辅助表记录必须同时存在或同时为空");
            }
            //推送回写数据到进口到单
//            iHhywImpnoticsService.updateDetailOpenStatus(warehousesBo.getExpNoticsId(),"add",checkinStockBos);
        }

        // 4. 处理附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(
            param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"),
            IeFilesuploadBo.class
        );

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            ieFilesuploads.forEach(obj -> {
                obj.setDocentry(mainId);
                obj.setObjno(warehouses.getWareHsNo() + "");
            });
            ieFilesuploadService.addall(ieFilesuploads);
        }

        return warehouses;
    }


    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int editin(JSONObject param) {
        HhywWarehousesBo warehousesBo = BeanUtil.toBean(param.get("Warehouses"), HhywWarehousesBo.class);
        // 验证审批状态是否可以进行编辑
        HhywWarehouses oldWarehouses = baseMapper.selectOne(
            new LambdaQueryWrapper<>(HhywWarehouses.class)
                .eq(HhywWarehouses::getWareHsId, warehousesBo.getWareHsId())
        );
        if (oldWarehouses == null) {
            throw new ServiceException("未找到对应的单据记录");
        }



        String wareHsType = warehousesBo.getWareHsType() + "";
        if (StrUtil.equals(wareHsType, "1")) {
// 获取所有商品明细（新增+更新）用于校验和辅助表处理
            JSONObject warehousemJson = param.getJSONObject("Warehousem");
            List<HhywWarehousemBo> allWarehousem = CollUtil.newArrayList();
            allWarehousem.addAll(BeanUtil.copyToList(warehousemJson.getJSONArray("insertRecords"), HhywWarehousemBo.class));
            allWarehousem.addAll(BeanUtil.copyToList(warehousemJson.getJSONArray("updateRecords"), HhywWarehousemBo.class));


// ========= 入库数量校验逻辑 BEGIN =========
            for (HhywWarehousemBo item : allWarehousem) {
                if (item.getImpnoticmid() == null) {
                    throw new ServiceException("商品 [" + item.getPdtNamec() + "] 缺少到单明细ID，无法判断可入库数量");
                }
                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(item.getImpnoticmid());
                if (impnoticm == null) {
                    throw new ServiceException("未找到商品 [" + item.getPdtNamec() + "] 对应的到单明细记录");
                }
                BigDecimal ddSl = impnoticm.getQuantity() != null ? impnoticm.getQuantity() : BigDecimal.ZERO;
                BigDecimal hisInQty = hhywWarehousemMapper.sumHistoryInQtyExcludeCurrent(
                    item.getImpnoticmid(),
                    warehousesBo.getWareHsId()   // 当前正在修改的入库单ID
                );
                if (hisInQty == null) {
                    hisInQty = BigDecimal.ZERO;
                }
                BigDecimal remainQty = ddSl.subtract(hisInQty);
                if (remainQty.compareTo(BigDecimal.ZERO) < 0) remainQty = BigDecimal.ZERO;
                BigDecimal currentInQty = item.getRecQnttyPiece() != null ? item.getRecQnttyPiece() : BigDecimal.ZERO;
                if (currentInQty.compareTo(remainQty) > 0) {
                    throw new ServiceException(StrUtil.format(
                        "商品 [{}] 入库数量超限：本次入库 [{}] 超过剩余可入库数量 [{}] (到单总量={}，历史已入库={})",
                        item.getPdtNamec(),
                        currentInQty.stripTrailingZeros().toPlainString(),
                        remainQty.stripTrailingZeros().toPlainString(),
                        ddSl.stripTrailingZeros().toPlainString(),
                        hisInQty.stripTrailingZeros().toPlainString()
                    ));
                }
            }
// ========= 入库数量校验逻辑 END =========




            // 再更新商品明细（确保顺序）
            iHhywWarehousemService.updateItemData(param, warehousesBo, oldWarehouses);

            // ========= 回写可入库数量到进口到单明细 BEGIN =========
            Set<Long> impnoticmIdsToUpdate = allWarehousem.stream()
                .map(HhywWarehousemBo::getImpnoticmid)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            for (Long impnoticmid : impnoticmIdsToUpdate) {
                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(impnoticmid);
                if (impnoticm == null) continue;

                BigDecimal impQty = Convert.toBigDecimal(impnoticm.getQuantity(), BigDecimal.ZERO);

                // 不要排除当前 WareHsId，因为商品已经是更新后的了
                BigDecimal hisInQty = hhywWarehousemMapper.sumHistoryInQtyByImpNoticMid(impnoticmid);

                if (hisInQty == null) hisInQty = BigDecimal.ZERO;

                BigDecimal remainQty = impQty.subtract(hisInQty);
                if (remainQty.compareTo(BigDecimal.ZERO) < 0) remainQty = BigDecimal.ZERO;

                HhywImpnoticm updateObj = new HhywImpnoticm();
                updateObj.setImpnoticmid(impnoticmid);
                updateObj.setKrkSl(remainQty);

                hhywImpnoticmMapper.updateById(updateObj);
            }

            // ========= 回写可入库数量 END =========
            // 处理CheckinStock辅助表数据（基于WareHsMId一对一关联）
            JSONObject checkinStockJson = param.getJSONObject("CheckinStock");
            if (checkinStockJson != null) {
                // 1. 处理新增的辅助表记录
                List<HhywCheckinStockBo> insertCheckinStocks = BeanUtil.copyToList(
                    checkinStockJson.getJSONArray("insertRecords"),
                    HhywCheckinStockBo.class
                );
                if (CollUtil.isNotEmpty(insertCheckinStocks)) {
                    // 校验数量一致性（新增商品明细与新增辅助表记录必须一一对应）
                    List<HhywWarehousemBo> insertWarehousem = BeanUtil.copyToList(
                        warehousemJson.getJSONArray("insertRecords"), HhywWarehousemBo.class
                    );
                    if (insertWarehousem.size() != insertCheckinStocks.size()) {
                        throw new ServiceException("新增商品明细与新增入库辅助表记录数量不一致");
                    }

                    // 按顺序关联（同索引位置的商品明细与辅助表记录一一对应）
                    for (int i = 0; i < insertCheckinStocks.size(); i++) {
                        HhywCheckinStockBo stock = insertCheckinStocks.get(i);
                        HhywWarehousemBo warehousem = insertWarehousem.get(i);

                        stock.setWarehsmid(warehousem.getWareHsMId());
                        stock.setPdtid(warehousem.getPdtId());
                        stock.setPdtno1(warehousem.getPdtno1());
                        stock.setLotno(warehousem.getLotNo());
                        stock.setOrderno(warehousem.getOrderno());
                        stock.setOrdermid(warehousem.getOrdermid());
                        stock.setUomrate(warehousem.getUomrate());
                        stock.setBhscbj(warehousem.getUnitCostNT());
                        stock.setUom(warehousem.getUOM());
                        stock.setYrkJs(warehousem.getInQnttyItem());
                        stock.setYrkSl(warehousem.getInQnttypiece());
//                        stock.setSrkJs(warehousem.getRecQnttyItem());
//                        stock.setSrkSl(warehousem.getRecQnttyPiece());
                        stock.setPkSl(warehousem.getAmountFIn1());
                        stock.setPkJs(warehousem.getAmountrmb());
                        stock.setPkSl1(warehousem.getAmountrmbnt());
                        stock.setPkJs1(warehousem.getATRAmount());
                        stock.setImpnoticmid(warehousem.getImpnoticmid());
                        stock.setOriginalid(warehousem.getWareHsMId());

                        // 主表字段
                        stock.setWarehsid(warehousesBo.getWareHsId());
                        stock.setWarehsno(warehousesBo.getWareHsNo());
                        stock.setWarehscode(warehousesBo.getWareHscode());
                        stock.setWarelocno(warehousesBo.getWareLocNo());
                        stock.setWareloc(warehousesBo.getWareLoc());
                        stock.setYsFlag(warehousesBo.getYsFlag());
                        stock.setYsDate(warehousesBo.getRecieveDate());
                        stock.setInvoiceno(warehousesBo.getPurchaseNo());
                        stock.setImpnoticsid(warehousesBo.getExpNoticsId());
                        stock.setDeptid(warehousesBo.getDeptId());
                        stock.setCurrencycode(warehousesBo.getCurrencyCode());
                        stock.setExchrate(warehousesBo.getExchangRt());
                        stock.setTradetype(warehousesBo.getObjectno());
                        stock.setRkdate(warehousesBo.getSysdate());
                        stock.setEmpid(warehousesBo.getEmpid());
                        stock.setOriginalsid(warehousesBo.getWareHsId());
                    }
                    iHhywCheckinStockService.insertBatch(insertCheckinStocks);
                    //推送回写数据到进口到单
//                    iHhywImpnoticsService.updateDetailOpenStatus(warehousesBo.getExpNoticsId(),"add",insertCheckinStocks);
                }

                // 2. 处理需要删除的辅助表记录
                List<HhywCheckinStockBo> deleteCheckinStocks = BeanUtil.copyToList(
                    checkinStockJson.getJSONArray("removeRecords"),
                    HhywCheckinStockBo.class
                );
                if (CollUtil.isNotEmpty(deleteCheckinStocks)) {
                    List<Long> deleteIds = deleteCheckinStocks.stream()
                        .map(HhywCheckinStockBo::getPkid)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                    iHhywCheckinStockService.deleteWithValidByIds(deleteIds, false);
                }

                // 3. 处理需要更新的辅助表记录
                List<HhywCheckinStockBo> updateCheckinStocks = BeanUtil.copyToList(
                    checkinStockJson.getJSONArray("updateRecords"),
                    HhywCheckinStockBo.class
                );
                if (CollUtil.isNotEmpty(updateCheckinStocks)) {
                    // 建立商品明细ID到商品明细的映射（用于校验）
                    Map<Long, HhywWarehousemBo> warehsmidMap = allWarehousem.stream()
                        .filter(bo -> bo.getWareHsMId() != null)
                        .collect(Collectors.toMap(HhywWarehousemBo::getWareHsMId, Function.identity()));

                    for (HhywCheckinStockBo stock : updateCheckinStocks) {
                        HhywWarehousemBo warehousem = warehsmidMap.get(stock.getWarehsmid());
                        if (warehousem == null) {
                            throw new ServiceException("找不到对应商品明细 warehsmid: " + stock.getWarehsmid());
                        }

                        // 补全商品明细字段
                        stock.setPdtid(warehousem.getPdtId());
                        stock.setPdtno1(warehousem.getPdtno1());
                        stock.setLotno(warehousem.getLotNo());
                        stock.setOrderno(warehousem.getOrderno());
                        stock.setOrdermid(warehousem.getOrdermid());
                        stock.setUomrate(warehousem.getUomrate());
                        stock.setBhscbj(warehousem.getUnitCostNT());
                        stock.setUom(warehousem.getUOM());
                        stock.setYrkJs(warehousem.getInQnttyItem());
                        stock.setYrkSl(warehousem.getInQnttypiece());
                        stock.setSrkJs(warehousem.getRecQnttyItem());
                        stock.setSrkSl(warehousem.getRecQnttyPiece());
                        stock.setPkSl(warehousem.getAmountFIn1());
                        stock.setPkJs(warehousem.getAmountrmb());
                        stock.setPkSl1(warehousem.getAmountrmbnt());
                        stock.setPkJs1(warehousem.getATRAmount());
                        stock.setImpnoticmid(warehousem.getImpnoticmid());
                        stock.setOriginalid(warehousem.getWareHsMId());

                        // 主表字段
                        stock.setWarehsid(warehousesBo.getWareHsId());
                        stock.setWarehsno(warehousesBo.getWareHsNo());
                        stock.setWarehscode(warehousesBo.getWareHscode());
                        stock.setWarelocno(warehousesBo.getWareLocNo());
                        stock.setWareloc(warehousesBo.getWareLoc());
                        stock.setYsFlag(warehousesBo.getYsFlag());
                        stock.setYsDate(warehousesBo.getRecieveDate());
                        stock.setInvoiceno(warehousesBo.getPurchaseNo());
                        stock.setImpnoticsid(warehousesBo.getExpNoticsId());
                        stock.setDeptid(warehousesBo.getDeptId());
                        stock.setCurrencycode(warehousesBo.getCurrencyCode());
                        stock.setExchrate(warehousesBo.getExchangRt());
                        stock.setTradetype(warehousesBo.getObjectno());
                        stock.setRkdate(warehousesBo.getSysdate());
                        stock.setEmpid(warehousesBo.getEmpid());
                        stock.setOriginalsid(warehousesBo.getWareHsId());

                    }
                    //将HhywCheckinStockBo转换成HhywCheckinStock
                    List<HhywCheckinStock> updateCheckinStocks1 = BeanUtil.copyToList(updateCheckinStocks, HhywCheckinStock.class);
                    iHhywCheckinStockService.updateBatchById(updateCheckinStocks1, 10);
                    //推送回写数据到进口到单
//                    iHhywImpnoticsService.updateDetailOpenStatus(warehousesBo.getExpNoticsId(),"update",updateCheckinStocks1);
                }
            }
        }


        // 4. 附件更新（IeFilesupload）
        JSONObject fileJson = param.getJSONObject("IeFilesupload");

        // 插入附件
        if (fileJson != null && fileJson.containsKey("insertRecords")) {
            JSONArray arr = fileJson.getJSONArray("insertRecords");
            List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(arr, IeFilesuploadBo.class);
            if (CollUtil.isNotEmpty(ieFilesuploads)) {
                CollUtil.map(ieFilesuploads, obj -> {
                    obj.setDocentry(warehousesBo.getWareHsId());
                    obj.setObjno(String.valueOf(warehousesBo.getWareHsNo()));
                    obj.setObjectno("SquWareIn");
                    return obj;
                }, false);
                ieFilesuploadService.addall(ieFilesuploads);
            }
        }

        // 删除附件
        if (fileJson != null && fileJson.containsKey("removeRecords")) {
            JSONArray delArr = fileJson.getJSONArray("removeRecords");
            List<IeFilesuploadBo> deleteList = BeanUtil.copyToList(delArr, IeFilesuploadBo.class);
            if (CollUtil.isNotEmpty(deleteList)) {
                ieFilesuploadService.delall(deleteList);
            }
        }

        // 更新主表数据
        HhywWarehouses warehouses = BeanUtil.toBean(warehousesBo, HhywWarehouses.class);

        this.update(warehouses);

        return 1;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int editout(JSONObject param) {
        HhywWarehousesBo warehousesBo = BeanUtil.toBean(param.get("Warehouses"), HhywWarehousesBo.class);

        // 1. 验证主表记录是否存在
        HhywWarehouses oldWarehouses = baseMapper.selectOne(
            new LambdaQueryWrapper<>(HhywWarehouses.class)
                .eq(HhywWarehouses::getWareHsId, warehousesBo.getWareHsId())
        );
        if (oldWarehouses == null) {
            throw new ServiceException("未找到对应的单据记录");
        }

        String wareHsType = warehousesBo.getWareHsType() + "";
        if (StrUtil.equals(wareHsType, "2")) { // 出库类型

            // ======================== 商品明细更新 BEGIN ========================
            iHhywWarehousemService.updateItemData(param, warehousesBo, oldWarehouses);

            // 获取所有商品明细（新增 + 更新）
            JSONObject warehousemJson = param.getJSONObject("Warehousem");
            List<HhywWarehousemBo> allWarehousem = CollUtil.newArrayList();
            allWarehousem.addAll(BeanUtil.copyToList(warehousemJson.getJSONArray("insertRecords"), HhywWarehousemBo.class));
            allWarehousem.addAll(BeanUtil.copyToList(warehousemJson.getJSONArray("updateRecords"), HhywWarehousemBo.class));

            for (HhywWarehousemBo bo : allWarehousem) {
                if (bo.getWareHsMId() == null && bo.getOriginalid() != null) {
                    LambdaQueryWrapper<HhywWarehousem> query = Wrappers.lambdaQuery();
                    query.eq(HhywWarehousem::getWareHsId, warehousesBo.getWareHsId())
                        .eq(HhywWarehousem::getPdtId, bo.getPdtId())
                        .eq(HhywWarehousem::getOriginalid, bo.getOriginalid())
                        .orderByDesc(HhywWarehousem::getSysdate)
                        .last("LIMIT 1");
                    HhywWarehousem inserted = hhywWarehousemMapper.selectOne(query);
                    if (inserted != null && inserted.getWareHsMId() != null) {
                        bo.setWareHsMId(inserted.getWareHsMId());
                    }
                }
            }
            // ======================== 出库数量校验 BEGIN ========================
            for (HhywWarehousemBo item : allWarehousem) {
                if (item.getOriginalid() == null) {
                    throw new ServiceException("商品 [" + item.getPdtNamec() + "] 缺少 originalid，无法判断可出库数量");
                }

                // 查询对应库存辅助记录（从 hhyw_checkin_stock 表中查）
                HhywCheckinStock checkinStock = hhywCheckinStockMapper.selectOne(
                    Wrappers.<HhywCheckinStock>lambdaQuery()
                        .eq(HhywCheckinStock::getOriginalid, item.getOriginalid())
                );
                HhywWarehousem inItem = hhywWarehousemMapper.selectById(item.getOriginalid());
                if (checkinStock == null) {
                    throw new ServiceException("商品 [" + item.getPdtNamec() + "] 对应的库存信息不存在，无法判断可出库数量");
                }

                validateOutStockLimit(item, inItem);

            }
            // ======================== 出库数量校验 END ========================

            // ======================== 出库辅助表全删全建 BEGIN ========================

// 1. 删除当前出库单下的所有 checkout_detail 记录
            hhywCheckoutDetailMapper.delete(
                Wrappers.<HhywCheckoutDetail>lambdaQuery()
                    .eq(HhywCheckoutDetail::getWarehsidO, warehousesBo.getWareHsId())
            );
// 构造映射原始入库记录
            Set<Long> originalIds = allWarehousem.stream()
                .map(HhywWarehousemBo::getOriginalid)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            Map<Long, HhywWarehousem> originalMap = new HashMap<>();
            if (CollUtil.isNotEmpty(originalIds)) {
                List<HhywWarehousem> originalList = hhywWarehousemMapper.selectBatchIds(originalIds);
                originalMap = originalList.stream()
                    .collect(Collectors.toMap(HhywWarehousem::getWareHsMId, Function.identity()));
            }

// 调用封装方法构造辅助表数据
            List<HhywCheckoutDetailBo> newDetails = buildCheckoutDetails(
                BeanUtil.toBean(warehousesBo, HhywWarehouses.class),
                allWarehousem,
                originalMap,
                LoginHelper.getLoginUser(),
                DateUtil.date()
            );

// 批量插入
            iHhywCheckoutDetailService.insertBatch(newDetails);
        }
            // ======================== 附件处理（与入库一致） ========================
        JSONObject fileJson = param.getJSONObject("IeFilesupload");

        if (fileJson != null && fileJson.containsKey("insertRecords")) {
            JSONArray arr = fileJson.getJSONArray("insertRecords");
            List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(arr, IeFilesuploadBo.class);
            if (CollUtil.isNotEmpty(ieFilesuploads)) {
                ieFilesuploads.forEach(obj -> {
                    obj.setDocentry(warehousesBo.getWareHsId());
                    obj.setObjno(String.valueOf(warehousesBo.getWareHsNo()));
                    obj.setObjectno("SquWareOut");
                });
                ieFilesuploadService.addall(ieFilesuploads);
            }
        }

        if (fileJson != null && fileJson.containsKey("removeRecords")) {
            JSONArray delArr = fileJson.getJSONArray("removeRecords");
            List<IeFilesuploadBo> deleteList = BeanUtil.copyToList(delArr, IeFilesuploadBo.class);
            if (CollUtil.isNotEmpty(deleteList)) {
                ieFilesuploadService.delall(deleteList);
            }
        }

        // ======================== 主表更新 ========================
        HhywWarehouses warehouses = BeanUtil.toBean(warehousesBo, HhywWarehouses.class);
        this.update(warehouses);

        return 1;
    }

    /**
     * 提交审批
     *
     * @param spf
     * @param userId
     * @return
     */
    @Override
    public boolean auditapply(spFileaudit spf, Long userId) {
        spf.setApplytype(1);
        spf.setAuditclass(1);
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
        HashMap<String, Object> adg = hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0) {
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag == 1 || flag == 2) {
            //更新ie_invoices表 直接更新ie_invoices表
            auditstatus = "Y2";

            LambdaUpdateWrapper<HhywWarehouses> upw = Wrappers.lambdaUpdate(HhywWarehouses.class);
            upw.eq(HhywWarehouses::getWareHsNo, spf.getObjno());
            upw.eq(HhywWarehouses::getWareHsId, spf.getObjid());
            upw.set(HhywWarehouses::getAuditStatus, auditstatus);
            return Db.update(upw);
        } else if (flag == 3 || flag == 4 || flag == 5) {
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)) {
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf, userId);

            LambdaUpdateWrapper<HhywWarehouses> upw = Wrappers.lambdaUpdate(HhywWarehouses.class);
            upw.eq(HhywWarehouses::getWareHsNo, spf.getObjno());
            upw.eq(HhywWarehouses::getWareHsId, spf.getObjid());
            upw.set(HhywWarehouses::getAuditStatus, auditstatus);
            return Db.update(upw);
        }

        return false;

    }

    @Override

    public boolean auditcancel(spFileaudit spf, Long userId) {
        HhywWarehousesVo impcontractsVo = baseMapper.selectVoOne(new LambdaQueryWrapper<HhywWarehouses>().eq(HhywWarehouses::getWareHsNo, spf.getObjno()));

        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(impcontractsVo.getAuditStatus(), "Y2")) {
            ieFileprocessService.undo(spf, userId);
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void removein(String[] wareHsIds, Long userId) {
        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<HhywWarehouses> lqw = Wrappers.lambdaQuery(HhywWarehouses.class);
        lqw.in(HhywWarehouses::getWareHsId, wareHsIds);
        List<HhywWarehouses> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                HhywWarehouses impcontracts = list.get(i);
                CommTools.clearStrBlankone(impcontracts);
                if (ObjectUtil.notEqual(impcontracts.getEmpid(), userId)) {//制单人
                    throw new ServiceException("不能删除他人的单据");
                }
                if (ObjectUtil.notEqual(impcontracts.getAuditStatus(), "D")) {
                    throw new ServiceException(impcontracts.getWareHsNo() + "该出口单证不可删除");
                }
            }
//   先删除前，回写 krk_sl（可入库数量）
            List<HhywWarehousemBo> allWarehousem = hhywWarehousemMapper.selectByWareHsIds(wareHsIds);
            Set<Long> impnoticmIdsToUpdate = allWarehousem.stream()
                .map(HhywWarehousemBo::getImpnoticmid)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            for (Long impnoticmid : impnoticmIdsToUpdate) {
                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(impnoticmid);
                if (impnoticm == null) continue;
                BigDecimal impQty = Convert.toBigDecimal(impnoticm.getQuantity(), BigDecimal.ZERO);

                //传入所有要删除的 wareHsIds
                List<Long> wareHsIdList = Arrays.stream(wareHsIds)
                    .map(Long::valueOf)
                    .collect(Collectors.toList());
                BigDecimal hisInQty = hhywWarehousemMapper.sumHistoryInQtyExcludeWareHsIds(impnoticmid, wareHsIdList);
                if (hisInQty == null) hisInQty = BigDecimal.ZERO;

                BigDecimal remainQty = impQty.subtract(hisInQty);
                if (remainQty.compareTo(BigDecimal.ZERO) < 0) remainQty = BigDecimal.ZERO;

                HhywImpnoticm updateObj = new HhywImpnoticm();
                updateObj.setImpnoticmid(impnoticmid);
                updateObj.setKrkSl(remainQty);
                hhywImpnoticmMapper.updateById(updateObj);
            }

        } else {
            throw new ServiceException("没有找到对应的单据");
        }

        // 删除验收辅助表
        iHhywCheckinStockService.removeallByWareHsIds(wareHsIds);

        // 删除商品明细表
        hhywWarehousemMapper.deleteBatchIds(Arrays.asList(wareHsIds));

        // 删除附件
        ieFilesuploadService.removeallByinvoiceNos(wareHsIds);

        // 回写到单订单
        for (String wareHsIdStr : wareHsIds) {
            Long wareHsId = Convert.toLong(wareHsIdStr);
            refreshImpNoticsRkFlagByWareHsId(wareHsId);
        }
        // 删除主表
        this.removeallByWareHsIds(wareHsIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void removeout(String[] wareHsIds, Long userId) {
        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<HhywWarehouses> lqw = Wrappers.lambdaQuery(HhywWarehouses.class);
        lqw.in(HhywWarehouses::getWareHsId, wareHsIds);
        List<HhywWarehouses> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                HhywWarehouses impcontracts = list.get(i);
                CommTools.clearStrBlankone(impcontracts);
                if (ObjectUtil.notEqual(impcontracts.getEmpid(), userId)) {//制单人
                    throw new ServiceException("不能删除他人的单据");
                }
                if (ObjectUtil.notEqual(impcontracts.getAuditStatus(), "D")) {
                    throw new ServiceException(impcontracts.getWareHsNo() + "该出口单证不可删除");
                }
            }


        } else {
            throw new ServiceException("没有找到对应的单据");
        }

        iHhywCheckoutDetailService.removeallByWareHsIds(wareHsIds);
        ieFilesuploadService.removeallByinvoiceNos(wareHsIds);
        this.removeallByWareHsIds(wareHsIds);
    }

    public int update(HhywWarehouses bo) {
        UpdateWrapper<HhywWarehouses> qw = new UpdateWrapper<>();
        qw.eq("WareHsId", bo.getWareHsId());
        return baseMapper.update(bo, qw);
    }

    @Override
    public int removeallByWareHsIds(String[] wareHsIds) {
        QueryWrapper<HhywWarehouses> qw = new QueryWrapper<>();
        qw.in("WareHsId", Convert.toList(wareHsIds));
        return baseMapper.delete(qw);
    }


    public static Long convertToLong(Object obj) {
        if (obj == null) {
            return null; // 或返回默认值 0L
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).longValue();
        }
        if (obj instanceof String) {
            try {
                return Long.parseLong((String) obj);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("字符串无法转换为 Long: " + obj);
            }
        }
        // 其他可能的类型（如 Short、BigInteger 等）
        if (obj instanceof Short) {
            return ((Short) obj).longValue();
        }
        if (obj instanceof BigInteger) {
            return ((BigInteger) obj).longValue();
        }
        throw new ClassCastException("不支持的类型转换: " + obj.getClass().getName());
    }

    /**
     * 出库单申请审批前校验方法
     * 根据进口发票号进行两个层面的校验：
     * 1. 总数比较：进口发票号下所有入库单应入数量累计 <= 对应进口到单商品合计数量
     * 2. 商品明细比较：按商品ID分组，入库单明细数量累计 <= 对应进口到单明细数量
     *
     * @param warehsId 入库单ID
     */
    @Override
    public void checkoutQforApproval(Integer warehsId) {
        if (warehsId == null) {
            throw new ServiceException("出库单ID不能为空");
        }

        // 1. 获取出库单信息
        HhywWarehousesVo warehouse = this.queryById(warehsId.longValue());
        if (warehouse == null) {
            throw new ServiceException("出库单不存在");
        }

        String purchaseNo = warehouse.getPurchaseNo();
        if (StrUtil.isBlank(purchaseNo)) {
            return; // 没有进口发票号，无需验证
        }

        // 2. 根据进口发票号查询所有出库单，并统计实出数量总和Q1
        QueryWrapper<HhywWarehouses> outWarehouseWrapper = new QueryWrapper<>();
        outWarehouseWrapper.eq("PurchaseNo", purchaseNo)
            .eq("WareHsType", 2); // 出库单
        List<HhywWarehouses> allOutWarehousesByInvoice = baseMapper.selectList(outWarehouseWrapper);

        if (CollUtil.isEmpty(allOutWarehousesByInvoice)) {
            return;
        }

        // 计算Q1：进口发票号下所有出库单的实出数量总和
        BigDecimal Q1 = allOutWarehousesByInvoice.stream()
            .map(wh -> wh.getRecqnttypiece() == null ? BigDecimal.ZERO : wh.getRecqnttypiece())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 3. 根据进口发票号查询对应的入库单，统计实入数量总和Q2
        QueryWrapper<HhywWarehouses> inWarehouseWrapper = new QueryWrapper<>();
        inWarehouseWrapper.eq("PurchaseNo", purchaseNo)
            .eq("WareHsType", 1); // 入库单
        List<HhywWarehouses> allInWarehousesByInvoice = baseMapper.selectList(inWarehouseWrapper);

        if (CollUtil.isEmpty(allInWarehousesByInvoice)) {
            throw new ServiceException("未找到进口发票号[" + purchaseNo + "]对应的入库单");
        }

        // 计算Q2：进口发票号下所有入库单的实入数量总和
        BigDecimal Q2 = allInWarehousesByInvoice.stream()
            .map(wh -> wh.getRecqnttypiece() == null ? BigDecimal.ZERO : wh.getRecqnttypiece())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 4. 校验1：总数比较 Q1 <= Q2
        if (Q1.compareTo(Q2) > 0) {
            throw new ServiceException(StrUtil.format(
                "进口发票号[{}]的出库单实出数量总和[{}]超过对应入库单实入数量总和[{}]",
                purchaseNo,
                Q1.stripTrailingZeros().toPlainString(),
                Q2.stripTrailingZeros().toPlainString()
            ));
        }

        // 5. 获取当前出库单的商品明细进行逐项校验
        QueryWrapper<HhywWarehousem> currentOutWrapper = new QueryWrapper<>();
        currentOutWrapper.eq("WareHsId", warehsId);
        List<HhywWarehousem> currentOutDetailList = hhywWarehousemMapper.selectList(currentOutWrapper);

        if (CollUtil.isEmpty(currentOutDetailList)) {
            return; // 没有商品明细，只进行总数比较
        }

        // 6. 对每个商品明细进行校验
        for (HhywWarehousem currentOutDetail : currentOutDetailList) {
            if (currentOutDetail.getOriginalid() == null) {
                continue; // 没有关联的入库单明细ID，跳过
            }

            // 通过originalid获取对应的入库单明细
            HhywWarehousem inDetail = hhywWarehousemMapper.selectById(currentOutDetail.getOriginalid());
            if (inDetail == null) {
                throw new ServiceException(StrUtil.format(
                    "出库单明细[{}]关联的入库单明细[{}]不存在",
                    currentOutDetail.getWareHsMId(), currentOutDetail.getOriginalid()
                ));
            }

            // 7. 统计同一入库单明细的所有出库应出数量（排除当前记录）
            QueryWrapper<HhywWarehousem> outDetailWrapper = new QueryWrapper<>();
            outDetailWrapper.eq("originalid", currentOutDetail.getOriginalid())
                .ne("WareHsMId", currentOutDetail.getWareHsMId());
            List<HhywWarehousem> otherOutDetailList = hhywWarehousemMapper.selectList(outDetailWrapper);

            BigDecimal M0 = otherOutDetailList.stream()
                .map(item -> item.getOutQnttyPiece1() == null ? BigDecimal.ZERO : item.getOutQnttyPiece1())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            // M1 = M0 + 当前记录的应出数量
            BigDecimal currentOutQty = currentOutDetail.getOutQnttyPiece1() == null ? BigDecimal.ZERO : currentOutDetail.getOutQnttyPiece1();
            BigDecimal M1 = M0.add(currentOutQty);

            // M2 = 入库单明细的应入数量
            BigDecimal M2 = inDetail.getInQnttypiece() == null ? BigDecimal.ZERO : inDetail.getInQnttypiece();

            // 8. 校验2：商品明细比较 M1 <= M2
            if (M1.compareTo(M2) > 0) {
                String pdtName = currentOutDetail.getPdtNamec();
                if (StrUtil.isBlank(pdtName)) {
                    pdtName = "商品ID-" + currentOutDetail.getPdtId();
                }

                throw new ServiceException(StrUtil.format(
                    "进口发票号[{}]下商品[{}]的出库单明细应出数量总和[{}]超过对应入库单明细应入数量[{}]",
                    purchaseNo, pdtName,
                    M1.stripTrailingZeros().toPlainString(),
                    M2.stripTrailingZeros().toPlainString()
                ));
            }
        }
    }

    /**
     * 入库单申请审批前校验方法
     * 根据进口发票号进行两个层面的校验：
     * 1. 总数比较：进口发票号下所有入库单应入数量累计 <= 对应进口到单商品合计数量
     * 2. 商品明细比较：按商品ID分组，入库单明细数量累计 <= 对应进口到单明细数量
     *
     * @param warehsId 入库单ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void checkinQforApproval(Integer warehsId) {
        if (warehsId == null) {
            throw new ServiceException("入库单ID不能为空");
        }

        // 1. 获取入库单信息
        HhywWarehousesVo warehouse = this.queryById(warehsId.longValue());
        if (warehouse == null) {
            throw new ServiceException("入库单不存在");
        }

        String purchaseNo = warehouse.getPurchaseNo();
        if (StrUtil.isBlank(purchaseNo)) {
            return; // 没有进口发票号，无需验证
        }

        // 2. 根据进口发票号查询所有入库单，并统计应入数量总和Q1
        QueryWrapper<HhywWarehouses> warehouseWrapper = new QueryWrapper<>();
        warehouseWrapper.eq("PurchaseNo", purchaseNo).eq("WareHsType", 1); // 入库单;
        List<HhywWarehouses> allWarehousesByInvoice = baseMapper.selectList(warehouseWrapper);

        if (CollUtil.isEmpty(allWarehousesByInvoice)) {
            return;
        }

        // 计算Q1：进口发票号下所有入库单的应入数量总和
        BigDecimal Q1 = allWarehousesByInvoice.stream()
            .map(wh -> wh.getInqnttypiece() == null ? BigDecimal.ZERO : wh.getInqnttypiece())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 3. 根据进口发票号查询对应的进口到单，统计商品合计数量Q2
        QueryWrapper<HhywImpnotics> impnoticsWrapper = new QueryWrapper<>();
        impnoticsWrapper.eq("ImpNoticNo", purchaseNo);  // 假设进口到单表中有进口发票号字段
        List<HhywImpnotics> impnoticsList = hhywImpnoticsMapper.selectList(impnoticsWrapper);

        if (CollUtil.isEmpty(impnoticsList)) {
            throw new ServiceException("未找到进口发票号[" + purchaseNo + "]对应的进口到单");
        }

        // 计算Q2：进口到单的商品合计数量总和
        BigDecimal Q2 = impnoticsList.stream()
            .map(imp -> imp.getQuantity() == null ? BigDecimal.ZERO : imp.getQuantity())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 4. 校验1：总数比较 Q1 <= Q2
        if (Q1.compareTo(Q2) > 0) {
            throw new ServiceException(StrUtil.format(
                "进口发票号[{}]的入库单应入数量总和[{}]超过对应进口到单商品合计数量[{}]",
                purchaseNo,
                Q1.stripTrailingZeros().toPlainString(),
                Q2.stripTrailingZeros().toPlainString()
            ));
        }

        // 5. 获取所有相关入库单的商品明细
        List<Long> warehouseIds = allWarehousesByInvoice.stream()
            .map(HhywWarehouses::getWareHsId)
            .collect(Collectors.toList());

        QueryWrapper<HhywWarehousem> warehousemWrapper = new QueryWrapper<>();
        warehousemWrapper.in("WareHsId", warehouseIds);
        List<HhywWarehousem> allWarehousemList = hhywWarehousemMapper.selectList(warehousemWrapper);

        if (CollUtil.isEmpty(allWarehousemList)) {
            return; // 没有商品明细，只进行总数比较
        }

        // 6. 按商品ID分组统计入库单明细数量，得到M1
        Map<Long, BigDecimal> M1 = allWarehousemList.stream()
            .filter(item -> item.getPdtId() != null)
            .collect(Collectors.groupingBy(
                HhywWarehousem::getPdtId,
                Collectors.reducing(
                    BigDecimal.ZERO,
                    item -> item.getInQnttypiece() == null ? BigDecimal.ZERO : item.getInQnttypiece(),
                    BigDecimal::add
                )
            ));

        // 7. 获取对应的进口到单商品明细
        List<Long> impnoticsIds = impnoticsList.stream()
            .map(HhywImpnotics::getImpNoticsId)
            .collect(Collectors.toList());

        QueryWrapper<HhywImpnoticm> impnoticmWrapper = new QueryWrapper<>();
        impnoticmWrapper.in("ImpNoticsId", impnoticsIds);
        List<HhywImpnoticm> impnoticmList = hhywImpnoticmMapper.selectList(impnoticmWrapper);

        // 8. 按商品ID分组统计进口到单明细数量，得到M2
        Map<Long, BigDecimal> M2 = impnoticmList.stream()
            .filter(item -> StrUtil.isNotBlank(item.getPdtid()))
            .collect(Collectors.groupingBy(
                item -> Long.valueOf(item.getPdtid()),
                Collectors.reducing(
                    BigDecimal.ZERO,
                    item -> item.getQuantity() == null ? BigDecimal.ZERO : item.getQuantity(),
                    BigDecimal::add
                )
            ));

        // 9. 校验2：商品明细比较，M1中每个商品ID的值必须 <= M2中对应商品ID的值
        for (Map.Entry<Long, BigDecimal> entry : M1.entrySet()) {
            Long pdtId = entry.getKey();
            BigDecimal warehouseQty = entry.getValue();

            BigDecimal impnoticsQty = M2.get(pdtId);
            if (impnoticsQty == null) {
                throw new ServiceException(StrUtil.format(
                    "进口发票号[{}]下商品ID[{}]在进口到单中未找到对应的商品明细",
                    purchaseNo, pdtId
                ));
            }

            if (warehouseQty.compareTo(impnoticsQty) > 0) {
                // 获取商品名称用于错误提示
                String pdtName = allWarehousemList.stream()
                    .filter(item -> pdtId.equals(item.getPdtId()))
                    .map(HhywWarehousem::getPdtNamec)
                    .filter(StrUtil::isNotBlank)
                    .findFirst()
                    .orElse("商品ID-" + pdtId);

                throw new ServiceException(StrUtil.format(
                    "进口发票号[{}]下商品[{}]的入库单明细应入数量总和[{}]超过对应进口到单商品明细数量总和[{}]",
                    purchaseNo, pdtName,
                    warehouseQty.stripTrailingZeros().toPlainString(),
                    impnoticsQty.stripTrailingZeros().toPlainString()
                ));
            }
        }
    }

    /**
     * 该方法用于入库单验收时的数量校验
     * @param warehsId 入库单ID
     */
    @Override
    public void  checkinQforAcceptance(Long warehsId, Map<Long, BigDecimal> updateMap, Map<Long, BigDecimal> updateItemMap) {
             if (warehsId == null) {
                throw new ServiceException("入库单ID不能为空");
            }

            // 1. 获取当前入库单信息
            HhywWarehousesVo currentWarehouse = this.queryById(warehsId.longValue());
            if (currentWarehouse == null) {
                throw new ServiceException("入库单不存在");
            }

            // 2. 查询该入库单的所有商品明细
            List<HhywWarehousem> warehousemList = hhywWarehousemMapper.selectList(
                Wrappers.<HhywWarehousem>query().eq("WareHsId", warehsId)
            );

            if (CollUtil.isEmpty(warehousemList)) return;

            for (HhywWarehousem m : warehousemList) {
                Long warehsmid = m.getWareHsMId();
                String pdtName = StrUtil.blankToDefault(m.getPdtNamec(), "未知商品");
                BigDecimal thisQty = updateMap.getOrDefault(warehsmid, BigDecimal.ZERO);
                BigDecimal thisItem = updateItemMap.getOrDefault(warehsmid, BigDecimal.ZERO);

                // === 核心逻辑：校验当前实入是否超过应入 ===
                BigDecimal inQty = Optional.ofNullable(m.getInQnttypiece()).orElse(BigDecimal.ZERO); // 应入数量
                BigDecimal inItem = Optional.ofNullable(m.getInQnttyItem()).orElse(BigDecimal.ZERO); // 应入件数
                BigDecimal realQty = thisQty;
                BigDecimal realItem = thisItem;

                if (realQty.compareTo(inQty) > 0) {
                    throw new ServiceException(StrUtil.format(
                        "商品 [{}] 的实入数量超出应入限制，应入 [{}]，实入 [{}]",
                        pdtName,
                        inQty.stripTrailingZeros().toPlainString(),
                        realQty.stripTrailingZeros().toPlainString()
                    ));
                }

                if (realItem.compareTo(inItem) > 0) {
                    throw new ServiceException(StrUtil.format(
                        "商品 [{}] 的实入件数超出应入限制，应入 [{}]，实入 [{}]",
                        pdtName,
                        inItem.stripTrailingZeros().toPlainString(),
                        realItem.stripTrailingZeros().toPlainString()
                    ));
                }

                // === 辅助表校验 ===
                HhywCheckinStock stock = hhywCheckinStockMapper.selectOne(
                    Wrappers.<HhywCheckinStock>query().eq("WareHsMId", warehsmid)
                );
                if (stock == null) {
                    throw new ServiceException("未找到商品[" + pdtName + "]对应的库存记录");
                }

                BigDecimal alreadyQty = Optional.ofNullable(stock.getCkysSl()).orElse(BigDecimal.ZERO);   // 累计验收数量
                BigDecimal alreadyItem = Optional.ofNullable(stock.getCkysSl1()).orElse(BigDecimal.ZERO); // 累计验收件数
                BigDecimal limitQty = Optional.ofNullable(stock.getYrkSl()).orElse(BigDecimal.ZERO);       // 应入库数量
                BigDecimal limitItem = Optional.ofNullable(stock.getYrkJs()).orElse(BigDecimal.ZERO);      // 应入库件数

                if (alreadyQty.add(realQty).compareTo(limitQty) > 0) {
                    throw new ServiceException(StrUtil.format(
                        "商品 [{}] 本次验收数量超限：应入 [{}]，已验 [{}]，本次 [{}]",
                        pdtName,
                        limitQty.stripTrailingZeros().toPlainString(),
                        alreadyQty.stripTrailingZeros().toPlainString(),
                        realQty.stripTrailingZeros().toPlainString()
                    ));
                }

                if (alreadyItem.add(realItem).compareTo(limitItem) > 0) {
                    throw new ServiceException(StrUtil.format(
                        "商品 [{}] 本次验收件数超限：应入 [{}]，已验 [{}]，本次 [{}]",
                        pdtName,
                        limitItem.stripTrailingZeros().toPlainString(),
                        alreadyItem.stripTrailingZeros().toPlainString(),
                        realItem.stripTrailingZeros().toPlainString()
                    ));
                }


            }
        }



    /**
     * 查询库存账查询信息列表
     */
    @Override
    public TableDataInfo<HhywWarehouseInventoryVo> getInventoryList(HhywWarehouseInventoryBo bo, PageQuery pageQuery) {

        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void checkAndSave(JSONObject param) {
        // 1. 主表对象
        HhywWarehousesBo warehousesBo = BeanUtil.toBean(param.get("Warehouses"), HhywWarehousesBo.class);

        // 2. 子表对象（验收更新记录）
        JSONObject warehousemJson = param.getJSONObject("Warehousem");
        List<HhywWarehousemBo> updateRecords = BeanUtil.copyToList(
            warehousemJson.getJSONArray("updateRecords"),
            HhywWarehousemBo.class
        );

        // 3. 构建验收数量 map
        Map<Long, BigDecimal> updateMap = updateRecords.stream()
            .collect(Collectors.toMap(
                HhywWarehousemBo::getWareHsMId,
                bo -> Convert.toBigDecimal(bo.getRecQnttyPiece(), BigDecimal.ZERO)
            ));
        Map<Long, BigDecimal> updateItemMap = updateRecords.stream()
            .collect(Collectors.toMap(
                HhywWarehousemBo::getWareHsMId,
                bo -> Convert.toBigDecimal(bo.getRecQnttyItem(), BigDecimal.ZERO)
            ));

        // 4. 验收校验
        if (warehousesBo != null && warehousesBo.getWareHsId() != null) {
            this.checkinQforAcceptance(Long.valueOf(warehousesBo.getWareHsId()), updateMap, updateItemMap);
        }

        // 5. 保存主表
        HhywWarehouses entity = BeanUtil.toBean(warehousesBo, HhywWarehouses.class);
        this.updateById(entity); // 或者 insert/update 判断是否有 ID
        if (warehousesBo != null && warehousesBo.getWareHsId() != null) {
            LambdaUpdateWrapper<HhywWarehouses> updateMainWrapper = Wrappers.<HhywWarehouses>lambdaUpdate()
                .eq(HhywWarehouses::getWareHsId, warehousesBo.getWareHsId())
                .set(HhywWarehouses::getYsFlag, 1)
                .set(HhywWarehouses::getRecieveDate, new Date())
                .set(HhywWarehouses::getIndate, new Date());


            baseMapper.update(null, updateMainWrapper);
        }

        // 6. 保存子表
        for (HhywWarehousemBo bo : updateRecords) {
            HhywWarehousem entityM = new HhywWarehousem();
            BeanUtil.copyProperties(bo, entityM, CopyOptions.create().ignoreNullValue());


            if (bo.getWareHsMId() != null) {
                HhywCheckinStock stockUpdate = new HhywCheckinStock();
                    stockUpdate.setWarehsmid( bo.getWareHsMId());
                    stockUpdate.setPdtid( bo.getPdtId());
                    stockUpdate.setPdtno1(bo.getPdtno1());
                    stockUpdate.setLotno( bo.getLotNo());
                    stockUpdate.setOrderno( bo.getOrderno());
                    stockUpdate.setOrdermid( bo.getOrdermid());
                    stockUpdate.setUomrate( bo.getUomrate());
                    stockUpdate.setBhscbj( bo.getUnitCostNT());
                    stockUpdate.setUom(bo.getUOM());
                    stockUpdate.setYrkJs( bo.getInQnttyItem());
                    stockUpdate.setYrkSl( bo.getInQnttypiece());
//                    stockUpdate.setSrkJs( bo.getRecQnttyItem());;
//                    stockUpdate.setSrkSl( bo.getRecQnttyPiece());
                    stockUpdate.setPkSl( bo.getAmountFIn1());
                    stockUpdate.setPkJs( bo.getAmountrmb());
                    stockUpdate.setPkSl1( bo.getAmountrmbnt());
                    stockUpdate.setPkJs1( bo.getATRAmount());
                    stockUpdate.setImpnoticmid(bo.getImpnoticmid());
                    stockUpdate.setOriginalid( bo.getWareHsMId());

                stockUpdate.setWarehsid(warehousesBo.getWareHsId());
                stockUpdate.setWarehsno(warehousesBo.getWareHsNo());
                stockUpdate.setWarehscode(warehousesBo.getWareHscode());
                stockUpdate.setWarelocno(warehousesBo.getWareLocNo());
                stockUpdate.setYsFlag(warehousesBo.getYsFlag());
                stockUpdate.setYsDate(warehousesBo.getRecieveDate());
                stockUpdate.setInvoiceno(warehousesBo.getPurchaseNo());
                stockUpdate.setDeptid(warehousesBo.getDeptId());
                stockUpdate.setEmpid(warehousesBo.getEmpid());
                stockUpdate.setWareloc(warehousesBo.getWareLoc());
                stockUpdate.setOriginalsid(warehousesBo.getWareHsId());
                stockUpdate.setCurrencycode(warehousesBo.getCurrencyCode());
                stockUpdate.setExchrate(warehousesBo.getExchangRt());
                stockUpdate.setTradetype(warehousesBo.getObjectno());
                stockUpdate.setRkdate(warehousesBo.getSysdate());
                stockUpdate.setSrkSl(bo.getRecQnttyPiece());
                stockUpdate.setSrkJs(bo.getRecQnttyItem());






                LambdaUpdateWrapper<HhywCheckinStock> updateWrapper = Wrappers.<HhywCheckinStock>lambdaUpdate()
                    .eq(HhywCheckinStock::getWarehsmid, bo.getWareHsMId());

                // 2. 更新 warehousem 表中的验收标志
                LambdaUpdateWrapper<HhywWarehousem> updateMWrapper = Wrappers.<HhywWarehousem>lambdaUpdate()
                    .eq(HhywWarehousem::getWareHsMId, bo.getWareHsMId())
                    .set(HhywWarehousem::getYsFlag, 1)
                    .set(HhywWarehousem::getYsDate, new Date()); // 设置为已验收

                hhywWarehousemMapper.update(updateMWrapper);
                hhywCheckinStockMapper.update(stockUpdate, updateWrapper);

            }
        }
        if (warehousesBo != null && warehousesBo.getWareHsId() != null) {
            LambdaUpdateWrapper<HhywWarehouses> updateMainWrapper = Wrappers.<HhywWarehouses>lambdaUpdate()
                .eq(HhywWarehouses::getWareHsId, warehousesBo.getWareHsId())
                .eq(HhywWarehouses::getWareHsId, warehousesBo.getWareHsId())
                .set(HhywWarehouses::getYsFlag, 1)
                .set(HhywWarehouses::getRecieveDate, new Date());
            baseMapper.update(null, updateMainWrapper);
        }

        refreshImpNoticsRkFlagByWareHsId(warehousesBo.getWareHsId());


    }

    /**
     * 该方法用于出库单验收时的数量校验
     * @param warehsId 入库单ID
     */
    @Override
    public void checkoutQforAcceptance(Integer warehsId) {
        if (warehsId == null) {
            throw new ServiceException("出库单ID不能为空");
        }

        // 1. 获取当前出库单信息
        HhywWarehousesVo currentWarehouse = this.queryById(warehsId.longValue());
        if (currentWarehouse == null) {
            throw new ServiceException("出库单不存在");
        }

        String purchaseNo = currentWarehouse.getPurchaseNo();
        if (StrUtil.isBlank(purchaseNo)) {
            return; // 没有进口发票号，无需验证
        }

        // 2. 根据进口发票号查询所有出库单，统计实出数量总和Q1
        QueryWrapper<HhywWarehouses> outWarehouseWrapper = new QueryWrapper<>();
        outWarehouseWrapper.eq("PurchaseNo", purchaseNo)
            .eq("WareHsType", 2); // 出库单
        List<HhywWarehouses> allOutWarehousesByInvoice = baseMapper.selectList(outWarehouseWrapper);

        if (CollUtil.isEmpty(allOutWarehousesByInvoice)) {
            return;
        }

        // 计算Q1：进口发票号下所有出库单的实出数量总和
        BigDecimal Q1 = allOutWarehousesByInvoice.stream()
            .map(wh -> wh.getRecqnttypiece() == null ? BigDecimal.ZERO : wh.getRecqnttypiece())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 3. 根据进口发票号查询对应的入库单，统计实入数量总和Q2
        QueryWrapper<HhywWarehouses> inWarehouseWrapper = new QueryWrapper<>();
        inWarehouseWrapper.eq("PurchaseNo", purchaseNo)
            .eq("WareHsType", 1); // 入库单
        List<HhywWarehouses> allInWarehousesByInvoice = baseMapper.selectList(inWarehouseWrapper);

        if (CollUtil.isEmpty(allInWarehousesByInvoice)) {
            throw new ServiceException("未找到进口发票号[" + purchaseNo + "]对应的入库单");
        }

        // 计算Q2：进口发票号下所有入库单的实入数量总和
        BigDecimal Q2 = allInWarehousesByInvoice.stream()
            .map(wh -> wh.getRecqnttypiece() == null ? BigDecimal.ZERO : wh.getRecqnttypiece())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 4. 校验1：总数比较 Q1 <= Q2
        if (Q1.compareTo(Q2) > 0) {
            throw new ServiceException(StrUtil.format(
                "进口发票号[{}]的出库单实出数量总和[{}]超过对应入库单实入数量总和[{}]，无法通过验收",
                purchaseNo,
                Q1.stripTrailingZeros().toPlainString(),
                Q2.stripTrailingZeros().toPlainString()
            ));
        }

        // 5. 获取当前出库单的商品明细进行逐项校验
        QueryWrapper<HhywWarehousem> currentOutWrapper = new QueryWrapper<>();
        currentOutWrapper.eq("WareHsId", warehsId);
        List<HhywWarehousem> currentOutDetailList = hhywWarehousemMapper.selectList(currentOutWrapper);

        if (CollUtil.isEmpty(currentOutDetailList)) {
            return; // 没有商品明细，只进行总数比较
        }

        // 6. 对每个商品明细进行校验
        for (HhywWarehousem currentOutDetail : currentOutDetailList) {
            if (currentOutDetail.getOriginalid() == null) {
                continue; // 没有关联的入库单明细ID，跳过
            }

            // 通过originalid获取对应的入库单明细
            HhywWarehousem inDetail = hhywWarehousemMapper.selectById(currentOutDetail.getOriginalid());
            /*QueryWrapper<HhywWarehousem> inDetailWrapper = new QueryWrapper<>();
            inDetailWrapper.eq("WareHsMId", currentOutDetail.getOriginalid());
            HhywWarehousem inDetail = hhywWarehousemMapper.selectOne(inDetailWrapper);*/
            if (inDetail == null) {
                throw new ServiceException(StrUtil.format(
                    "出库单明细[{}]关联的入库单明细[{}]不存在",
                    currentOutDetail.getWareHsMId(), currentOutDetail.getOriginalid()
                ));
            }

            // 7. 统计同一入库单明细的所有出库实出数量（排除当前记录）
            QueryWrapper<HhywWarehousem> outDetailWrapper = new QueryWrapper<>();
            outDetailWrapper.eq("originalid", currentOutDetail.getOriginalid())
                .ne("WareHsMId", currentOutDetail.getWareHsMId());
            List<HhywWarehousem> otherOutDetailList = hhywWarehousemMapper.selectList(outDetailWrapper);

            BigDecimal M0 = otherOutDetailList.stream()
                .map(item -> item.getOutFQnttyPiece1() == null ? BigDecimal.ZERO : item.getOutFQnttyPiece1())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            // M1 = M0 + 当前记录的实出数量
            BigDecimal currentOutQty = currentOutDetail.getOutFQnttyPiece1() == null ? BigDecimal.ZERO : currentOutDetail.getOutFQnttyPiece1();
            BigDecimal M1 = M0.add(currentOutQty);

            // M2 = 入库单明细的实入数量
            BigDecimal M2 = inDetail.getRecQnttyPiece() == null ? BigDecimal.ZERO : inDetail.getRecQnttyPiece();

            // 8. 校验2：商品明细比较 M1 <= M2
            if (M1.compareTo(M2) > 0) {
                String pdtName = currentOutDetail.getPdtNamec();
                if (StrUtil.isBlank(pdtName)) {
                    pdtName = "商品ID-" + currentOutDetail.getPdtId();
                }

                throw new ServiceException(StrUtil.format(
                    "进口发票号[{}]下商品[{}]的出库单明细实出数量总和[{}]超过对应入库单明细实入数量[{}]，无法通过验收",
                    purchaseNo, pdtName,
                    M1.stripTrailingZeros().toPlainString(),
                    M2.stripTrailingZeros().toPlainString()
                ));
            }
        }
    }

    @Override
    public TableDataInfo<HhywWarehousesVo> availList(HhywWarehousesBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 超级管理员默认员工ID设置
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }

        // 构建查询条件：入库单（wareHsType = 1）且审批通过（auditStatus = 'Y'）且已验收（ysFlag = 1）
        LambdaQueryWrapper<HhywWarehouses> lqw = buildQueryWrapper(bo);
        lqw.eq(HhywWarehouses::getWareHsType, 1)  // 入库单
            .eq(HhywWarehouses::getAuditStatus, "Y")  // 审批通过
            .eq(HhywWarehouses::getYsFlag, 1)        // 已验收
            .eq(HhywWarehouses::getEmpid, loginUser.getEmployeeid());  // 当前用户的入库单

        // 执行基础查询
        Page<HhywWarehousesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywWarehousesVo> warehousesList = result.getRecords();

        // 过滤出可出库数量 > 0 的记录并计算可出库数量
        List<HhywWarehousesVo> availableWarehouses = warehousesList.stream()
            .map(warehouse -> {
                // 查询对应的入库辅助表数据汇总可出库数量
                BigDecimal availableQty = calculateAvailableOutboundQuantity(warehouse.getWareHsId());
                warehouse.setAvailableOutboundQty(availableQty);  // 假设 HhywWarehousesVo 中有这个字段
                return warehouse;
            })
            .filter(warehouse -> {
                BigDecimal availableQty = warehouse.getAvailableOutboundQty();
                return availableQty != null && availableQty.compareTo(BigDecimal.ZERO) > 0;
            })
            .collect(Collectors.toList());
        for (int i = 0; i < availableWarehouses.size(); i++) {
            HhywWarehousesVo warehouse = availableWarehouses.get(i);
            Long wareHsId = warehouse.getWareHsId();
            warehouse.setRecqnttypiece(getTotalRecQnttyPieceByWareHsId(wareHsId));
            warehouse.setTotalprice(getTotalPriceByWareHsId(wareHsId));
//            warehouse.setAvailableOutboundQty(calculateAvailableOutboundQuantity(wareHsId));
        }

        // 清理字符串属性的前后空格
        CommTools.clearStrBlank(availableWarehouses);

        // 重新构建分页结果
        Page<HhywWarehousesVo> filteredResult = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        filteredResult.setRecords(availableWarehouses);
        filteredResult.setTotal(availableWarehouses.size());

        return TableDataInfo.build(filteredResult);
    }

    /**
     * 计算具体入库单的可出库数量
     * 可出库数量 = 结余数量 - 出库未验收数量
     */
    private BigDecimal calculateAvailableOutboundQuantity(Long warehsId) {
        // 查询该入库单下的所有入库辅助表数据
        LambdaQueryWrapper<HhywCheckinStock> checkinStockQuery = Wrappers.lambdaQuery(HhywCheckinStock.class)
            .eq(HhywCheckinStock::getWarehsid, warehsId);

        List<HhywCheckinStock> checkinStocks = Db.list(checkinStockQuery);

        BigDecimal totalAvailableQty = BigDecimal.ZERO;

        for (HhywCheckinStock stock : checkinStocks) {
            // 获取结余数量和出库未验收数量，空值默认为0
            BigDecimal jySl = stock.getJySl() != null ? stock.getJySl() : BigDecimal.ZERO;        // 结余数量
            BigDecimal ckysSl1 = stock.getCkysSl1() != null ? stock.getCkysSl1() : BigDecimal.ZERO;  // 出库未验收数量

            // 可出库数量 = 结余数量 - 出库未验收数量
            BigDecimal availableQty = jySl.subtract(ckysSl1);

            // 如果结果小于0，直接取0
            if (availableQty.compareTo(BigDecimal.ZERO) < 0) {
                availableQty = BigDecimal.ZERO;
            }

            totalAvailableQty = totalAvailableQty.add(availableQty);
        }

        return totalAvailableQty;
    }

    /**
     * 根据入库单主键查询合同金额
     * 查询路径：入库单 -> 进口到单 -> 进口订单 -> 合同金额
     *
     * @param warehsId 入库单主键
     * @return 合同金额
     */
    public BigDecimal getTotalPriceByWareHsId(Long warehsId) {
        if (warehsId == null) {
            return BigDecimal.ZERO;
        }

        try {
            // 1. 根据入库单主键查询进口到单ID（ExpNoticsId）
            HhywWarehouses warehouse = baseMapper.selectById(warehsId);
            if (warehouse == null || warehouse.getExpNoticsId() == null) {
                return BigDecimal.ZERO;
            }

            // 2. 根据进口到单ID查询进口订单ID（impordersid）
            LambdaQueryWrapper<HhywImpnotics> impnoticsWrapper = Wrappers.lambdaQuery();
            impnoticsWrapper.eq(HhywImpnotics::getImpNoticsId, warehouse.getExpNoticsId())
                .select(HhywImpnotics::getImpordersid);
            HhywImpnotics impnotics = Db.getOne(impnoticsWrapper);

            if (impnotics == null || impnotics.getImpordersid() == null) {
                return BigDecimal.ZERO;
            }

            // 3. 根据进口订单ID查询合同金额（totalprice）
            LambdaQueryWrapper<HhywImpcontracts> contractWrapper = Wrappers.lambdaQuery();
            contractWrapper.eq(HhywImpcontracts::getImpordersid, impnotics.getImpordersid())
                .select(HhywImpcontracts::getTotalprice);
            HhywImpcontracts contract = Db.getOne(contractWrapper);

            return contract != null && contract.getTotalprice() != null ?
                contract.getTotalprice() : BigDecimal.ZERO;

        } catch (Exception e) {
            // 记录日志或处理异常
            return BigDecimal.ZERO;
        }
    }

    /**
     * 根据入库单主键查询实入数量之和
     * 查询路径：入库单 -> 入库单商品明细 -> 实入数量求和
     *
     * @param warehsId 入库单主键
     * @return 实入数量之和
     */
    public BigDecimal getTotalRecQnttyPieceByWareHsId(Long warehsId) {
        if (warehsId == null) {
            return BigDecimal.ZERO;
        }

        try {
            // 根据入库单主键查询所有商品明细的实入数量之和
            LambdaQueryWrapper<HhywWarehousem> warehousemWrapper = Wrappers.lambdaQuery();
            warehousemWrapper.eq(HhywWarehousem::getWareHsId, warehsId)
                .select(HhywWarehousem::getRecQnttyPiece);

            List<HhywWarehousem> warehousemList = Db.list(warehousemWrapper);

            if (CollUtil.isEmpty(warehousemList)) {
                return BigDecimal.ZERO;
            }

            // 计算实入数量之和
            return warehousemList.stream()
                .map(HhywWarehousem::getRecQnttyPiece)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        } catch (Exception e) {
            // 记录日志或处理异常
            return BigDecimal.ZERO;
        }
    }


    /**
     * 入库时溢装校验：检查商品是否属于合同，并校验合同允许的最大入库数量（含溢装）
     * 当前商品累计入库数量（历史 + 当前）不能超过：合同数量 × (1 + 溢装率)
     */
    private void validateOverageLimit(HhywWarehousemBo item) {
        Long ordermid = item.getOrdermid();
        Long pdtid = item.getPdtId();
        BigDecimal inputQty = Optional.ofNullable(item.getRecQnttyPiece()).orElse(BigDecimal.ZERO); // 本次入库数量

        // 查询合同商品（确保商品存在）
        HhywImpcontractm contract = hhywImpcontractmMapper.selectByOrdermidAndPdtid(ordermid, pdtid);
        if (contract == null) {
            throw new ServiceException(StrUtil.format("商品 [{}] 不存在于合同中", item.getPdtNamec()));
        }

        // 合同数量 × (1 + 溢装率)
        BigDecimal contractQty = Optional.ofNullable(contract.getQuantity()).orElse(BigDecimal.ZERO);
        BigDecimal overRate = Optional.ofNullable(contract.getOverage()).orElse(BigDecimal.ZERO)
            .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
        BigDecimal maxAllowed = contractQty.multiply(BigDecimal.ONE.add(overRate));

        // 查询历史已入库数量（排除当前记录）
        BigDecimal historyQty = hhywWarehousemMapper.sumHistoryInQty(
            item.getOrdermid(),
            item.getPdtId(),
            item.getImpnoticmid(),
            item.getWareHsMId()
        );
        if (historyQty == null) historyQty = BigDecimal.ZERO;

        // 累加本次入库数量
        BigDecimal totalQty = historyQty.add(inputQty);

        // 校验是否超出
        if (totalQty.compareTo(maxAllowed) > 0) {
            throw new ServiceException(StrUtil.format(
                "商品 [{}] 入库数量超出合同溢装范围！最多允许 {}，当前已入库 {}，本次入库 {}",
                item.getPdtNamec(),
                maxAllowed.stripTrailingZeros().toPlainString(),
                historyQty.stripTrailingZeros().toPlainString(),
                inputQty.stripTrailingZeros().toPlainString()
            ));
        }
    }
    /**
     * 出库数量与件数校验逻辑
     * 要求：本次应出 + 往期应出 <= 入库实入
     */
    private void validateOutStockLimit(@NotNull HhywWarehousemBo item, @NotNull HhywWarehousem inItem) {
        // 原始入库单的实入数量与件数
        BigDecimal inQty = Optional.ofNullable(inItem.getRecQnttyPiece()).orElse(BigDecimal.ZERO);
        BigDecimal inItemQty = Optional.ofNullable(inItem.getRecQnttyItem()).orElse(BigDecimal.ZERO);

        // 历史所有出库单的应出数量/件数（不含当前单）
        BigDecimal hisOutQty = Optional.ofNullable(
            hhywWarehousemMapper.sumHistoryOutQtyByOriginalId(item.getOriginalid(), item.getWareHsMId())
        ).orElse(BigDecimal.ZERO);
        BigDecimal hisOutItem = Optional.ofNullable(
            hhywWarehousemMapper.sumHistoryOutItemByOriginalId(item.getOriginalid(), item.getWareHsMId())
        ).orElse(BigDecimal.ZERO);

        BigDecimal thisOutQty = Optional.ofNullable(item.getOutQnttyPiece1()).orElse(BigDecimal.ZERO);
        BigDecimal thisOutItem = Optional.ofNullable(item.getOutQnttyItem1()).orElse(BigDecimal.ZERO);

        // 累计
        BigDecimal totalOutQty = hisOutQty.add(thisOutQty);
        BigDecimal totalOutItem = hisOutItem.add(thisOutItem);

        // 数量校验
        if (totalOutQty.compareTo(inQty) > 0) {
            throw new ServiceException(StrUtil.format(
                "商品 [{}] 出库数量超限：累计应出 [{}] 超过入库实入数量 [{}]（历史出库 [{}]，本次出库 [{}]）",
                item.getPdtNamec(),
                totalOutQty.stripTrailingZeros().toPlainString(),
                inQty.stripTrailingZeros().toPlainString(),
                hisOutQty.stripTrailingZeros().toPlainString(),
                thisOutQty.stripTrailingZeros().toPlainString()
            ));
        }

        // 件数校验
        if (totalOutItem.compareTo(inItemQty) > 0) {
            throw new ServiceException(StrUtil.format(
                "商品 [{}] 出库件数超限：累计应出 [{}] 件超过入库实入件数 [{}]（历史出库 [{}]，本次出库 [{}]）",
                item.getPdtNamec(),
                totalOutItem.stripTrailingZeros().toPlainString(),
                inItemQty.stripTrailingZeros().toPlainString(),
                hisOutItem.stripTrailingZeros().toPlainString(),
                thisOutItem.stripTrailingZeros().toPlainString()
            ));
        }



    }



    /**
     * 入库完成后回填到单主表、商品子表的 rk_flag 状态
     * @param wareHsId 当前入库单 ID
     */
//    public void refreshImpNoticsRkFlagByWareHsId(Long wareHsId) {
//        // 查询当前入库单明细（需包含 impnoticsid、impnoticmid、srk_sl）
//        List<HhywCheckinStock> stockList = hhywCheckinStockMapper.selectList(
//            Wrappers.lambdaQuery(HhywCheckinStock.class)
//                .eq(HhywCheckinStock::getWarehsid, wareHsId)
//                .select(HhywCheckinStock::getImpnoticsid, HhywCheckinStock::getImpnoticmid, HhywCheckinStock::getSrkSl)
//        );
//        if (CollUtil.isEmpty(stockList)) return;
//
//        //  按 impnoticsid 分组
//        Map<Long, List<HhywCheckinStock>> groupedByImpnoticsId = stockList.stream()
//            .filter(s -> s.getImpnoticsid() != null && s.getImpnoticmid() != null)
//            .collect(Collectors.groupingBy(HhywCheckinStock::getImpnoticsid));
//
//        for (Map.Entry<Long, List<HhywCheckinStock>> entry : groupedByImpnoticsId.entrySet()) {
//            Long impnoticsId = entry.getKey();
//
//            // 过滤掉非 SM17 的记录（防止 LC04 被错误统计）
//            HhywImpnotics main = hhywImpnoticsMapper.selectById(impnoticsId);
//            if (main == null || !"SM17".equalsIgnoreCase(main.getObjectno())) {
//                continue; // 跳过 LC04 或其他类型
//            }
//
//            List<HhywCheckinStock> stocks = entry.getValue();
//            boolean allComplete = true;
//
//            // 计算每个商品入库状态
//            for (HhywCheckinStock stock : stocks) {
//                Long impnoticmid = stock.getImpnoticmid();
//                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(impnoticmid);
//                if (impnoticm == null) continue;
//
//                BigDecimal total = Optional.ofNullable(impnoticm.getQuantity()).orElse(BigDecimal.ZERO);
//                BigDecimal inQty = Optional.ofNullable(stock.getSrkSl()).orElse(BigDecimal.ZERO);
//
//                int flag = inQty.compareTo(BigDecimal.ZERO) == 0 ? 0
//                    : inQty.compareTo(total) >= 0 ? 2 : 1;
//
//                // 更新商品子表
//                LambdaUpdateWrapper<HhywImpnoticm> updateWrapper = Wrappers.<HhywImpnoticm>lambdaUpdate()
//                    .eq(HhywImpnoticm::getImpnoticmid, impnoticmid)
//                    .set(HhywImpnoticm::getRkFlag, flag);
//                hhywImpnoticmMapper.update(null, updateWrapper);
//
//                if (flag != 2) {
//                    allComplete = false;
//                }
//            }
//
//            //更新到单主表 rk_flag（仅 SM17）
//            HhywImpnotics updateMain = new HhywImpnotics();
//            updateMain.setImpNoticsId(impnoticsId);
//            updateMain.setRkFlag((long) (allComplete ? 2 : 1));
//            hhywImpnoticsMapper.updateById(updateMain);
//        }
//
//        //查询所有受影响的订单（仅统计 SM17）
//        Set<Long> affectedImpordersIds = stockList.stream()
//            .map(HhywCheckinStock::getImpnoticsid)
//            .filter(Objects::nonNull)
//            .map(id -> {
//                HhywImpnotics notics = hhywImpnoticsMapper.selectById(id);
//                // 只返回 SM17 对应的订单
//                return (notics != null && "SM17".equalsIgnoreCase(notics.getObjectno())) ? notics.getImpordersid() : null;
//            })
//            .filter(Objects::nonNull)
//            .collect(Collectors.toSet());
//
//        for (Long impordersid : affectedImpordersIds) {
//            //查询订单下的 SM17 到单
//            List<HhywImpnotics> noticsList = hhywImpnoticsMapper.selectList(
//                Wrappers.lambdaQuery(HhywImpnotics.class)
//                    .eq(HhywImpnotics::getImpordersid, impordersid)
//                    .eq(HhywImpnotics::getObjectno, "SM17") // 仅统计到单
//                    .select(HhywImpnotics::getRkFlag)
//            );
//            if (CollUtil.isEmpty(noticsList)) continue;
//
//            boolean allNoticsUnin = noticsList.stream().allMatch(n -> Convert.toInt(n.getRkFlag(), 0) == 0);
//            boolean allNoticsDone = noticsList.stream().allMatch(n -> Convert.toInt(n.getRkFlag(), 0) == 2);
//
//            int rkFlag = 1; // 默认部分入库
//            if (allNoticsDone) rkFlag = 2;
//            else if (allNoticsUnin) rkFlag = 0;
//
//            // 回填订单入库状态
//            HhywImpcontracts updateContract = new HhywImpcontracts();
//            updateContract.setImpordersid(impordersid);
//            updateContract.setRkFlag((long) rkFlag);
//            hhywImpcontractsMapper.updateById(updateContract);
//        }// 合同子表rk_flag回填：基于受影响的 impnoticsid 刷新 contractm 子表状态
//        Set<Long> affectedOrderMidSet = new HashSet<>();
//
//// 1. 获取所有涉及的到单子表记录（rk_flag 已更新）
//        List<HhywImpnoticm> impnoticmList = hhywImpnoticmMapper.selectList(
//            Wrappers.lambdaQuery(HhywImpnoticm.class)
//                .in(HhywImpnoticm::getImpnoticsid, groupedByImpnoticsId.keySet())
//                .select(HhywImpnoticm::getOrdermid, HhywImpnoticm::getPdtid, HhywImpnoticm::getRkFlag)
//                .isNotNull(HhywImpnoticm::getOrdermid)
//                .isNotNull(HhywImpnoticm::getPdtid)
//        );
//
//// 2. 按 (ordermid, pdtid) 分组
//        Map<String, List<HhywImpnoticm>> groupedByContractItem = impnoticmList.stream()
//            .collect(Collectors.groupingBy(m -> m.getOrdermid() + "-" + m.getPdtid()));
//
//// 3. 遍历每组进行状态汇总
//        for (Map.Entry<String, List<HhywImpnoticm>> entry : groupedByContractItem.entrySet()) {
//            List<HhywImpnoticm> list = entry.getValue();
//            if (CollUtil.isEmpty(list)) continue;
//
//            Long ordermid = list.get(0).getOrdermid();
//            Long pdtid = Long.valueOf(list.get(0).getPdtid());
//            affectedOrderMidSet.add(ordermid);
//
//            boolean allZero = list.stream().allMatch(m -> Convert.toInt(m.getRkFlag(), 0) == 0);
//            boolean allDone = list.stream().allMatch(m -> Convert.toInt(m.getRkFlag(), 0) == 2);
//
//            int rkFlag = 1; // 默认部分
//            if (allDone) rkFlag = 2;
//            else if (allZero) rkFlag = 0;
//
//            // 更新合同子表 rk_flag
//            LambdaUpdateWrapper<HhywImpcontractm> updateWrapper = Wrappers.<HhywImpcontractm>lambdaUpdate()
//                .eq(HhywImpcontractm::getOrdermid, ordermid)
//                .eq(HhywImpcontractm::getPdtid, pdtid)
//                .set(HhywImpcontractm::getRkFlag, rkFlag);
//
//            hhywImpcontractmMapper.update(null, updateWrapper);
//        }
//
//
//
//    }
    /**
     * 刷新入库状态（rk_flag）
     * 逻辑：从入库辅助表（CheckinStock）开始，逐层回写到 到单明细 → 到单主表 → 订单主表 → 订单子表
     */

    @Transactional(rollbackFor = Exception.class)
    public void refreshImpNoticsRkFlagByWareHsId(Long wareHsId){
        System.out.println("【入库状态刷新】开始处理入库单：" + wareHsId);
        Set<Long> affectedImpordersIds = new HashSet<>();
        // 1️⃣ 查询当前入库单下的明细数据
        List<HhywCheckinStock> stockList = hhywCheckinStockMapper.selectList(
            Wrappers.lambdaQuery(HhywCheckinStock.class)
                .eq(HhywCheckinStock::getWarehsid, wareHsId)
                .select(HhywCheckinStock::getImpnoticsid, HhywCheckinStock::getImpnoticmid, HhywCheckinStock::getSrkSl)
        );
        if (CollUtil.isEmpty(stockList)) {
            System.out.println("【入库状态刷新】入库单 " + wareHsId + " 无对应入库明细，跳过处理");
            return;
        }

        // 2️⃣ 分组 + 累计每个商品的入库数量
        Map<Long, List<HhywCheckinStock>> groupedByImpnoticsId = stockList.stream()
            .filter(s -> s.getImpnoticsid() != null && s.getImpnoticmid() != null)
            .collect(Collectors.groupingBy(HhywCheckinStock::getImpnoticsid));

        Map<Long, BigDecimal> totalInQtyMap = stockList.stream()
            .filter(s -> s.getImpnoticmid() != null)
            .collect(Collectors.groupingBy(
                HhywCheckinStock::getImpnoticmid,
                Collectors.mapping(
                    s -> Optional.ofNullable(s.getSrkSl()).orElse(BigDecimal.ZERO),
                    Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                )
            ));

        System.out.println("【入库状态刷新】共分组到单 " + groupedByImpnoticsId.size() + " 个，累计入库商品 " + totalInQtyMap.size() + " 条");

        // 3️⃣ 遍历每个到单主表（只处理 SM17）
        for (Map.Entry<Long, List<HhywCheckinStock>> entry : groupedByImpnoticsId.entrySet()) {
            Long impnoticsId = entry.getKey();
// 放在方法开头


            HhywImpnotics main = hhywImpnoticsMapper.selectById(impnoticsId);
            if (main == null || !"SM17".equalsIgnoreCase(main.getObjectno())) {
                System.out.println("【入库状态刷新】跳过到单 " + impnoticsId + "，非 SM17 类型");
                continue;
            }
            if (main.getImpordersid() != null) {
                affectedImpordersIds.add(main.getImpordersid());
            }

            List<HhywCheckinStock> stocks = entry.getValue();
            boolean allComplete = true;

            for (HhywCheckinStock stock : stocks) {
                Long impnoticmid = stock.getImpnoticmid();
                if (impnoticmid == null) continue;

                HhywImpnoticm impnoticm = hhywImpnoticmMapper.selectById(impnoticmid);
                if (impnoticm == null) continue;

                BigDecimal totalQty = Optional.ofNullable(impnoticm.getQuantity()).orElse(BigDecimal.ZERO);
                BigDecimal inQty = totalInQtyMap.getOrDefault(impnoticmid, BigDecimal.ZERO);

                int flag = inQty.compareTo(BigDecimal.ZERO) == 0 ? 0
                    : inQty.compareTo(totalQty) >= 0 ? 2 : 1;

                hhywImpnoticmMapper.update(
                    null,
                    Wrappers.<HhywImpnoticm>lambdaUpdate()
                        .eq(HhywImpnoticm::getImpnoticmid, impnoticmid)
                        .set(HhywImpnoticm::getRkFlag, flag)
                );

                System.out.println("【入库状态刷新】商品明细 " + impnoticmid + "：应入 " + totalQty + "，累计入库 " + inQty + "，状态 " + flag);

                if (flag != 2) allComplete = false;
            }

            HhywImpnotics updateMain = new HhywImpnotics();
            updateMain.setImpNoticsId(impnoticsId);
            updateMain.setRkFlag((long) (allComplete ? 2 : 1));
            hhywImpnoticsMapper.updateById(updateMain);


            System.out.println("【入库状态刷新】到单 " + impnoticsId + " 更新状态为 " + (allComplete ? "全部入库" : "部分入库"));
        }


        for (Long impordersid : affectedImpordersIds) {
            List<HhywImpnotics> noticsList = hhywImpnoticsMapper.selectList(
                Wrappers.lambdaQuery(HhywImpnotics.class)
                    .eq(HhywImpnotics::getImpordersid, impordersid)
                    .eq(HhywImpnotics::getObjectno, "SM17")
                    .select(HhywImpnotics::getRkFlag)
            );
            if (CollUtil.isEmpty(noticsList)) continue;

            int rkFlag = 1; // 默认部分入库

            // ✅ 关键逻辑：如果合同子表商品都全部入库，则视为“全部入库”
            boolean orderAllArrived = isOrderAllArrived(impordersid);
            if (orderAllArrived) {
                rkFlag = 2;
                System.out.println("【入库状态刷新】订单 " + impordersid + " 已全部入库（按合同比对）");
            } else if (noticsList.stream().allMatch(n -> Convert.toInt(n.getRkFlag(), 0) == 0)) {
                rkFlag = 0;
                System.out.println("【入库状态刷新】订单 " + impordersid + " 未入库（按到单比对）");
            } else {
                System.out.println("【入库状态刷新】订单 " + impordersid + " 部分入库");
            }

            HhywImpcontracts updateContract = new HhywImpcontracts();
            updateContract.setImpordersid(impordersid);
            updateContract.setRkFlag((long) rkFlag);
            hhywImpcontractsMapper.updateById(updateContract);

            System.out.println("【入库状态刷新】订单 " + impordersid + " 入库状态最终写入为 " +
                (rkFlag == 2 ? "全部入库" : rkFlag == 1 ? "部分入库" : "未入库"));
        }

        // 5️⃣ 汇总订单子表商品状态
        List<HhywImpnoticm> impnoticmList = hhywImpnoticmMapper.selectList(
            Wrappers.lambdaQuery(HhywImpnoticm.class)
                .in(HhywImpnoticm::getImpnoticsid, groupedByImpnoticsId.keySet())
                .select(HhywImpnoticm::getOrdermid, HhywImpnoticm::getPdtid, HhywImpnoticm::getRkFlag)
                .isNotNull(HhywImpnoticm::getOrdermid)
                .isNotNull(HhywImpnoticm::getPdtid)
        );
        if (CollUtil.isEmpty(impnoticmList)) return;

        Map<String, List<HhywImpnoticm>> groupedByContractItem = impnoticmList.stream()
            .collect(Collectors.groupingBy(m -> m.getOrdermid() + "-" + m.getPdtid()));

        for (Map.Entry<String, List<HhywImpnoticm>> entry : groupedByContractItem.entrySet()) {
            List<HhywImpnoticm> list = entry.getValue();
            if (CollUtil.isEmpty(list)) continue;

            Long ordermid = list.get(0).getOrdermid();
            Long pdtid = Convert.toLong(list.get(0).getPdtid());

            boolean allZero = list.stream().allMatch(m -> Convert.toInt(m.getRkFlag(), 0) == 0);
            boolean allDone = list.stream().allMatch(m -> Convert.toInt(m.getRkFlag(), 0) == 2);

            int rkFlag = 1;
            if (allDone) rkFlag = 2;
            else if (allZero) rkFlag = 0;

            hhywImpcontractmMapper.update(
                null,
                Wrappers.<HhywImpcontractm>lambdaUpdate()
                    .eq(HhywImpcontractm::getOrdermid, ordermid)
                    .eq(HhywImpcontractm::getPdtid, pdtid)
                    .set(HhywImpcontractm::getRkFlag, rkFlag)
            );

            System.out.println("【入库状态刷新】订单子表 商品(orderMid=" + ordermid + ", pdtId=" + pdtid + ") 状态：" +
                (rkFlag == 2 ? "全部入库" : rkFlag == 1 ? "部分入库" : "未入库"));
        }

        System.out.println("【入库状态刷新】处理完成，入库单：" + wareHsId);
    }



    /**
     * 判断某个订单（合同）是否所有商品都已入库完成（合同数量 <= 入库累计）
     * @param impordersid 合同主表 ID
     * @return true 表示所有商品都已到单并入库完成
     */
    private boolean isOrderAllArrived(Long impordersid) {
        if (impordersid == null) return false;

        // 1️⃣ 查出合同子表的所有商品（ordermid + pdtid + quantity）
        List<HhywImpcontractm> contractItems = hhywImpcontractmMapper.selectList(
            Wrappers.lambdaQuery(HhywImpcontractm.class)
                .eq(HhywImpcontractm::getImpordersid, impordersid)
                .select(HhywImpcontractm::getOrdermid, HhywImpcontractm::getPdtid, HhywImpcontractm::getQuantity)
        );

        if (CollUtil.isEmpty(contractItems)) return false;

        // 2️⃣ 查出所有到单子表（SM17）且有对应 ordermid 的记录（ordermid + pdtid + impnoticmid）
        List<HhywImpnoticm> impnoticmList = hhywImpnoticmMapper.selectList(
            Wrappers.lambdaQuery(HhywImpnoticm.class)
                .eq(HhywImpnoticm::getObjectno, "SM17")
                .isNotNull(HhywImpnoticm::getOrdermid)
                .eq(HhywImpnoticm::getImpordersid, impordersid)
                .select(HhywImpnoticm::getOrdermid, HhywImpnoticm::getPdtid, HhywImpnoticm::getImpnoticmid)
        );

        if (CollUtil.isEmpty(impnoticmList)) return false;

        // 3️⃣ 构建 ordermid + pdtid → List<impnoticmid> 映射
        Map<String, List<Long>> contractItemToNoticmidMap = new HashMap<>();
        for (HhywImpnoticm m : impnoticmList) {
            String key = m.getOrdermid() + "-" + m.getPdtid();
            contractItemToNoticmidMap.computeIfAbsent(key, k -> new ArrayList<>()).add(m.getImpnoticmid());
        }

        // 4️⃣ 查入库辅助表 srk_sl 按 impnoticmid 累计
        List<HhywCheckinStock> allStocks = hhywCheckinStockMapper.selectList(
            Wrappers.lambdaQuery(HhywCheckinStock.class)
                .in(HhywCheckinStock::getImpnoticmid,
                    impnoticmList.stream().map(HhywImpnoticm::getImpnoticmid).collect(Collectors.toSet()))
                .select(HhywCheckinStock::getImpnoticmid, HhywCheckinStock::getSrkSl)
        );

        Map<Long, BigDecimal> impnoticmidToSrkSl = allStocks.stream()
            .collect(Collectors.groupingBy(
                HhywCheckinStock::getImpnoticmid,
                Collectors.mapping(
                    s -> Optional.ofNullable(s.getSrkSl()).orElse(BigDecimal.ZERO),
                    Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                )
            ));

        // 5️⃣ 比对每条合同子表商品的：合同数量 ≤ 实际累计入库数量
        for (HhywImpcontractm item : contractItems) {
            String key = item.getOrdermid() + "-" + item.getPdtid();
            BigDecimal contractQty = Optional.ofNullable(item.getQuantity()).orElse(BigDecimal.ZERO);

            List<Long> impnoticmids = contractItemToNoticmidMap.getOrDefault(key, Collections.emptyList());
            BigDecimal totalInQty = BigDecimal.ZERO;

            for (Long mid : impnoticmids) {
                totalInQty = totalInQty.add(impnoticmidToSrkSl.getOrDefault(mid, BigDecimal.ZERO));
            }

            // 如果有一条合同商品未满足入库数量，则整体未完成
            if (totalInQty.compareTo(contractQty) < 0) {
                System.out.println("【入库判断】订单商品 " + key + " 合同数量=" + contractQty + "，累计入库=" + totalInQty + "，未入库完成");
                return false;
            }
        }

        System.out.println("【入库判断】订单 " + impordersid + " 所有商品均已入库完成");
        return true;
    }


    private List<HhywCheckoutDetailBo> buildCheckoutDetails(
        HhywWarehouses warehouses,
        List<HhywWarehousemBo> warehousemBos,
        Map<Long, HhywWarehousem> originalMap,
        LoginUser loginUser,
        Date sysdate
    ) {
        List<HhywCheckoutDetailBo> detailList = new ArrayList<>();

        for (HhywWarehousemBo bo : warehousemBos) {
            Long originalMid = bo.getOriginalid();
            if (originalMid == null || !originalMap.containsKey(originalMid)) {
                throw new ServiceException("商品 [" + bo.getPdtNamec() + "] 缺少 originalid，无法生成出库辅助表");
            }

            HhywWarehousem inItem = originalMap.get(originalMid);

            HhywCheckoutDetailBo detail = new HhywCheckoutDetailBo();
            // 出库明细绑定
            detail.setWarehsidO(warehouses.getWareHsId());
            detail.setWarehsmidO(bo.getWareHsMId());
            detail.setWarehsnoO(Convert.toLong(warehouses.getWareHsNo()));

            // 入库映射信息
            detail.setWarehsidI(inItem.getWareHsId());
            detail.setWarehsmidI(inItem.getWareHsMId());
            detail.setWarehsnoI(Convert.toLong(inItem.getWarehsno()));
            detail.setOriginalid(inItem.getWareHsId());
            detail.setOriginalsid(inItem.getWareHsMId());
            detail.setOrderno(inItem.getOrderno());
            detail.setOrdermid(inItem.getOrdermid());

            // 商品字段
            detail.setPdtid(bo.getPdtId());
            detail.setPdtno1(bo.getPdtno1());
            detail.setPdtnamec(bo.getPdtNamec());
            detail.setPdtnamee(bo.getPdtnamee());
            detail.setSpec(bo.getSpec());
            detail.setLotno(bo.getLotNo());
            detail.setUom(bo.getUOM());
            detail.setUomrate(bo.getUomrate());
            detail.setCbj(bo.getUnitCost());
            detail.setBhscbj(bo.getUnitCostNT());
            detail.setHsdj(bo.getHsdj());
            detail.setBhsdj(bo.getBhsdj());
            detail.setAtr(bo.getATRAmount());
            detail.setAmount(bo.getTransferamountout());
            detail.setAmountps(bo.getAmountps());
            detail.setYckSl(bo.getOutQnttyPiece1());
            detail.setYckJs(bo.getOutQnttyItem1());
            detail.setSckSl(bo.getOutFQnttyPiece1());
            detail.setSckJs(bo.getOutFQnttyItem1());

            // 主表字段
            detail.setYsFlag(warehouses.getYsFlag());
            detail.setYsDate(warehouses.getRecieveDate());
            detail.setFhFlag(warehouses.getFhFlag());
            detail.setFhDate(warehouses.getFhDate());
            detail.setWareloc(warehouses.getWareLoc());
            detail.setWarelocno(warehouses.getWareLocNo());
            detail.setCustno(warehouses.getCustNo());
            detail.setCustname(warehouses.getCustname());
            detail.setEmpid(warehouses.getEmpid());
            detail.setDeptid(warehouses.getDeptId());
            detail.setConamejc(warehouses.getConamejc());
            detail.setInvoiceno(warehouses.getPurchaseNo());
            detail.setTradetype(warehouses.getObjectno());
            detail.setCurrencycode(warehouses.getCurrencyCode());
            detail.setImpnoticsid(warehouses.getExpNoticsId());
            detail.setWarehscode(String.valueOf(warehouses.getWareHsType()));
            detail.setWarehscode1(inItem.getWarehscode());
            detail.setSysdate(sysdate);
            detail.setObjectno("SM17");
            detail.setImpnoticmid(inItem.getOrdermid());
            detail.setInvoiceno(warehouses.getExpNoticNo());
            detail.setImpordersid(inItem.getImpordersid());
            detailList.add(detail);
        }

        return detailList;
    }

    /**
     * 审批通过后回填
     * @param spf
     */
    @Override
    public void AuditPassHandle(spFileaudit spf) {
        Integer objid = spf.getObjid();         // 主表 ID
        String objectno = spf.getObjectno();    // 模块编号（PM07/PM08）
        String auditstatus = spf.getAuditstatus();

        if (objid == null || StrUtil.isBlank(objectno)) {
            return;
        }

        boolean approved = "Y".equalsIgnoreCase(auditstatus)
            || "Y1".equalsIgnoreCase(auditstatus)
            || "Y2".equalsIgnoreCase(auditstatus);

        boolean revoke = "UN".equalsIgnoreCase(auditstatus)
            || "UA".equalsIgnoreCase(auditstatus);

        Date now = DateUtil.date();
        Long auditorid = Convert.toLong(spf.getAuditman());

        // ========== 入库单 PM07 ==========
        if ("PM07".equalsIgnoreCase(objectno)) {
            baseMapper.update(
                null,
                Wrappers.<HhywWarehouses>lambdaUpdate()
                    .set(approved, HhywWarehouses::getAuditdate, now)
                    .set(approved, HhywWarehouses::getAuditorid, auditorid)
                    .set(HhywWarehouses::getAuditStatus, auditstatus)
                    .eq(HhywWarehouses::getWareHsId, Long.valueOf(objid))
            );

        }

        // ========== 出库单 PM08 ==========
        else if ("PM08".equalsIgnoreCase(objectno)) {
            baseMapper.update(
                null,
                Wrappers.<HhywWarehouses>lambdaUpdate()
                    .set(approved, HhywWarehouses::getAuditdate, now)
                    .set(approved, HhywWarehouses::getAuditorid, auditorid)
                    .set(HhywWarehouses::getAuditStatus, auditstatus)
                    .eq(HhywWarehouses::getWareHsId, Long.valueOf(objid))
            );

        }
    }


    @Override
    public boolean checkUser(Map<String, String> map) {


        String WareHsId = Convert.toStr(map.get("WareHsId"));
        if (ObjectUtil.isNull(WareHsId)){
            throw new ServiceException("请输入正确的发票号");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywWarehousesBo bo = new HhywWarehousesBo();
        bo.setWareHsId(Convert.toLong(WareHsId));

        TableDataInfo<HhywWarehousesVo> res = this.getImpcontractsList(loginUser.getEmployeeid().intValue(),bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }



}
