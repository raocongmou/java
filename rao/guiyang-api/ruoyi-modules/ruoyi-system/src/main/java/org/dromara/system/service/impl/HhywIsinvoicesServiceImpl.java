package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import org.apache.commons.lang.ObjectUtils;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.HhywImpinvSettlesBo;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.vo.HhywImpinvSettlesVo;
import org.dromara.system.mapper.HhywIsinvoicemMapper;
import org.dromara.system.service.IIeFilesuploadService;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywIsinvoicesBo;
import org.dromara.system.domain.vo.HhywIsinvoicesVo;
import org.dromara.system.mapper.HhywIsinvoicesMapper;
import org.dromara.system.service.IHhywIsinvoicesService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 国内销售开票主表Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-30
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywIsinvoicesServiceImpl extends ServiceImpl<HhywIsinvoicesMapper, HhywIsinvoices> implements IHhywIsinvoicesService {

    private final HhywIsinvoicesMapper baseMapper;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final HhywIsinvoicemMapper hhywisinvoicemMapper;
    private final IIeFilesuploadService ieFilesuploadService;

    /**
     * 查询国内销售开票主表
     *
     * @param docentry 主键
     * @return 国内销售开票
     */
    @Override
    public HhywIsinvoicesVo queryById(Long docentry){
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()){
            loginUser.setEmployeeid(1989L);
        }
        Long userid = loginUser.getEmployeeid();
        if (docentry == null) {
            throw new ServiceException("主键不能为空");
        }
        // 封装为 BO 条件对象（只查主键）
        HhywIsinvoicesBo bo = new HhywIsinvoicesBo();
        bo.setDocentry(Long.valueOf(docentry));

        // 创建分页查询对象，只查一条记录
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(1);

        // 调用分页查询，获取第一页第一条数据（含子表）
        TableDataInfo<HhywIsinvoicesVo> page = this.getSettlesList(Math.toIntExact(userid),bo, pageQuery);
        List<HhywIsinvoicesVo> rows = page.getRows();

        if (CollUtil.isEmpty(rows)) {
            throw new ServiceException("开票单不存在：" + docentry);
        }
        fillIsinvoicemList(rows);
        HhywIsinvoicesVo vo = rows.get(0);
        if (vo.getQuantity() != null) {
            vo.setQuantity(vo.getQuantity().setScale(2, RoundingMode.HALF_UP));
        }



        return rows.get(0);
    }

    /**
     * 分页查询国内销售开票主表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内销售开票商品表分页列表
     */
    @Override
    public TableDataInfo<HhywIsinvoicesVo> queryPageList(HhywIsinvoicesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywIsinvoices> lqw = buildQueryWrapper(bo);
        Page<HhywIsinvoicesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywIsinvoicesVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内销售开票主表
     *
     * @param bo 查询条件
     * @return 国内销售开票主表
     */
    @Override
    public List<HhywIsinvoicesVo> queryList(HhywIsinvoicesBo bo) {
        LambdaQueryWrapper<HhywIsinvoices> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywIsinvoices> buildQueryWrapper(HhywIsinvoicesBo bo) {
        Map<String, Object> params = bo.getParams();

      //  bo.setEmployeeId(Convert.toLong(params.get("EmployeeId")));
       // bo.setEmpId(Convert.toLong(params.get("empid")));
     //   bo.setEmpId(Convert.toLong(params.get("deptid")));
        LoginUser loginUser = LoginHelper.getLoginUser();
        String tenantId = loginUser.getTenantId();
        LambdaQueryWrapper<HhywIsinvoices> lqw = Wrappers.<HhywIsinvoices>lambdaQuery(HhywIsinvoices.class)
            .eq(StringUtils.isNotBlank(tenantId), HhywIsinvoices::getTenantId, tenantId);

        lqw.eq(bo.getDocentry() != null, HhywIsinvoices::getDocentry, bo.getDocentry());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywIsinvoices::getConamejc, bo.getConamejc());
        lqw.like(StringUtils.isNotBlank(bo.getISInvoiceNo()), HhywIsinvoices::getISInvoiceNo, bo.getISInvoiceNo());
        lqw.eq(StringUtils.isNotBlank(bo.getIsinvoiceloc()), HhywIsinvoices::getIsinvoiceloc, bo.getIsinvoiceloc());
        lqw.eq(bo.getInvoiceDate() != null, HhywIsinvoices::getInvoiceDate, bo.getInvoiceDate());
        lqw.eq(bo.getIssuedate() != null, HhywIsinvoices::getIssuedate, bo.getIssuedate());
        lqw.eq(StringUtils.isNotBlank(bo.getISNo()), HhywIsinvoices::getISNo, bo.getISNo());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceType()), HhywIsinvoices::getInvoiceType, bo.getInvoiceType());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderTypeNo()), HhywIsinvoices::getOrderTypeNo, bo.getOrderTypeNo());
        lqw.eq(StringUtils.isNotBlank(bo.getOrdertype()), HhywIsinvoices::getOrdertype, bo.getOrdertype());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorNo()), HhywIsinvoices::getVendorNo, bo.getVendorNo());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorId()), HhywIsinvoices::getVendorId, bo.getVendorId());
        lqw.like(StringUtils.isNotBlank(bo.getCoNameE()), HhywIsinvoices::getCoNameE, bo.getCoNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getReferenceNo()), HhywIsinvoices::getReferenceNo, bo.getReferenceNo());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), HhywIsinvoices::getTaxno, bo.getTaxno());
        lqw.eq(StringUtils.isNotBlank(bo.getAccountno()), HhywIsinvoices::getAccountno, bo.getAccountno());
        lqw.like(StringUtils.isNotBlank(bo.getBankname()), HhywIsinvoices::getBankname, bo.getBankname());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), HhywIsinvoices::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), HhywIsinvoices::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getExchRate() != null, HhywIsinvoices::getExchRate, bo.getExchRate());
//        lqw.like(bo.getTotalPrice() != null, HhywIsinvoices::getTotalPrice, bo.getTotalPrice());
        lqw.eq(bo.getTotalPriceA() != null, HhywIsinvoices::getTotalPriceA, bo.getTotalPriceA());
        lqw.eq(bo.getTotalPriceNt() != null, HhywIsinvoices::getTotalPriceNt, bo.getTotalPriceNt());
        lqw.eq(StringUtils.isNotBlank(bo.getTotalAmountW()), HhywIsinvoices::getTotalAmountW, bo.getTotalAmountW());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), HhywIsinvoices::getStatus, bo.getStatus());
        Long employeeId = bo.getEmployeeId();
        if (employeeId == null && params != null && params.get("employeeid") != null) {
            employeeId = Convert.toLong(params.get("employeeid"));
        }
        lqw.apply(employeeId != null, "h.EmployeeId = {0}", employeeId);
        lqw.like(bo.getSaleperson() != null, HhywIsinvoices::getSaleperson, bo.getSaleperson());
        lqw.eq(bo.getDeptId() != null, HhywIsinvoices::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getUserCommit()), HhywIsinvoices::getUserCommit, bo.getUserCommit());
      //  lqw.eq(bo.getEmpId() != null, HhywIsinvoices::getEmpId, bo.getEmpId());
        lqw.eq(StringUtils.isNotBlank(bo.getContrla()), HhywIsinvoices::getContrla, bo.getContrla());
        lqw.like(StringUtils.isNotBlank(bo.getISInvoiceNo1()), HhywIsinvoices::getISInvoiceNo1, bo.getISInvoiceNo1());
        lqw.eq(StringUtils.isNotBlank(bo.getISInvoiceNo2()), HhywIsinvoices::getISInvoiceNo2, bo.getISInvoiceNo2());
        lqw.eq(StringUtils.isNotBlank(bo.getISInvoiceNo3()), HhywIsinvoices::getISInvoiceNo3, bo.getISInvoiceNo3());
        lqw.eq(bo.getAuditorid() != null, HhywIsinvoices::getAuditorid, bo.getAuditorid());
        //lqw.eq(StringUtils.isNotBlank(bo.getAuditstatus()), HhywIsinvoices::getAuditstatus, bo.getAuditstatus());
        lqw.eq(bo.getAuditdate() != null, HhywIsinvoices::getAuditdate, bo.getAuditdate());
        lqw.eq(bo.getQuantity() != null, HhywIsinvoices::getQuantity, bo.getQuantity());
        lqw.eq(bo.getSysdate() != null, HhywIsinvoices::getSysdate, bo.getSysdate());
        lqw.eq(bo.getTaxAmount() != null, HhywIsinvoices::getTaxAmount, bo.getTaxAmount());
        // 优先使用 bo.getEmpId()，如果为空再尝试从 params 中取
        Long empId = bo.getEmpId();
        if (empId == null && params != null && params.get("empid") != null) {
            empId = Convert.toLong(params.get("empid"));
        }
        lqw.eq(empId != null, HhywIsinvoices::getEmpId, empId);
        Long deptId = bo.getDeptId();
        if (deptId == null && params != null && params.get("deptid") != null) {
            deptId = Convert.toLong(params.get("deptid"));
        }
        lqw.apply(deptId != null, "h.DeptId = {0}", deptId);

        Object auditstatusObj = params.get("auditstatus");
        if (auditstatusObj instanceof Collection<?> coll && CollUtil.isNotEmpty(coll)) {
            // 前端传数组：["Y","N"]
            lqw.in(HhywIsinvoices::getAuditstatus, coll);

        } else if (auditstatusObj instanceof String str && StrUtil.isNotBlank(str)) {
            if (str.contains(",")) {
                // 前端传逗号分隔字符串："Y,N"
                List<String> list = Arrays.stream(str.split(","))
                    .map(String::trim)
                    .filter(StrUtil::isNotBlank)
                    .toList();
                lqw.in(HhywIsinvoices::getAuditstatus, list);
            } else {
                // 前端传单个值："Y"
                lqw.eq(HhywIsinvoices::getAuditstatus, str.trim());
            }
        }
        Object statusObj = params.get("Status");
        if (statusObj instanceof Collection<?> coll && CollUtil.isNotEmpty(coll)) {
            // 例：前端传数组：["O", "C"]
            lqw.in(HhywIsinvoices::getStatus, coll);
        } else if (statusObj instanceof String str && StrUtil.isNotBlank(str)) {
            if (str.contains(",")) {
                // 例：前端传字符串："O,C"
                List<String> list = Arrays.stream(str.split(","))
                    .map(String::trim)
                    .filter(StrUtil::isNotBlank)
                    .toList();
                lqw.in(HhywIsinvoices::getStatus, list);
            } else {
                // 例：前端传单个值："O"
                lqw.eq(HhywIsinvoices::getStatus, str.trim());
            }
        }
        String orderno = Convert.toStr(params.get("orderno"));
        if (StrUtil.isNotBlank(orderno)) {
            lqw.apply("EXISTS (SELECT 1 FROM hhyw_ISInvoiceM m WHERE m.docentry = h.docentry AND m.orderno LIKE {0})", "%" + orderno + "%");
        }
        applyBetweenStr(lqw, bo.getBeginTotalPrice(), bo.getEndTotalPrice(), HhywIsinvoices::getTotalPrice);

        applyBetweenStr(lqw, params, "beginIssuedate", "endIssuedate", HhywIsinvoices::getIssuedate);
        applyBetweenStr(lqw, params, "beginInvoiceDate", "endInvoiceDate", HhywIsinvoices::getInvoiceDate);
        return lqw;
    }

    /**
     * 新增国内销售开票主表
     *
     * @param param 国内销售开票商品表
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywIsinvoicesVo insertByBo(JSONObject param) {
        // 1. 主表参数转对象
        HhywIsinvoices main = BeanUtil.toBean(param, HhywIsinvoices.class);
        if (main == null) {
            throw new ServiceException("结算单数据不能为空");
        }
        // 2. 编码规则生成 ISInvoiceNo（编码规则PM26）
        if (StrUtil.isBlank(main.getISInvoiceNo())){
            Object codeObj = commFuncServiceImpl.getNextObjno("PM26", "");
            String isinvoiceno = java.util.Objects.toString(codeObj, null);
            if (StrUtil.isBlank(isinvoiceno)) {
                throw new ServiceException("生成开票编号失败");
            }
            main.setISInvoiceNo(isinvoiceno);
        } else {
            // 校验是否重复
            long cnt = this.count(Wrappers.lambdaQuery(HhywIsinvoices.class)
                .eq(HhywIsinvoices::getISInvoiceNo, main.getISInvoiceNo()));
            if (cnt > 0) {
                throw new ServiceException("开票编号已存在：" + main.getISInvoiceNo());
            }
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        main.setEmpId(loginUser.getEmployeeid());  // 制单人
        main.setIssuedate(DateUtil.date());          // 制单日期
        main.setSysdate(DateUtil.date());          // 系统日期
        main.setDeptId(param.getLong("DeptId"));

        this.save(main);
        Long docentry = main.getDocentry();
        String ISInvoiceNo = main.getISInvoiceNo();


        JSONArray pdtArray = param.getJSONObject("isinvoicemList").getJSONArray("insertRecords");
        List<HhywIsinvoicem> pdtList = new ArrayList<>();
//        if (CollUtil.isNotEmpty(pdtArray)) {
//            List<HhywIsinvoicem> tempPdtList = pdtArray.toList(HhywIsinvoicem.class);
//            for (HhywIsinvoicem item : tempPdtList) {
//                item.setDocentry(docentry);
//                item.setISInvoiceNo(ISInvoiceNo);
//                item.setSysdate(DateUtil.date());
//                hhywisinvoicemMapper.insert(item);
//                pdtList.add(item);
//            }
        if (CollUtil.isNotEmpty(pdtArray)) {
            for (Object obj : pdtArray) {
                JSONObject json = (JSONObject) obj;

                //1. 移除非法主键（row_XXX），防止BeanUtil转换失败
                Object ismidObj = json.get("ISMId");
                if (ismidObj instanceof String str && str.startsWith("row_")) {
                    json.remove("ISMId");
                }

                //2. 强制转成实体类
                // 统一 key 大小写（首字母大写）
                JSONObject normalized = new JSONObject();
                for (String key : json.keySet()) {
                    String fixedKey = Character.toUpperCase(key.charAt(0)) + key.substring(1);
                    normalized.set(fixedKey, json.get(key));
                }

// 移除虚拟主键
                if (ismidObj instanceof String str && str.startsWith("row_")) {
                    normalized.remove("ISMId");
                }

                HhywIsinvoicem item = BeanUtil.toBean(normalized, HhywIsinvoicem.class);

                //3. 手动补充外键和系统字段
                item.setDocentry(docentry);
                item.setISInvoiceNo(ISInvoiceNo);
                item.setSysdate(DateUtil.date());

                // 4. 插入数据库
                hhywisinvoicemMapper.insert(item);
                pdtList.add(item);
            }
        }



        // === 汇总并更新主表 ===
        BigDecimal totalQuantity = BigDecimal.ZERO;
        BigDecimal totalSubSumValue = BigDecimal.ZERO;
        BigDecimal totalTaxAmount = BigDecimal.ZERO;
        BigDecimal totalTotalAmount = BigDecimal.ZERO;

        for (HhywIsinvoicem item : pdtList) {
            totalQuantity = totalQuantity.add((BigDecimal) ObjectUtils.defaultIfNull(item.getQuantity(), BigDecimal.ZERO));
            totalSubSumValue = totalSubSumValue.add((BigDecimal) ObjectUtils.defaultIfNull(item.getSubSumValue(), BigDecimal.ZERO));
            totalTaxAmount = totalTaxAmount.add((BigDecimal) ObjectUtils.defaultIfNull(item.getTaxtAmount(), BigDecimal.ZERO));
            totalTotalAmount = totalTotalAmount.add((BigDecimal) ObjectUtils.defaultIfNull(item.getTotalAmount(), BigDecimal.ZERO));
        }

        main.setQuantity(totalQuantity);
        main.setTotalPriceNt(totalSubSumValue);
        main.setTaxAmount(totalTaxAmount);
        main.setTotalPrice(totalTotalAmount);

        this.updateById(main);


        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(docentry);       // 绑定主键
                obj.setObjno(ISInvoiceNo);       // 绑定单号
                return obj;
            }, false);
            ieFilesuploadService.addall(ieFilesuploads);
        }

        HhywIsinvoicesVo vo = MapstructUtils.convert(main, HhywIsinvoicesVo.class);
        vo.setIsinvoicemList(pdtList); // 设置商品子表
        return vo;



    }

    /**
     * 修改国内销售开票主表
     *
     * @param param 国内销售开票主表
     * @return 是否修改成功
     */
    @Override
    public HhywIsinvoicesVo updateByBo(JSONObject param) {
        // 1. 主表字段转对象
        HhywIsinvoices main = BeanUtil.toBean(param, HhywIsinvoices.class);
        if (main == null || main.getDocentry() == null) {
            throw new ServiceException("结算单主键不能为空");
        }

        // 2. 查询数据库中原始记录
        HhywIsinvoices db = this.getById(main.getDocentry());
        if (db == null) {
            throw new ServiceException("未找到对应的结算单记录");
        }

        // 3. 更新主表字段（保留编号，防止被前端覆盖）
        main.setISInvoiceNo(db.getISInvoiceNo());
        main.setEmpId(db.getEmpId());
        this.updateById(main);
        main.setDeptId(param.getLong("DeptId"));

        Long docentry = main.getDocentry();
        String ISInvoiceNo = main.getISInvoiceNo();

        // ================= 子表处理 =================

        JSONObject sub = param.getJSONObject("isinvoicemList");

        // insert
        JSONArray insertArr = sub.getJSONArray("insertRecords");
        if (CollUtil.isNotEmpty(insertArr)) {
            for (Object obj : insertArr) {
                JSONObject json = (JSONObject) obj;

                // 标准化字段名：首字母大写 + 特殊字段修正
                Map<String, Object> fixedMap = new HashMap<>();
                for (String key : json.keySet()) {
                    String fixedKey = Character.toUpperCase(key.charAt(0)) + key.substring(1);
                    if ("Ismid".equalsIgnoreCase(key)) {
                        fixedKey = "ISMId"; // 精确映射数据库字段名
                    }
                    fixedMap.put(fixedKey, json.get(key));
                }

                HhywIsinvoicem item = BeanUtil.mapToBean(fixedMap, HhywIsinvoicem.class, false);
                item.setDocentry(docentry);
                item.setISInvoiceNo(ISInvoiceNo);
                item.setSysdate(DateUtil.date());

                hhywisinvoicemMapper.insert(item);
            }
        }

//        JSONArray updateArr = sub.getJSONArray("updateRecords");
//        if (CollUtil.isNotEmpty(updateArr)) {
//            for (Object obj : updateArr) {
//                JSONObject json = (JSONObject) obj;
//
//                // 1. 修正主键字段名 ismid → ISMId
//                if (json.containsKey("ismid") && !json.containsKey("ISMId")) {
//                    json.set("ISMId", json.get("ismid"));
//                    json.remove("ismid");
//                }
//
//                // 2. 统一字段首字母大写（unitCost → UnitCost）
//                Map<String, Object> fixedMap = new HashMap<>();
//                for (String key : json.keySet()) {
//                    String fixedKey = Character.toUpperCase(key.charAt(0)) + key.substring(1);
//                    fixedMap.put(fixedKey, json.get(key));
//                }
//
//                // 3. 转实体类
//                HhywIsinvoicem item = BeanUtil.mapToBean(fixedMap, HhywIsinvoicem.class, false);
//                item.setDocentry(docentry);  // 保证外键一致
//                item.setISInvoiceNo(ISInvoiceNo);
//
//                // 4. 调用更新
//                hhywisinvoicemMapper.updateById(item);
//            }
//        }
        JSONArray updateArr = sub.getJSONArray("updateRecords");
        if (CollUtil.isNotEmpty(updateArr)) {
            for (Object obj : updateArr) {
                JSONObject json = (JSONObject) obj;

                // 0. 移除错误字段 ISMId（防止前端误传）
                json.remove("ISMId");

                // 1. 主键修正：ismid → ISMId（从 json 中取出）
                if (json.containsKey("ismid")) {
                    json.set("ISMId", json.get("ismid"));
                    json.remove("ismid");
                } else {
                    throw new ServiceException("更新记录缺少主键 ismid");
                }

                // 2. 字段映射统一处理（首字母大写）
                Map<String, Object> fixedMap = new HashMap<>();
                for (String key : json.keySet()) {
                    String fixedKey = Character.toUpperCase(key.charAt(0)) + key.substring(1);
                    fixedMap.put(fixedKey, json.get(key));
                }

                // 3. 转实体类
                HhywIsinvoicem item = BeanUtil.mapToBean(fixedMap, HhywIsinvoicem.class, false);
                item.setDocentry(docentry);
                item.setISInvoiceNo(ISInvoiceNo);

                // 4. 更新操作
                hhywisinvoicemMapper.updateById(item);
            }
        }



        // delete
        JSONArray removeArr = sub.getJSONArray("removeRecords");
        if (CollUtil.isNotEmpty(removeArr)) {
            List<Long> removeIds = removeArr.stream()
                .map(obj -> ((JSONObject) obj).getLong("ismid"))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(removeIds)) {
                hhywisinvoicemMapper.deleteBatchIds(removeIds);
            }
        }

        // ================= 附件处理 =================

        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(
            param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"),
            IeFilesuploadBo.class
        );
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(docentry);       // 绑定主键
                obj.setObjno(ISInvoiceNo);       // 绑定单号
                return obj;
            }, false);
            ieFilesuploadService.addall(ieFilesuploads);
        }

        // ================= 返回封装 =================

        HhywIsinvoicesVo vo = MapstructUtils.convert(main, HhywIsinvoicesVo.class);
        List<HhywIsinvoicem> newList = hhywisinvoicemMapper.selectList(
            Wrappers.lambdaQuery(HhywIsinvoicem.class).eq(HhywIsinvoicem::getDocentry, docentry)
        );
        vo.setIsinvoicemList(newList);
        // ========== 汇总字段处理 ==========

        BigDecimal totalQuantity = BigDecimal.ZERO;
        BigDecimal totalSubSumValue = BigDecimal.ZERO;
        BigDecimal totalTaxtAmount = BigDecimal.ZERO;
        BigDecimal totalTotalAmount = BigDecimal.ZERO;

        for (HhywIsinvoicem item : newList) {
            totalQuantity = totalQuantity.add(
                (BigDecimal) ObjectUtils.defaultIfNull(item.getQuantity(), BigDecimal.ZERO)
            );
            totalSubSumValue = totalSubSumValue.add(
                (BigDecimal) ObjectUtils.defaultIfNull(item.getSubSumValue(), BigDecimal.ZERO)
            );
            totalTaxtAmount = totalTaxtAmount.add(
                (BigDecimal) ObjectUtils.defaultIfNull(item.getTaxtAmount(), BigDecimal.ZERO) // 注意拼写
            );
            totalTotalAmount = totalTotalAmount.add(
                (BigDecimal) ObjectUtils.defaultIfNull(item.getTotalAmount(), BigDecimal.ZERO)
            );
        }

// 回写主表
        main.setQuantity(totalQuantity);
        main.setTotalPriceNt(totalSubSumValue);
        main.setTaxAmount(totalTaxtAmount);
        main.setTotalPrice(totalTotalAmount);

// 更新主表（汇总字段）
        this.updateById(main);

        vo.setQuantity(totalQuantity);
        vo.setTotalPriceNt(totalSubSumValue);
        vo.setTaxAmount(totalTaxtAmount);
        vo.setTotalPrice(totalTotalAmount);

        return vo;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywIsinvoices entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内销售开票商品表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
//        if(isValid){
//            //TODO 做一些业务上的校验,判断是否需要校验
//        }
//        return baseMapper.deleteByIds(ids) > 0;
        if (CollUtil.isEmpty(ids)) {
            return true;
        }

        if (Boolean.TRUE.equals(isValid)) {
            // TODO 可以在此处做是否允许删除的业务校验，比如审批状态判断等
        }

        // 1. 先删除子表（通过 docentry 外键）
        LambdaQueryWrapper<HhywIsinvoicem> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.in(HhywIsinvoicem::getDocentry, ids);
        hhywisinvoicemMapper.delete(queryWrapper);

        // 2. 删除主表
        return this.removeByIds(ids);
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HhywIsinvoicesBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywIsinvoicesBo> HhywIsinvoicesBos) {
        List<HhywIsinvoices> HhywIsinvoicess = BeanUtil.copyToList(HhywIsinvoicesBos, HhywIsinvoices.class);
        return baseMapper.saveBatchCom(HhywIsinvoicess);
    }


    /**
     * 权限控制 - 结算单
     */
    @Override
    public TableDataInfo<HhywIsinvoicesVo> getSettlesList(int userid, HhywIsinvoicesBo bo, PageQuery pageQuery) {
        // 模块标识：结算单
        String objectno = "PM26";

        // 业务员数据权限 (合作方ID + 业务员ID)
        String sd01 = commFuncServiceImpl.getDatashareSyntax(objectno, userid, "h.EmployeeId", "h.saleperson");//业务员
        // 部门/公司权限
        String iniQuerySyntax1 = commFuncServiceImpl.getIniQuerySyntax1(objectno);

        String field = "";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        // 构造 Wrapper
        LambdaQueryWrapper<HhywIsinvoices>isinvoicesLambdaQueryWrapper = buildQueryWrapper(bo);

        LoginUser loginUser = LoginHelper.getLoginUser();
        if (!StrUtil.equals("inner", loginUser.getSqlserverusertype())) {
            // 如果有额外逻辑，可以写在这里，比如非 inner 用户再做限制
            // sd01 = StrUtil.format("(hhyw_impinv_settles.employeeid = {} or hhyw_impinv_settles.empid = {})",
            isinvoicesLambdaQueryWrapper.eq(HhywIsinvoices::getEmployeeId, loginUser.getEmployeeid());
        }

        // 数据权限拼接
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
//            sd01 = StrUtil.format("(v_ie_invoices.EmployeeId = {} or v_ie_invoices.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());

        }

        //数据权限
        if (StrUtil.isNotBlank(isinvoicesLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            //    whereOr = StrUtil.replace(sd01, "IE_INVOICES", "v_ie_invoices");
        } else {
            //没有查询条件  一般情况下

          //  whereOr = StrUtil.replace(StrUtil.format("{} AND {} AND {}", "UPPER ( hhyw_isinvoices.auditstatus ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", StrUtil.trim(iniQuerySyntax1), sd01), "hhyw_isinvoices", "hhyw_isinvoices");
        }

        // 调用分页查询

        Page<HhywIsinvoicesVo> isinvoicesVo = baseMapper.selectVoPageEx(field, whereOr, pageQuery.build(), bo, isinvoicesLambdaQueryWrapper);
        List<HhywIsinvoicesVo> records = isinvoicesVo.getRecords();
        CommTools.clearStrBlank(records);

        if (CollUtil.isEmpty(records)) {
            return TableDataInfo.build();
        }
        //子表
        fillIsinvoicemList(records);
        //子表订单号
        for (HhywIsinvoicesVo vo : records) {
            List<HhywIsinvoicem> itemList = vo.getIsinvoicemList();
            if (CollUtil.isNotEmpty(itemList)) {
                String firstOrderno = itemList.get(0).getOrderno();
                vo.setOrderno(firstOrderno); // 设置到主表VO
            }
        }
        return TableDataInfo.build(isinvoicesVo);
    }

    /**
     * 审批通过后回写
     * @param spf
     */
    @Override
    public void AuditPassHandle(spFileaudit spf) {
        if (spf == null || spf.getObjid() == null || spf.getAuditman() == null) {
            return;
        }

        Long docentry = Long.valueOf(spf.getObjid());     // 审批的对象主键
        Long auditorId = Long.valueOf(spf.getAuditman()); // 审批人 ID

        // 构造实体，回写审批人和时间
        HhywIsinvoices update = new HhywIsinvoices();
        update.setDocentry(docentry);           // 主键字段必须正确
        update.setAuditorid(Long.valueOf(auditorId));
        update.setAuditdate(new Date());


        this.updateById(update);
    }

    /**
     * 子表商品表回填
     * @param records
     */
    private void fillIsinvoicemList(List<HhywIsinvoicesVo> records) {
        if (CollUtil.isEmpty(records)) return;

        List<Long> docentryList = records.stream()
            .map(HhywIsinvoicesVo::getDocentry) // 根据主表 ID
            .filter(Objects::nonNull)
            .collect(Collectors.toList());

        if (CollUtil.isEmpty(docentryList)) return;

        List<HhywIsinvoicem> subList = hhywisinvoicemMapper.selectListByDocentryList(docentryList);
        Map<Long, List<HhywIsinvoicem>> groupMap = subList.stream()
            .collect(Collectors.groupingBy(HhywIsinvoicem::getDocentry)); // 用 docentry 关联

        for (HhywIsinvoicesVo vo : records) {
            List<HhywIsinvoicem> itemList = groupMap.getOrDefault(vo.getDocentry(), Collections.emptyList());
            // 对每个子项做小数点保留处理
            for (HhywIsinvoicem item : itemList) {
                if (item.getUnitCostNt() != null) {
                    item.setUnitCostNt(item.getUnitCostNt().setScale(2, RoundingMode.HALF_UP));
                }
                if (item.getUnitCost() != null) {
                    item.setUnitCost(item.getUnitCost().setScale(2, RoundingMode.HALF_UP));
                }
            }

            vo.setIsinvoicemList(itemList);

        }


    }

    /**
     * 日期
     * @param wrapper
     * @param params
     * @param beginKey
     * @param endKey
     * @param column
     * @param <T>
     */

    public static <T> void applyBetweenStr(LambdaQueryWrapper<T> wrapper, Map<String, Object> params,
                                           String beginKey, String endKey,
                                           SFunction<T, ?> column) {
        String beginStr = Convert.toStr(params.get(beginKey));
        String endStr = Convert.toStr(params.get(endKey));
        if (StrUtil.isNotBlank(beginStr) && StrUtil.isNotBlank(endStr)) {
            // 补全时间部分（如果只传了日期）
            if (beginStr.length() == 10) {
                beginStr += " 00:00:00";
            }
            if (endStr.length() == 10) {
                endStr += " 23:59:59";
            }
            wrapper.between(column, beginStr, endStr);
        } else if (StrUtil.isNotBlank(beginStr)) {
            if (beginStr.length() == 10) {
                beginStr += " 00:00:00";
            }
            wrapper.ge(column, beginStr);
        } else if (StrUtil.isNotBlank(endStr)) {
            if (endStr.length() == 10) {
                endStr += " 23:59:59";
            }
            wrapper.le(column, endStr);
        }
    }

    public static <T> void applyBetweenStr(LambdaQueryWrapper<T> lqw,
                                           Object begin,
                                           Object end,
                                           SFunction<T, ?> column) {
        if (begin != null && end != null) {
            lqw.between(column, begin, end);
        } else if (begin != null) {
            lqw.ge(column, begin);
        } else if (end != null) {
            lqw.le(column, end);
        }
    }


    /**
     *
     * @param map
     * @return
     */
    @Override
    public boolean checkUser(Map<String, String> map) {


        String docentry = Convert.toStr(map.get("docentry"));
        if (ObjectUtil.isNull(docentry)){
            throw new ServiceException("请输入正确的发票号");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (loginUser == null || loginUser.getEmployeeid() == null) {
            throw new ServiceException("无法获取当前用户信息");
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywIsinvoicesBo bo = new HhywIsinvoicesBo();
        bo.setDocentry(Convert.toLong(docentry));

        TableDataInfo<HhywIsinvoicesVo> res = this.getSettlesList(Convert.toInt(loginUser.getEmployeeid()), bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }



}
