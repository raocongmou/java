package org.dromara.system.service;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.ErpImWareInRefOrderItem;
import org.dromara.system.domain.HhywCheckinStock;
import org.dromara.system.domain.HhywWarehousem;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.bo.HhywWarehousemBo;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.dromara.system.domain.condition.ImWareInRefOrderCondition;
import org.dromara.system.domain.form.ErpImWareOutRefOrderDto;
import org.dromara.system.mapper.HhywCheckinStockMapper;
import org.dromara.system.mapper.HhywImpnoticsMapper;
import org.dromara.system.service.impl.ErpWarehousemServiceImpl;
import org.dromara.system.service.impl.ErpWarehousesServiceImpl;
import org.dromara.system.service.impl.HhywWarehousemServiceImpl;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 *  出入库单据
 */
@Service
@DS("kingbase")
public class ErpImWarehousesService {

    private final HhywImpnoticsMapper hhywImpnoticsMapper;
    private final ErpWarehousesServiceImpl mainServiceImpl;
    private final ErpWarehousemServiceImpl detailServiceImpl;
    private final HhywCheckinStockMapper hhywCheckinStockMapper;
    private final HhywWarehousemServiceImpl hhywWarehousemServiceImpl;


    public ErpImWarehousesService(HhywImpnoticsMapper hhywImpnoticsMapper, ErpWarehousesServiceImpl mainServiceImpl, ErpWarehousemServiceImpl detailServiceImpl, HhywCheckinStockMapper hhywCheckinStockMapper,HhywWarehousemServiceImpl hhywWarehousemServiceImpl) {
        this.hhywImpnoticsMapper = hhywImpnoticsMapper;
        this.mainServiceImpl = mainServiceImpl;
        this.detailServiceImpl = detailServiceImpl;
        this.hhywCheckinStockMapper = hhywCheckinStockMapper;
        this.hhywWarehousemServiceImpl = hhywWarehousemServiceImpl;
    }

    /**
     * 入库单选择上游的单据， 进口到单
     * @param imWareInRefOrderCondition
     * @return
     */
    public TableDataInfo<ErpImWareInRefOrderItem> getWareInRefOrder(ImWareInRefOrderCondition imWareInRefOrderCondition) {
        /// TODO
        Page<ErpImWareInRefOrderItem> page1 = new Page<>(imWareInRefOrderCondition.getPageNum(), imWareInRefOrderCondition.getPageSize());
        Page<ErpImWareInRefOrderItem> page = hhywImpnoticsMapper.selectWareInRefOrder(page1, imWareInRefOrderCondition);
        return TableDataInfo.build(page);
    }

    /**
     *  出库单选择上游单据
     * @return
     */
    public TableDataInfo<ErpImWareInRefOrderItem> getWareOutRefOrder() {
        return null;
    }


    /**
     *  出库单验收
     * @param warehousesBo
     * @param detailList
     * @param userId
     */
    public void checkOut(HhywWarehousesBo warehousesBo, List<HhywWarehousemBo> detailList, Long userId) {
        Long wareHsId = Long.valueOf(warehousesBo.getWareHsId());
        if (Objects.isNull(wareHsId) || wareHsId <= 0) {
            throw new ServiceException("错误的出库单主表ID,不可为空。验收失败！");
        }
        HhywWarehouses dbWarehouses = mainServiceImpl.selectMain(wareHsId, userId, "PM08");
        if (Objects.isNull(dbWarehouses)) {
            throw new ServiceException("错误的出库单主表ID,没有对应的记录。验收失败！");
        }
        String auditStatus = dbWarehouses.getAuditStatus();
        if (!"Y".equals(auditStatus)) {
            throw new ServiceException("出库单的审批状态非审批同意，不可验收。验收失败！");
        }
        Long ysFlag = dbWarehouses.getYsFlag();
        if (1 == ysFlag) {
            throw new ServiceException("出库单已经验收，不可重复验收。验收失败！");
        }
        List<HhywWarehousem> hhywWarehousems = detailServiceImpl.selectDetail(wareHsId);
        if (CollectionUtil.size(detailList) != CollectionUtil.size(hhywWarehousems)) {
            throw new ServiceException("验收的商品明细和实际出库单的商品明细不一致!");
        }
        // 存放本次待验收的明细数据（用于辅助库存校验）
        List<HhywWarehousem> finalCheckedList = new ArrayList<>();
        List<HhywWarehousem> dbDetails = detailServiceImpl.selectDetail(wareHsId);
        for (HhywWarehousem dbItem : dbDetails) {
            Long wareHsMId = dbItem.getWareHsMId();

            // 找到对应验收数据
            HhywWarehousemBo input = detailList.stream()
                .filter(i -> Objects.equals(Convert.toLong(i.getWareHsMId()), wareHsMId))
                .findFirst()
                .orElseThrow(() -> new ServiceException(StrUtil.format(
                    "未找到子表ID={} 的验收数据", wareHsMId
                )));

            // 防止重复匹配（可选）
            long count = detailList.stream()
                .filter(i -> Objects.equals(Convert.toLong(i.getWareHsMId()), wareHsMId)).count();
            if (count > 1) {
                throw new ServiceException(StrUtil.format("子表ID={} 的验收数据重复 {} 次", wareHsMId, count));
            }

            // ========== 【校验①】本次实出不得超过应出 ==========
            BigDecimal shouldQty = Optional.ofNullable(dbItem.getOutQnttyPiece1()).orElse(BigDecimal.ZERO);
            BigDecimal shouldItem = Optional.ofNullable(dbItem.getOutQnttyItem1()).orElse(BigDecimal.ZERO);
            BigDecimal actualQty = Convert.toBigDecimal(input.getOutFQnttyPiece1(), BigDecimal.ZERO);
            BigDecimal actualItem = Convert.toBigDecimal(input.getOutFQnttyItem1(), BigDecimal.ZERO);

            if (actualQty.compareTo(shouldQty) > 0) {
                throw new ServiceException(StrUtil.format("商品 [{}] 的实出数量 [{}] 超过应出 [{}]",
                    dbItem.getPdtNamec(), actualQty, shouldQty));
            }
            if (actualItem.compareTo(shouldItem) > 0) {
                throw new ServiceException(StrUtil.format("商品 [{}] 的实出件数 [{}] 超过应出 [{}]",
                    dbItem.getPdtNamec(), actualItem, shouldItem));
            }

            // ========== 设置验收字段 ==========
            dbItem.setOutFQnttyPiece1(actualQty);
            dbItem.setOutFQnttyItem1(actualItem);
            finalCheckedList.add(dbItem);
        }

        // ========== 【校验②】累计实出不能超出入库明细 ==========
        validateCheckinStockLimit(finalCheckedList); // 下方实现

        // ========== 更新出库单及明细 ==========
        Date date = DateUtil.date();
        dbWarehouses.setOutdate(date);
        dbWarehouses.setCustodian(LoginHelper.getLoginUser().getEmployeeid());
        dbWarehouses.setTransFee(warehousesBo.getTransFee());
        dbWarehouses.setExtracharge(warehousesBo.getExtracharge());
        dbWarehouses.setIncidental(warehousesBo.getIncidental());
        dbWarehouses.setStorecharge(warehousesBo.getStorecharge());
        dbWarehouses.setRemark(warehousesBo.getRemark());
        dbWarehouses.setYsFlag(1L);

        detailServiceImpl.updateCheckOut(finalCheckedList);
        mainServiceImpl.updateCheckOut(dbWarehouses);

        refreshCheckinStockAfterCheckout(finalCheckedList); //回写checkin stock

        for (HhywWarehousem outItem : finalCheckedList) {
            Long originalid = outItem.getOriginalid(); // 对应入库明细ID
            if (originalid != null) {
                HhywWarehousem updateInRecord = new HhywWarehousem();
                updateInRecord.setWareHsMId(originalid);
                updateInRecord.setYsFlag(1L);
                updateInRecord.setYsDate(DateUtil.date());

                // 执行更新
                hhywWarehousemServiceImpl.updateById(updateInRecord);
            }
        }

    }

    private void validateCheckinStockLimit(List<HhywWarehousem> finalCheckedList) {
        // 1. 汇总本次出库验收数据
        Map<String, BigDecimal> currentQtyMap = new HashMap<>();
        Map<String, BigDecimal> currentItemMap = new HashMap<>();

        for (HhywWarehousem detail : finalCheckedList) {
            Long wareHsMId = detail.getOriginalid();   // 入库明细主键
            Long wareHsId  = detail.getOriginalsid();  // 入库主表主键
            if (wareHsMId == null || wareHsId == null) continue;

            String key = wareHsMId + "_" + wareHsId;
            BigDecimal qty = Optional.ofNullable(detail.getOutFQnttyPiece1()).orElse(BigDecimal.ZERO);
            BigDecimal item = Optional.ofNullable(detail.getOutFQnttyItem1()).orElse(BigDecimal.ZERO);
            currentQtyMap.merge(key, qty, BigDecimal::add);
            currentItemMap.merge(key, item, BigDecimal::add);
        }

        if (currentQtyMap.isEmpty()) return;

        // 2. 查询历史已验收出库数量
        Map<String, BigDecimal> historyQtyMap = hhywWarehousemServiceImpl.sumHistoryOutQty(currentQtyMap.keySet());
        Map<String, BigDecimal> historyItemMap = hhywWarehousemServiceImpl.sumHistoryOutItem(currentItemMap.keySet());

        for (String key : currentQtyMap.keySet()) {
            String[] parts = key.split("_");
            Long wareHsMId = Convert.toLong(parts[0]); // 入库明细主键
            Long wareHsId  = Convert.toLong(parts[1]); // 入库主表主键

            HhywCheckinStock stock = hhywCheckinStockMapper.selectOne(
                new LambdaQueryWrapper<HhywCheckinStock>()
                    .eq(HhywCheckinStock::getWarehsmid, wareHsMId)
                    .eq(HhywCheckinStock::getWarehsid, wareHsId)
                    .last("LIMIT 1")
            );
            if (stock == null) continue;

            BigDecimal srkSl = Optional.ofNullable(stock.getSrkSl()).orElse(BigDecimal.ZERO); // 实入数量
            BigDecimal srkJs = Optional.ofNullable(stock.getSrkJs()).orElse(BigDecimal.ZERO); // 实入件数

            BigDecimal historyQty  = historyQtyMap.getOrDefault(key, BigDecimal.ZERO);
            BigDecimal historyItem = historyItemMap.getOrDefault(key, BigDecimal.ZERO);
            BigDecimal currentQty  = currentQtyMap.get(key);
            BigDecimal currentItem = currentItemMap.get(key);

            if (historyQty.add(currentQty).compareTo(srkSl) > 0) {
                throw new ServiceException(StrUtil.format("商品出库数量累计超出！入库总 [{}]，已出 [{}]，本次 [{}]",
                    srkSl, historyQty, currentQty));
            }
            if (historyItem.add(currentItem).compareTo(srkJs) > 0) {
                throw new ServiceException(StrUtil.format("商品出库件数累计超出！入库总 [{}]，已出 [{}]，本次 [{}]",
                    srkJs, historyItem, currentItem));
            }
        }
    }

    public void refreshCheckinStockAfterCheckout(List<HhywWarehousem> checkoutDetails) {
        class Summary {
            BigDecimal qty = BigDecimal.ZERO;   // 数量（数量单位）
            BigDecimal piece = BigDecimal.ZERO; // 件数
        }

        // 1. 汇总本次出库实出数据
        Map<String, Summary> currentMap = new HashMap<>();
        for (HhywWarehousem detail : checkoutDetails) {
            Long wareHsMId = detail.getOriginalid();
            Long wareHsId = detail.getOriginalsid();
            if (wareHsMId == null || wareHsId == null) continue;

            String key = wareHsMId + "_" + wareHsId;
            BigDecimal qty = Optional.ofNullable(detail.getOutFQnttyItem1()).orElse(BigDecimal.ZERO);
            BigDecimal piece = Optional.ofNullable(detail.getOutFQnttyPiece1()).orElse(BigDecimal.ZERO);

            currentMap.computeIfAbsent(key, k -> new Summary());
            currentMap.get(key).qty = currentMap.get(key).qty.add(qty);
            currentMap.get(key).piece = currentMap.get(key).piece.add(piece);
        }

        if (currentMap.isEmpty()) return;

        // 2. 查询历史已验收出库数量和件数
        Map<String, BigDecimal> historyQtyMap = hhywWarehousemServiceImpl.sumHistoryOutQty(currentMap.keySet());
        Map<String, BigDecimal> historyItemMap = hhywWarehousemServiceImpl.sumHistoryOutItem(currentMap.keySet());

        // 3. 遍历并更新 checkin_stock
        for (Map.Entry<String, Summary> entry : currentMap.entrySet()) {
            String[] parts = entry.getKey().split("_");
            Long wareHsMId = Convert.toLong(parts[0]);
            Long wareHsId = Convert.toLong(parts[1]);

            Summary current = entry.getValue();
            BigDecimal currentQty = current.qty;
            BigDecimal currentPiece = current.piece;

            BigDecimal historyQty = historyQtyMap.getOrDefault(entry.getKey(), BigDecimal.ZERO);
            BigDecimal historyPiece = historyItemMap.getOrDefault(entry.getKey(), BigDecimal.ZERO);

            // 查询入库辅助记录
            HhywCheckinStock stock = hhywCheckinStockMapper.selectOne(
                new LambdaQueryWrapper<HhywCheckinStock>()
                    .eq(HhywCheckinStock::getWarehsmid, wareHsMId)
                    .eq(HhywCheckinStock::getWarehsid, wareHsId)
                    .last("LIMIT 1")
            );
            if (stock == null) continue;

            // 入库实入值
            BigDecimal srkSl = Optional.ofNullable(stock.getSrkSl()).orElse(BigDecimal.ZERO);
            BigDecimal srkJs = Optional.ofNullable(stock.getSrkJs()).orElse(BigDecimal.ZERO);

            // 历史已验收字段
            BigDecimal ckysSl = Optional.ofNullable(stock.getCkysSl()).orElse(BigDecimal.ZERO);
            BigDecimal ckysSl1 = Optional.ofNullable(stock.getCkysSl1()).orElse(BigDecimal.ZERO);
            BigDecimal ckysJs = Optional.ofNullable(stock.getCkysJs()).orElse(BigDecimal.ZERO);
            BigDecimal ckysJs1 = Optional.ofNullable(stock.getCkysJs1()).orElse(BigDecimal.ZERO);

            // 计算累计已出 = 历史 + 本次
            BigDecimal totalQty = historyQty.add(currentQty);
            BigDecimal totalPiece = historyPiece.add(currentPiece);

            // === 正确的结余计算 ===
            BigDecimal jySl = srkSl.subtract(totalQty).max(BigDecimal.ZERO);   // 数量结余
            BigDecimal jyJs = srkJs.subtract(totalPiece).max(BigDecimal.ZERO); // 件数结余

            // === 实出字段叠加 ===
            BigDecimal newCkysSl = ckysSl.add(currentQty);
            BigDecimal newCkysJs = ckysJs.add(currentPiece);

            // === 预出字段减少 ===
            BigDecimal newCkysSl1 = ckysSl1.subtract(currentQty).max(BigDecimal.ZERO);
            BigDecimal newCkysJs1 = ckysJs1.subtract(currentPiece).max(BigDecimal.ZERO);

            BigDecimal kydSl = jySl.subtract(newCkysSl1).max(BigDecimal.ZERO);
            BigDecimal kydJs = jyJs.subtract(newCkysJs1).max(BigDecimal.ZERO);

            // 回写字段
            stock.setCkysSl(newCkysSl);
            stock.setCkysSl1(newCkysSl1);
            stock.setJySl(jySl);
            stock.setKydSl(kydSl);

            stock.setCkysJs(newCkysJs);
            stock.setCkysJs1(newCkysJs1);
            stock.setJyJs(jyJs);
            stock.setKydJs(kydJs);

            stock.setYsFlag(1L);
            stock.setYsDate(DateUtil.date());

            hhywCheckinStockMapper.updateById(stock);
        }
    }

    /**
     *  出库单检索入库单的 数据
     * @param imWareInRefOrderCondition
     * @return
     */
    public TableDataInfo<ErpImWareOutRefOrderDto> getImwareOutRefOrder(ImWareInRefOrderCondition imWareInRefOrderCondition) {
        Page<ErpImWareOutRefOrderDto> erpImWareOutRefOrderDtoPage = mainServiceImpl.selectImWareOutRefOrder(imWareInRefOrderCondition);
        return TableDataInfo.build(erpImWareOutRefOrderDtoPage);
    }


}
