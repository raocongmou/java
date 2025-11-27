package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywWarehouseInventoryBo;
import org.dromara.system.domain.vo.HhywWarehouseInventoryVo;
import org.dromara.system.domain.HhywWarehouseInventory;
import org.dromara.system.mapper.HhywWarehouseInventoryMapper;
import org.dromara.system.service.IHhywWarehouseInventoryService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 入库单库存信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-19
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywWarehouseInventoryServiceImpl extends ServiceImpl<HhywWarehouseInventoryMapper, HhywWarehouseInventory> implements IHhywWarehouseInventoryService {

    private final HhywWarehouseInventoryMapper baseMapper;

    /**
     * 查询入库单库存信息
     *
     * @param WareHsNo 主键
     * @return 入库单库存信息
     */
    @Override
    public HhywWarehouseInventoryVo queryById(Long WareHsNo){
        return baseMapper.selectVoById(WareHsNo);
    }

    /**
     * 分页查询入库单库存信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 入库单库存信息分页列表
     */
    @Override
    public TableDataInfo<HhywWarehouseInventoryVo> queryPageList(HhywWarehouseInventoryBo bo, PageQuery pageQuery) {
        QueryWrapper<HhywWarehouseInventory> lqw = buildQueryWrapper(bo);
        Page<HhywWarehouseInventoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywWarehouseInventoryVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的入库单库存信息列表
     *
     * @param bo 查询条件
     * @return 入库单库存信息列表
     */
    @Override
    public List<HhywWarehouseInventoryVo> queryList(HhywWarehouseInventoryBo bo) {
            QueryWrapper<HhywWarehouseInventory> lqw = buildQueryWrapper(bo);
            String whereOr = ""; // 如果需要动态 whereOr，这里拼上。暂时可以为空字符串。
            return baseMapper.selectList(lqw, whereOr, bo);


    }

    private QueryWrapper<HhywWarehouseInventory> buildQueryWrapper(HhywWarehouseInventoryBo bo) {
        Map<String, Object> params = bo.getParams();

        QueryWrapper<HhywWarehouseInventory> lqw = Wrappers.query();
        lqw.like(bo.getWareLoc() != null, "b.wareloc", bo.getWareLoc());
        lqw.apply(bo.getInDate() !=null, "A.InDate <= {0}", bo.getInDate());
        lqw.eq(bo.getWareHsNo() != null, "A.WareHsNo", bo.getWareHsNo());
        lqw.eq(bo.getRelvContractno() != null, "A.RefNo", bo.getRelvContractno());
        lqw.eq(bo.getPurchaseNo() != null, "A.PurchaseNo", bo.getPurchaseNo());
        lqw.eq(bo.getDeptId() != null, "A.DeptId", bo.getDeptId());
        lqw.eq(bo.getSaleperson() != null, "A.saleperson", bo.getSaleperson());
        lqw.eq(bo.getEmployeeId() != null, "A.EmployeeId", bo.getEmployeeId());
        lqw.like(bo.getWareLoc() != null, "A.WareLoc", bo.getWareLoc());
        lqw.eq(bo.getEmpid() != null, "A.empid", bo.getEmpid());
        lqw.like(bo.getPdtNamec() != null, "C.PdtNamec", bo.getPdtNamec());
        lqw.like(bo.getRetchar1() != null, "A.refno1", bo.getRetchar1());
        lqw.like(bo.getProtocolno() != null, "d.protocolno", bo.getProtocolno());
        // 存货状态
//        lqw.eq(bo.getStockStatus() != null, "stockStatus", bo.getStockStatus());

        // 手动设置 stockStatus
        if (params.containsKey("stockStatus")) {
            bo.setStockStatus(Convert.toInt(params.get("stockStatus")));
        }
        if (params.containsKey("endrecieveDate")) {
            bo.setEndrecieveDate((Date) params.get("endrecieveDate"));
        }

        return lqw;
    }

    /**
     * 新增入库单库存信息
     *
     * @param bo 入库单库存信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywWarehouseInventoryBo bo) {
        HhywWarehouseInventory add = MapstructUtils.convert(bo, HhywWarehouseInventory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
//        if (flag) {
//            bo.setWareHsNo(add.getWareHsNo());
//        }
        return flag;
    }

    /**
     * 修改入库单库存信息
     *
     * @param bo 入库单库存信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywWarehouseInventoryBo bo) {
        HhywWarehouseInventory update = MapstructUtils.convert(bo, HhywWarehouseInventory.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywWarehouseInventory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除入库单库存信息信息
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
     * @param HhywWarehouseInventoryBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywWarehouseInventoryBo> HhywWarehouseInventoryBos) {
        List<HhywWarehouseInventory> HhywWarehouseInventorys = BeanUtil.copyToList(HhywWarehouseInventoryBos, HhywWarehouseInventory.class);
//        return baseMapper.saveBatchCom(HhywWarehouseInventorys);
        return false;
    }

    /**
     * 获取库存账查询列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<HhywWarehouseInventoryVo> getInventoryList(HhywWarehouseInventoryBo bo, PageQuery pageQuery) {
        QueryWrapper<HhywWarehouseInventory> lqw = buildQueryWrapper(bo);
        LoginUser loginUser = LoginHelper.getLoginUser();

        String whereOr = "";
        if (!LoginHelper.isSuperAdmin()) {
            lqw.apply("A.EmployeeId = {0}", loginUser.getEmployeeid());
        }
        Page<HhywWarehouseInventoryVo> inventoryVos = baseMapper.getInventoryList( pageQuery.build(), lqw,whereOr,bo);

        if (CollUtil.isEmpty(inventoryVos.getRecords())) {
            return TableDataInfo.build();
        }

        long current = inventoryVos.getCurrent(); // 当前页码
        long size = inventoryVos.getSize();       // 每页大小

        List<HhywWarehouseInventoryVo> list = inventoryVos.getRecords();
        for (int i = 0; i < list.size(); i++) {
            HhywWarehouseInventoryVo vo = list.get(i);

            // 计算行号 = (当前页 - 1) * 页大小 + 当前记录索引 + 1
            vo.setRowNo((int) ((current - 1) * size + i + 1));

            // 赋值 kcdays
            if (ObjectUtil.isNotEmpty(bo.getInDate()) && ObjectUtil.isNotEmpty(vo.getInDate())) {
                long between = DateUtil.between(bo.getInDate(), vo.getInDate(), DateUnit.DAY);
                vo.setKcdays(Convert.toBigDecimal(between, BigDecimal.ZERO));
            }
        }
        CommTools.clearStrBlank(inventoryVos.getRecords());
        if (ObjectUtil.isNotEmpty(bo.getInDate())){
            for (HhywWarehouseInventoryVo inventoryVo : inventoryVos.getRecords()) {
                //赋值kcdays为 bo.getInDate 和 inventoryVo。getIndate() 的差值
                Long between = DateUtil.between(bo.getInDate(), inventoryVo.getInDate(), DateUnit.DAY);
                inventoryVo.setKcdays(Convert.toBigDecimal(between, BigDecimal.ZERO));
            }
        }

        return TableDataInfo.build(inventoryVos);


    }

    /**
     * 获取详细信息
     *
     * @param WareHsId
     * @return
     */
    @Override
    public List<HhywWarehouseInventoryVo> queryByWareHsId(Long WareHsId) {
//
//        PageQuery pageQuery = new PageQuery();
//        pageQuery.setPageNum(1);
//        pageQuery.setPageSize(10);
//        pageQuery.setOrderByColumn("recieveDate");
//        pageQuery.setIsAsc("asc");
//
//        // 构造条件查询（如果有额外过滤可以添加）
//        QueryWrapper<HhywWarehouseInventory> wrapper = Wrappers.query();
//
////        // wareHsNo 转字符串
////        Long wareHsId = String.valueOf(wareHsId);
//
//        // whereOr 是附加SQL，如果需要你可以拼这里
//        String whereOr = "";
//
//        Page<HhywWarehouseInventoryVo> page = baseMapper.getInventoryList1(
//            pageQuery.build(), WareHsId, wrapper, whereOr
//        );
//
//        return TableDataInfo.build(page);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setOrderByColumn("recieveDate"); // 时间升序
        pageQuery.setIsAsc("asc");

        QueryWrapper<HhywWarehouseInventory> wrapper = Wrappers.query();
        String whereOr = "";

        // ✅ 不分页查询全量流水
        List<HhywWarehouseInventoryVo> records = baseMapper.getInventoryList1NoPage(
            pageQuery.build(), WareHsId, wrapper, whereOr
        );

        if (CollUtil.isNotEmpty(records)) {
            for (int i = 0; i < records.size(); i++) {
                records.get(i).setRowNo(i + 1);
            }

            // ✅ 入库数量映射
            Map<Long, BigDecimal> inQtyMap = buildInQtyMap(records);

            // ✅ 计算 jysl
            InventoryUtil.fillJyslByWarehsid(records, inQtyMap, this.baseMapper);

            // ✅ 最关键：这里再打印确认
            records.forEach(vo -> System.out.println("→ ioType=" + vo.getIoType() + " jysl=" + vo.getJysl()));
        }

        // ✅ 不用分页包装，直接返回原始列表
        return records;
    }
    public class InventoryUtil {

//        /**
//         * 按 warehsid 分组，动态填充每条记录的 jysl（结余数量）
//         */
//        public static void fillJyslByWarehsid(List<HhywWarehouseInventoryVo> list,
//                                              Map<Long, BigDecimal> warehsidToInQtyMap,
//                                              HhywWarehouseInventoryMapper baseMapper){
//
////            if (CollUtil.isEmpty(list)) return;
////
////            // 1. 按 warehsid 分组
////            Map<Long, List<HhywWarehouseInventoryVo>> groupByWarehsid = list.stream()
////                .filter(r -> r.getWareHsId() != null)
////                .collect(Collectors.groupingBy(HhywWarehouseInventoryVo::getWareHsId));
////
////            for (Map.Entry<Long, List<HhywWarehouseInventoryVo>> entry : groupByWarehsid.entrySet()) {
////                Long warehsid = entry.getKey();
////                List<HhywWarehouseInventoryVo> groupList = entry.getValue();
////
////                // 从传入的 Map 中获取总入库量
////                BigDecimal inQty = warehsidToInQtyMap.getOrDefault(warehsid, BigDecimal.ZERO);
////                BigDecimal remain = inQty;
////
////                //  按时间排序
////                groupList.sort(Comparator
////                    .comparing(HhywWarehouseInventoryVo::getRecieveDate, Comparator.nullsLast(Comparator.naturalOrder()))
////                    .thenComparing(HhywWarehouseInventoryVo::getRowNo, Comparator.nullsLast(Comparator.naturalOrder())));
////
////                for (HhywWarehouseInventoryVo vo : groupList) {
////                    //  无论入库还是出库都显示当前结余
////                    vo.setJysl(remain);
////
////                    // 出库记录扣减
////                    BigDecimal outQty = Optional.ofNullable(vo.getOutFQnttyPiece1()).orElse(BigDecimal.ZERO);
////                    remain = remain.subtract(outQty).max(BigDecimal.ZERO);
////                }
////            }
//            if (CollUtil.isEmpty(list)) return;
//
//            // 按 warehsid 分组
//            Map<Long, List<HhywWarehouseInventoryVo>> groupByWarehsid = list.stream()
//                .filter(r -> r.getWareHsId() != null)
//                .collect(Collectors.groupingBy(HhywWarehouseInventoryVo::getWareHsId));
//
//            for (Map.Entry<Long, List<HhywWarehouseInventoryVo>> entry : groupByWarehsid.entrySet()) {
//                Long warehsid = entry.getKey();
//                List<HhywWarehouseInventoryVo> groupList = entry.getValue();
//
//                // 优先从传入的汇总表中取入库总量
//                BigDecimal inQty = warehsidToInQtyMap.getOrDefault(warehsid, BigDecimal.ZERO);
//
//                if (inQty.compareTo(BigDecimal.ZERO) == 0) {
//                    // 兜底方式：当前列表中找入库记录 RecQnttyPiece 求和
//                    inQty = groupList.stream()
//                        .map(HhywWarehouseInventoryVo::getRecQnttyPiece)
//                        .filter(Objects::nonNull)
//                        .reduce(BigDecimal.ZERO, BigDecimal::add);
//                }
//
//// 若还为 0，可以再查数据库确认（如你建议）
//                if (inQty.compareTo(BigDecimal.ZERO) == 0) {
//                    inQty = Optional.ofNullable(baseMapper.selectInQtyByWarehsid(warehsid))
//                        .orElse(BigDecimal.ZERO);
//                }
//
//// 如果 Map 里没有，则兜底用本地统计
//                // 如果 Map 中没有入库总量，则仅统计“入库记录”中的 RecQnttyPiece 作为 inQty
//                if (inQty.compareTo(BigDecimal.ZERO) == 0) {
//                    // ✅ 更安全地识别“入库记录”
//                    inQty = groupList.stream()
//                        .filter(vo -> vo.getRecQnttyPiece() != null)
//                        .map(HhywWarehouseInventoryVo::getRecQnttyPiece)
//                        .filter(Objects::nonNull)
//                        .reduce(BigDecimal.ZERO, BigDecimal::add);
//                }
//
//
//                BigDecimal remain = inQty;
//
//
//                // 按时间 + 行号排序
//                groupList.sort(Comparator
//                    .comparing(HhywWarehouseInventoryVo::getRecieveDate, Comparator.nullsLast(Comparator.naturalOrder()))
//                    .thenComparing(HhywWarehouseInventoryVo::getRowNo, Comparator.nullsLast(Comparator.naturalOrder())));
//
//                for (HhywWarehouseInventoryVo vo : groupList) {
//                    // 设置当前记录的结余数量
//                    vo.setJysl(remain);
//
//                    // 设置备注
//                    String expNoticNo = Optional.ofNullable(vo.getExpNoticNo()).orElse("");
//                    String custName = Optional.ofNullable(vo.getCustname()).orElse("");
//                    if (vo.getRecQnttyPiece() != null) {
//                        vo.setRemark("发票号：" + expNoticNo);
//                    } else {
//                        vo.setRemark("发票号：" + expNoticNo + "，客户：" + custName);
//                    }
//
//                    // 出库记录才递减
//                    BigDecimal outQty = Optional.ofNullable(vo.getOutFQnttyPiece1()).orElse(BigDecimal.ZERO);
//                    remain = remain.subtract(outQty).max(BigDecimal.ZERO);
//                }
//            }
//        }
public static void fillJyslByWarehsid(List<HhywWarehouseInventoryVo> list,
                                      Map<Long, BigDecimal> warehsidToInQtyMap,
                                      HhywWarehouseInventoryMapper baseMapper) {
    if (CollUtil.isEmpty(list)) return;

    // 按 warehsid 分组
    // ✅ 按“入库源头”分组（入库自己，出库看 wareHsIdI）
    Map<Long, List<HhywWarehouseInventoryVo>> groupByWarehsid = list.stream()
        .filter(r -> r.getWareHsId() != null || r.getWareHsIdI() != null)
        .collect(Collectors.groupingBy(vo ->
            "出库".equals(vo.getIoType()) && vo.getWareHsIdI() != null
                ? vo.getWareHsIdI()
                : vo.getWareHsId()
        ));
    for (Map.Entry<Long, List<HhywWarehouseInventoryVo>> entry : groupByWarehsid.entrySet()) {
        Long warehsid = entry.getKey();
        List<HhywWarehouseInventoryVo> groupList = entry.getValue();

        // 初始为0，从0开始逐条递增或递减
        BigDecimal remain = BigDecimal.ZERO;

        groupList.sort(Comparator
            // ✅ 按时间升序（旧 → 新）
            .comparing(HhywWarehouseInventoryVo::getRecieveDate, Comparator.nullsLast(Comparator.naturalOrder()))
            // 同一天：入库排前
            .thenComparing(vo -> "入库".equals(vo.getIoType()) ? 0 : 1)
            // 最后按行号
            .thenComparing(HhywWarehouseInventoryVo::getRowNo, Comparator.nullsLast(Comparator.naturalOrder()))
        );
        System.out.println("=== 排序后 ===");
        groupList.forEach(v -> System.out.println(v.getIoType() + " | " + v.getRecieveDate()));


        int i = 1;
        for (HhywWarehouseInventoryVo vo : groupList) {
            BigDecimal rec = Optional.ofNullable(vo.getRecQnttyPiece()).orElse(BigDecimal.ZERO);
            BigDecimal out = Optional.ofNullable(vo.getOutFQnttyPiece1()).orElse(BigDecimal.ZERO);

            if ("入库".equals(vo.getIoType())) {
                remain = remain.add(rec);
            } else if ("出库".equals(vo.getIoType())) {
                remain = remain.subtract(out);
                if (remain.compareTo(BigDecimal.ZERO) < 0) remain = BigDecimal.ZERO;
            }

            // ✅ 在赋值后立刻写入
            vo.setJysl(remain);
          //设置备注
                    String expNoticNo = Optional.ofNullable(vo.getExpNoticNo()).orElse("");
                    String custName = Optional.ofNullable(vo.getCustname()).orElse("");
                    if (vo.getRecQnttyPiece() != null) {
                        vo.setRemark("发票号：" + expNoticNo);
                    } else {
                        vo.setRemark("发票号：" + expNoticNo + "，客户：" + custName);
                    }

            // ✅ 在 set 后打印
            System.out.printf("[%02d] ioType=%s, rec=%s, out=%s, jysl=%s%n",
                i++, vo.getIoType(), vo.getRecQnttyPiece(), vo.getOutFQnttyPiece1(), vo.getJysl());
        }
    }
}


    }
        public Map<Long, BigDecimal> buildInQtyMap(List<HhywWarehouseInventoryVo> records) {
            Set<Long> warehsidSet = records.stream()
                .map(HhywWarehouseInventoryVo::getWareHsId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            if (warehsidSet.isEmpty()) return Collections.emptyMap();

            String tenantId = LoginHelper.getTenantId();

            List<Map<String, Object>> resultList = baseMapper.sumInQtyByWarehsid(warehsidSet, tenantId);

            return resultList.stream()
                .filter(m -> m.get("warehsid") != null)
                .collect(Collectors.toMap(
                    m -> Convert.toLong(m.get("warehsid")),
                    m -> Convert.toBigDecimal(m.get("value"), BigDecimal.ZERO)
                ));
        }

}
