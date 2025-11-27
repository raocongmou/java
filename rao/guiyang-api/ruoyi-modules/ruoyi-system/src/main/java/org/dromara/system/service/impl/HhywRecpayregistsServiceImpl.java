package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.HhywFinancesummaryBo;
import org.dromara.system.domain.bo.HhywRecpayregistmBo;
import org.dromara.system.domain.vo.HhywRecpayregistmVo;
import org.dromara.system.mapper.*;
import org.dromara.system.service.IAcctExchangerateService;
import org.dromara.system.service.IHhywRecpayregistmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywRecpayregistsBo;
import org.dromara.system.domain.vo.HhywRecpayregistsVo;
import org.dromara.system.service.IHhywRecpayregistsService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 收款登记Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywRecpayregistsServiceImpl extends ServiceImpl<HhywRecpayregistsMapper, HhywRecpayregists> implements IHhywRecpayregistsService {

    private final HhywRecpayregistsMapper baseMapper;
    private final HhywRecpayregistmMapper hhywRecpayregistmMapper;
    private final IAcctExchangerateService exchangeRateService;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final IHhywRecpayregistmService hhywRecpayregistmService;
    private final HhywImpcontractsMapper hhywImpcontractsMapper;
    private final VEmpMapper vempmapper;
    private final VAdminMapper vadminMapper;
    private final HhywFinancesummaryMapper hhywFinancesummaryMapper;

    /**
     * 查询收款登记
     *
     * @param rano 主键
     * @return 收款登记
     */
    @Override
    @Transactional(readOnly = true)
    public  Map<String, Object> queryById(String rano){

        if (StrUtil.isBlank(rano)) {
            throw new ServiceException("收款编号不能为空");
        }

        // 复用分页查询逻辑
        HhywRecpayregistsBo bo = new HhywRecpayregistsBo();
        bo.setRano(rano);

        PageQuery pq = new PageQuery();
        pq.setPageNum(1);
        pq.setPageSize(-1);

        TableDataInfo<HhywRecpayregistsVo> page = queryPageList(bo, pq);
        List<HhywRecpayregistsVo> rows = page.getRows();

        if (rows == null || rows.isEmpty()) {
            throw new ServiceException("收款单不存在：" + rano);
        }

        // 构建返回结构
        HhywRecpayregistsVo vo = rows.get(0);
        if (vo.getAcctorid() != null) {
            VEmp emp = vempmapper.selectOne(
                Wrappers.<VEmp>lambdaQuery()
                    .eq(VEmp::getEmployeeid, vo.getAcctorid())
            );
            if (emp != null) {
                vo.setAcctorname(emp.getEmployeename());
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("HhywRecpayregists", vo);
        result.put("HhywRecpayregistm", vo.getDetails());

        return result;

    }

    /**
     * 分页查询收款登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 收款登记分页列表
     */
    @Override
    @Transactional(readOnly = true)
    public TableDataInfo<HhywRecpayregistsVo> queryPageList(HhywRecpayregistsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywRecpayregists> lqw = buildQueryWrapper(bo);
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (!LoginHelper.isSuperAdmin()) {
            lqw.apply("h.employeeid = {0}", loginUser.getEmployeeid());
        }
        Page<HhywRecpayregistsVo> result = baseMapper.selectVoPageEx(pageQuery.build(), bo, lqw);
        List<HhywRecpayregistsVo> listre = result.getRecords();


        if (listre != null && !listre.isEmpty()) {
            // 批量查子表
            List<String> ranos = listre.stream().map(HhywRecpayregistsVo::getRano).toList();
            List<HhywRecpayregistmVo> allDetails =  baseMapper.selectDetailsByRanos(ranos);

            // 1. 先收集所有 empid / salesperson
            Set<Long> empIds = allDetails.stream()
                .flatMap(d -> Stream.of(
                    Convert.toLong(d.getEmployeeid()),
                    Convert.toLong(d.getEmpid()),
                    Convert.toLong(d.getSaleperson())
                ))
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());


            // 2. 一次性查 v_emp 表
            Map<Long, String> empNameMap = new HashMap<>();
            Map<Long, String> empNoMap = new HashMap<>();
            Map<Long, String> empDeptMap = new HashMap<>();


            if (!empIds.isEmpty()) {
                List<VEmp> emps = vempmapper.selectList(
                    Wrappers.<VEmp>lambdaQuery().in(VEmp::getEmployeeid, empIds)
                );

                empNameMap = emps.stream().collect(Collectors.toMap(
                    e -> Long.valueOf(e.getEmployeeid()),
                    VEmp::getEmployeename
                ));

            }


// 3. 回填 employeeName / salespersonName 字段
            for (HhywRecpayregistmVo detail : allDetails) {
                if (detail.getEmpid() != null) {
                    detail.setEmpname(empNameMap.get(detail.getEmpid()));
                }
            }



            Set<String> ordernos = allDetails.stream()
                .map(HhywRecpayregistmVo::getOrderno)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toSet());

            Map<String, Map<String, Object>> contractMap = new HashMap<>();
            if (CollUtil.isNotEmpty(ordernos)) {
                List<Map<String, Object>> contractInfoList = hhywRecpayregistmMapper.selectContractWithNamesByOrdernos(ordernos);
                for (Map<String, Object> row : contractInfoList) {
                    String orderno = Convert.toStr(row.get("orderno"));
                    contractMap.put(orderno, row);
                }
            }


            for (HhywRecpayregistmVo detail : allDetails) {
                Map<String, Object> contract = contractMap.get(detail.getOrderno());
                if (contract != null) {
                    detail.setEmployeeNo(Convert.toStr(contract.get("employeeNo")));     // 合作方编码
                    detail.setEmployeeName(Convert.toStr(contract.get("employeeName"))); // 合作方名称
                    detail.setSalespersonName(Convert.toStr(contract.get("salespersonName")));
                    detail.setEmployeeid(Convert.toLong(contract.get("employeeid")));

                }
            }


            Map<String, List<HhywRecpayregistmVo>> map =
                allDetails.stream().collect(Collectors.groupingBy(HhywRecpayregistmVo::getRano));

            for (HhywRecpayregistsVo vo : listre) {
                List<HhywRecpayregistmVo> details = map.getOrDefault(vo.getRano(), Collections.emptyList());
                vo.setDetails(details);

                if (CollUtil.isNotEmpty(details)) {
                    String orderno = details.get(0).getOrderno(); // 取第一条明细的订单号
                    Map<String, Object> contract = contractMap.get(orderno);
                    if (contract != null) {
                        vo.setSaleperson(String.valueOf(Convert.toLong(contract.get("saleperson"))));
                        vo.setSalepersonname(Convert.toStr(contract.get("salespersonName")));
                    }
                }
            }
            Set<Long> acctorIds = listre.stream()
                .map(vo -> Convert.toLong(vo.getAcctorid()))
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

// 查询 nickname（确认人姓名）
// 你可以建一个 VAdmin 实体类：包含 userid, nickname
            Map<Integer, String> acctorNameMap = new HashMap<>();
            if (CollUtil.isNotEmpty(acctorIds)) {
                List<VAdmin> adminList = TenantHelper.ignore(() ->
                    vadminMapper.selectList(Wrappers.<VAdmin>lambdaQuery().in(VAdmin::getUserid, acctorIds))
                );
                acctorNameMap = adminList.stream().collect(Collectors.toMap(
                    VAdmin::getUserid,
                    VAdmin::getNickname
                ));
            }

// 回填确认人 acctorname
            for (HhywRecpayregistsVo vo : listre) {
                if (vo.getAcctorid() != null) {
                    vo.setAcctorname(acctorNameMap.get(vo.getAcctorid()));
                }
            }


            //去除字符串属性的前后空格
            //CommTools.clearStrBlank(listre);原先
            CommTools.clearStrBlank(listre);
            for (var vo : listre) CommTools.clearStrBlank(vo.getDetails());
        }
        return TableDataInfo.build(result);


    }

    /**
     * 查询符合条件的收款登记列表
     *
     * @param bo 查询条件
     * @return 收款登记列表
     */
    @Override
    public List<HhywRecpayregistsVo> queryList(HhywRecpayregistsBo bo) {
        LambdaQueryWrapper<HhywRecpayregists> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywRecpayregists> buildQueryWrapper(HhywRecpayregistsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywRecpayregists> lqw = Wrappers.lambdaQuery();
//        lqw.eq(StringUtils.isNotBlank(bo.getRano()), HhywRecpayregists::getRano, bo.getRano());
        if (StringUtils.isNotBlank(bo.getRano())) {
            lqw.apply("h.rano LIKE {0}", "%" + bo.getRano() + "%");
        }
        lqw.eq(StringUtils.isNotBlank(bo.getPaymentcono()), HhywRecpayregists::getPaymentcono, bo.getPaymentcono());
      //  lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywRecpayregists::getCurrencycode, bo.getCurrencycode());
        if (StringUtils.isNotBlank(bo.getCurrencycode())) {
            lqw.apply("h.currencycode = {0}", bo.getCurrencycode());
        }
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywRecpayregists::getRemark, bo.getRemark());
        lqw.eq(bo.getDocentry() != null, HhywRecpayregists::getDocentry, bo.getDocentry());
     //   lqw.eq(bo.getDeptid() != null, HhywRecpayregists::getDeptid, bo.getDeptid());
      //  lqw.eq(bo.getEmployeeid() != null, HhywRecpayregists::getEmployeeid, bo.getEmployeeid());
        if (bo.getEmployeeid() != null) {
            lqw.apply("h.employeeid = {0}", bo.getEmployeeid());
        }
        BigDecimal begin = bo.getBeginTotalamntfeesum();
        BigDecimal end = bo.getEndTotalamntfeesum();

        if (begin != null && end != null) {
            // 自动交换，避免查不出数据
            if (begin.compareTo(end) > 0) {
                BigDecimal temp = begin;
                begin = end;
                end = temp;
            }
            // 使用 >= 和 <= 包含边界值
            lqw.apply("h.amntfeesum >= {0} AND h.amntfeesum <= {1}", begin, end);
        } else if (begin != null) {
            lqw.apply("h.amntfeesum > {0}", begin); // 或 >= 根据需求
        } else if (end != null) {
            lqw.apply("h.amntfeesum < {0}", end); // 或 <= 根据需求
        }


        lqw.eq(StringUtils.isNotBlank(bo.getComform()), HhywRecpayregists::getComform, bo.getComform());
        lqw.eq(bo.getRecdate() != null, HhywRecpayregists::getRecdate, bo.getRecdate());
        lqw.eq(bo.getAcctorid() != null, HhywRecpayregists::getAcctorid, bo.getAcctorid());
        lqw.eq(bo.getFlag1() != null, HhywRecpayregists::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywRecpayregists::getFlag2, bo.getFlag2());
        lqw.eq(bo.getSysdate() != null, HhywRecpayregists::getSysdate, bo.getSysdate());
        lqw.eq(StringUtils.isNotBlank(bo.getPaymentco()), HhywRecpayregists::getPaymentco, bo.getPaymentco());

        // 日期区间
        if (params != null) {
            String beginIssuedate = Convert.toStr(params.get("beginissuedate"));
            String endIssuedate = Convert.toStr(params.get("endissuedate"));
            if (StrUtil.isNotBlank(beginIssuedate) && StrUtil.isNotBlank(endIssuedate)) {
                lqw.between(HhywRecpayregists::getIssuedate, beginIssuedate, endIssuedate);
            } else if (StrUtil.isNotBlank(beginIssuedate)) {
                lqw.ge(HhywRecpayregists::getIssuedate, beginIssuedate);
            } else if (StrUtil.isNotBlank(endIssuedate)) {
                lqw.le(HhywRecpayregists::getIssuedate, endIssuedate);
            }

            String beginRecdate = Convert.toStr(params.get("beginrecdate"));
            String endRecdate = Convert.toStr(params.get("endrecdate"));
            if (StrUtil.isNotBlank(beginRecdate) && StrUtil.isNotBlank(endRecdate)) {
                lqw.between(HhywRecpayregists::getRecdate, beginRecdate, endRecdate);
            } else if (StrUtil.isNotBlank(beginRecdate)) {
                lqw.ge(HhywRecpayregists::getRecdate, beginRecdate);
            } else if (StrUtil.isNotBlank(endRecdate)) {
                lqw.le(HhywRecpayregists::getRecdate, endRecdate);
            }




// 业务员名称模糊查 -> 转 employeeid in
            String salepersonName = Convert.toStr(params.get("salepersonName"));
            if (StrUtil.isNotBlank(salepersonName)) {
                List<VEmp> emps = vempmapper.selectList(
                    Wrappers.lambdaQuery(VEmp.class).like(VEmp::getEmployeename, salepersonName)
                );
                if (CollUtil.isNotEmpty(emps)) {
                    List<Integer> ids = emps.stream()
                        .map(emp -> Convert.toInt(emp.getEmployeeid()))
                        .collect(Collectors.toList());
                    lqw.in(HhywRecpayregists::getSaleperson, ids);
                }
            }


// 子表：模糊查进口订单号 → 反查 rano
            String orderNo = Convert.toStr(params.get("orderno"));
            if (StrUtil.isNotBlank(orderNo)) {
                List<String> ranoList = hhywRecpayregistmMapper.selectList(
                    Wrappers.lambdaQuery(HhywRecpayregistm.class)
                        .like(HhywRecpayregistm::getOrderno, orderNo)
                ).stream().map(HhywRecpayregistm::getRano).distinct().collect(Collectors.toList());

                if (CollUtil.isNotEmpty(ranoList)) {
                    lqw.in(HhywRecpayregists::getRano, ranoList);
                } else {
                    lqw.eq(HhywRecpayregists::getRano, "-1");
                }
            }


// 子表：模糊查收款项目 itemtype → 反查 rano
            String itemType = Convert.toStr(params.get("itemtype"));
            if (StrUtil.isNotBlank(itemType)) {
                List<String> ranoList = hhywRecpayregistmMapper.selectList(
                    Wrappers.lambdaQuery(HhywRecpayregistm.class)
                        .like(HhywRecpayregistm::getItemtype, itemType)
                ).stream().map(HhywRecpayregistm::getRano).distinct().collect(Collectors.toList());


                if (CollUtil.isNotEmpty(ranoList)) {
                    lqw.in(HhywRecpayregists::getRano, ranoList);
                } else {
                    lqw.eq(HhywRecpayregists::getRano, "-1");
                }
            }
            // comform 财务确认状态
            String comform = Convert.toStr(params.get("comform"));
            if (StrUtil.isNotBlank(comform)) {
                if ("Y".equalsIgnoreCase(comform) || "已确认".equals(comform)) {
                    lqw.and(q -> q.eq(HhywRecpayregists::getComform, "Y")
                        .or().eq(HhywRecpayregists::getComform, "已确认"));
                } else if ("N".equalsIgnoreCase(comform) || "未确认".equals(comform)) {
                    lqw.and(q -> q.eq(HhywRecpayregists::getComform, "N")
                        .or().eq(HhywRecpayregists::getComform, "未确认"));
                } else {
                    lqw.eq(HhywRecpayregists::getComform, comform); // 兜底
                }

            }

            String statusFlag = bo.getStatusFlag();
            if ("N".equalsIgnoreCase(statusFlag)) {
                // 完成：主表金额 == 子表金额汇总 且 子表存在
                lqw.apply("h.amntfeesum = (SELECT COALESCE(SUM(m.amntfeesum), 0) FROM hhyw_recpayregistm m WHERE m.rano = h.rano)");
                lqw.apply("EXISTS (SELECT 1 FROM hhyw_recpayregistm m2 WHERE m2.rano = h.rano)");
            } else if ("Y".equalsIgnoreCase(statusFlag)) {
                // 未完成：主表金额 ≠ 子表金额 或 子表不存在
                lqw.and(wrapper -> wrapper
                    .apply("h.amntfeesum <> (SELECT COALESCE(SUM(m.amntfeesum), 0) FROM hhyw_recpayregistm m WHERE m.rano = h.rano)")
                    .or()
                    .apply("NOT EXISTS (SELECT 1 FROM hhyw_recpayregistm m2 WHERE m2.rano = h.rano)")
                );
            }


            // 部门
            Object deptid = params.get("deptid");
            if (ObjectUtil.isNotEmpty(deptid)) {
                lqw.apply("h.deptid = {0}", Convert.toLong(deptid));
            }


// 当前登录人

            // 制单人
            String empname = Convert.toStr(params.get("empname"));
            if (StrUtil.isNotBlank(empname)) {
                List<VEmp> emps = vempmapper.selectList(
                    Wrappers.lambdaQuery(VEmp.class)
                        .like(VEmp::getEmployeename, empname)
                );
                if (CollUtil.isNotEmpty(emps)) {
                    List<Long> empids = emps.stream()
                        .map(e -> Convert.toLong(e.getEmployeeid()))
                        .collect(Collectors.toList());
                    lqw.in(HhywRecpayregists::getEmpid, empids);
                } else {
                    // 兜底，查不到则返回空
                    lqw.eq(HhywRecpayregists::getEmpid, -1L);
                }
            }

            // 合作方ID（employeeid） → 反查明细表中rano → 限定主表
            String recEmployeeId = Convert.toStr(params.get("recemployeeid"));
            if (StrUtil.isNotBlank(recEmployeeId)) {
                List<String> ranoList = hhywRecpayregistmMapper.selectList(
                        Wrappers.lambdaQuery(HhywRecpayregistm.class)
                            .apply("CAST(employeeid AS VARCHAR) LIKE {0}", "%" + recEmployeeId + "%")
                    ).stream().map(HhywRecpayregistm::getRano)
                    .distinct().collect(Collectors.toList());

                if (CollUtil.isNotEmpty(ranoList)) {
                    lqw.in(HhywRecpayregists::getRano, ranoList);
                } else {
                    lqw.eq(HhywRecpayregists::getRano, "-1");
                }
            }

        }

//        lqw.like(StringUtils.isNotBlank(bo.getPaymentcono()), HhywRecpayregists::getPaymentcono, bo.getPaymentcono());
//        lqw.like(StringUtils.isNotBlank(bo.getPaymentco()), HhywRecpayregists::getPaymentco, bo.getPaymentco());
//        lqw.like(StringUtils.isNotBlank(bo.getRemark()), HhywRecpayregists::getRemark, bo.getRemark());
//        lqw.like(StringUtils.isNotBlank(bo.getConamejc()), HhywRecpayregists::getConamejc, bo.getConamejc());
//        lqw.like(StringUtils.isNotBlank(bo.getAcountno1()), HhywRecpayregists::getAcountno1, bo.getAcountno1());
        // 模糊查询
//        lqw.like(StringUtils.isNotBlank(bo.getPaymentcono()), HhywRecpayregists::getPaymentcono, bo.getPaymentcono());
//        lqw.like(StringUtils.isNotBlank(bo.getPaymentco()), HhywRecpayregists::getPaymentco, bo.getPaymentco());
//        lqw.like(StringUtils.isNotBlank(bo.getRemark()), HhywRecpayregists::getRemark, bo.getRemark());
//        lqw.like(StringUtils.isNotBlank(bo.getConamejc()), HhywRecpayregists::getConamejc, bo.getConamejc());
//        lqw.like(StringUtils.isNotBlank(bo.getAcountno1()), HhywRecpayregists::getAcountno1, bo.getAcountno1());
        String paymentco = Convert.toStr(params.get("paymentco"));
        if (StrUtil.isNotBlank(paymentco)) {
            lqw.like(HhywRecpayregists::getPaymentco, paymentco);
        }

        lqw.like(StrUtil.isNotBlank(bo.getPaymentco()), HhywRecpayregists::getPaymentco, bo.getPaymentco());


        String remark = Convert.toStr(params.get("remark"));
        if (StrUtil.isNotBlank(remark)) {
            lqw.like(HhywRecpayregists::getRemark, remark);
        }

        String conamejc = Convert.toStr(params.get("conamejc"));
        if (StrUtil.isNotBlank(conamejc)) {
            lqw.like(HhywRecpayregists::getConamejc, conamejc);
        }

        return lqw;
    }

    /**
     * 新增收款登记
     *
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywRecpayregistsVo insertByBo(JSONObject param) {


        //接收转换
        HhywRecpayregistsBo mainBo = BeanUtil.toBean(param.get("HhywRecpayregists"), HhywRecpayregistsBo.class);

        if (mainBo == null) {
            throw new ServiceException("缺少主表数据：Recpayregists");
        }

        // 生成收款编码
        Object codeObj = commFuncServiceImpl.getNextObjno("RE02", "");
        String rano = java.util.Objects.toString(codeObj, null); // null -> null，不抛异常
        if (cn.hutool.core.util.StrUtil.isBlank(rano)) {
            throw new ServiceException("生成收款编号失败");
        }

        HhywRecpayregists mainEntity = BeanUtil.toBean(mainBo, HhywRecpayregists.class);
        mainEntity.setRano(rano);
//        mainEntity.setEmpid(LoginHelper.getUserId());
        mainEntity.setComform("N");

        // 设置系统时间
        mainEntity.setSysdate(DateUtil.date());

        JSONArray insertArr = param.getJSONArray("HhywRecpayregistm");
        Integer firstValidSaleperson = null;

        if (CollUtil.isNotEmpty(insertArr)) {
            List<HhywRecpayregistmBo> insertList = insertArr.toList(HhywRecpayregistmBo.class);

            for (HhywRecpayregistmBo bo : insertList) {
                bo.setRano(rano);
                bo.setDocentry(mainEntity.getDocentry());
                bo.setEmpid(LoginHelper.getUserId());
                bo.setSysdate(DateUtil.date());
                bo.setObjectno("SM14");
                bo.setAmntfeesum(mainEntity.getAmntfeesum());
                bo.setAmntfeeasum(mainEntity.getAmntfeeasum());


                // ✅ 根据进口订单号提取 wt_code / wt_name
                if (StrUtil.isNotBlank(bo.getOrderno())) {
                    // 先查出 employeeid
                    LambdaQueryWrapper<HhywImpcontracts> qw = Wrappers.lambdaQuery(HhywImpcontracts.class)
                        .eq(HhywImpcontracts::getOrderno, bo.getOrderno())
                        .select(HhywImpcontracts::getEmployeeid)
                        .last("limit 1");
                    HhywImpcontracts contract = hhywImpcontractsMapper.selectOne(qw);

                    if (contract != null) {
                        bo.setWtCode(String.valueOf(contract.getEmployeeid()));

                        // 再通过 employeeid 查询 employeename
                        LambdaQueryWrapper<VEmp> vw = Wrappers.lambdaQuery(VEmp.class)
                            .eq(VEmp::getEmployeeid, contract.getEmployeeid())
                            .select(VEmp::getEmployeename)
                            .last("limit 1");
                        VEmp emp = vempmapper.selectOne(vw);
                        if (emp != null) {
                            bo.setWtName(emp.getEmployeename());
                        }
                    }
                }
                // 记录第一条有 saleperson 的
                if (firstValidSaleperson == null && bo.getSaleperson() != null) {
                    firstValidSaleperson = Convert.toInt(bo.getSaleperson());
                }

                hhywRecpayregistmService.insertByBo(bo);
            }
        }

        // 设置主表业务员：优先使用明细表第一条记录的业务员，否则使用当前登录用户
        if (firstValidSaleperson != null) {
            mainEntity.setSaleperson(firstValidSaleperson);
        }
//        else {
//            Long currentEmpId = LoginHelper.getLoginUser().getEmployeeid();
//            mainEntity.setSaleperson(Convert.toInt(currentEmpId));
//        }

        // 获取当前登录用户部门信息
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, LoginHelper.getLoginUser().getEmployeeid());
        VEmp vemp = vempmapper.selectOne(vEmpLambdaQueryWrapper);
        mainEntity.setDeptid(Long.valueOf(vemp.getDeptid()));

        // 入库前校验
        validEntityBeforeSave(mainEntity);

        baseMapper.insert(mainEntity);

        Map<String, Object> data = this.queryById(rano);
        HhywRecpayregistsVo vo = (HhywRecpayregistsVo) data.get("HhywRecpayregists");

        return vo;
    }



    /**
     * 修改收款登记
     * <p>
     * 收款登记
     *
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public HhywRecpayregistsVo updateByBo(JSONObject param) {

        JSONObject mainJson = param.getJSONObject("HhywRecpayregists");
        if (mainJson == null) {
            throw new ServiceException("缺少主表数据：HhywRecpayregists");
        }
        String rano = mainJson.getStr("rano");
        if (cn.hutool.core.util.StrUtil.isBlank(rano)) {
            throw new ServiceException("收款编号(rano)不能为空");
        }

        // 2) 查库旧值 & 已确认禁止修改
        HhywRecpayregists db = baseMapper.selectOne(
            Wrappers.lambdaQuery(HhywRecpayregists.class)
                .eq(HhywRecpayregists::getRano, rano)
                .last("limit 1")
        );
        if (db == null) {
            throw new ServiceException("收款单不存在：" + rano);
        }
        if ("Y".equalsIgnoreCase(db.getComform())) {
            throw new ServiceException("已确认的收款单禁止修改，请先取消确认");
        }

        // 3) 必填项在修改时仍需非空
        String paymode   = StrUtil.blankToDefault(mainJson.getStr("paymode"),   db.getPaymode());
        String bankname1 = StrUtil.blankToDefault(mainJson.getStr("bankname1"), db.getBankname1());
        String conamejc  = StrUtil.blankToDefault(mainJson.getStr("conamejc"),  db.getConamejc());
        String currency  = StrUtil.blankToDefault(mainJson.getStr("currencycode"), db.getCurrencycode());

        if (StrUtil.isBlank(paymode))   throw new ServiceException("收款方式(paymode)不能为空");
        if (StrUtil.isBlank(bankname1)) throw new ServiceException("收款银行(bankname1)不能为空");
        if (StrUtil.isBlank(conamejc))  throw new ServiceException("公司简称(conamejc)不能为空");
        if (StrUtil.isBlank(currency))  throw new ServiceException("币种(currencycode)不能为空");

        // 4) 仅允许修改的字段：收款金额、收款日期
        java.math.BigDecimal amt = mainJson.getBigDecimal("amntfeesum");
        if (amt == null) amt = db.getAmntfeesum();
        if (amt == null || amt.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new ServiceException("收款金额必须大于 0");
        }
        java.util.Date recDate = mainJson.getDate("recievedate");
        if (recDate == null) recDate = db.getRecievedate();

        HhywRecpayregists updatebo = BeanUtil.toBean(mainJson, HhywRecpayregists.class);
        updatebo.setAmntfeesum(amt);
        updatebo.setRecievedate(recDate);

        baseMapper.updateById(updatebo);

        Object subNode = param.get("HhywRecpayregistm");

        List<HhywRecpayregistmBo> updateList = new ArrayList<>();
        List<Long>                 removeIds  = new ArrayList<>();
        List<HhywRecpayregistmBo> insertList = new ArrayList<>();

        if (subNode instanceof JSONObject subJson) {
            // 形态A：{ insertRecords, updateRecords, removeRecords }
            JSONArray updateArr = subJson.getJSONArray("updateRecords");
            if (updateArr != null && !updateArr.isEmpty()) {
                updateList = updateArr.toList(HhywRecpayregistmBo.class);
            }

            JSONArray removeArr = subJson.getJSONArray("removeRecords");
            if (removeArr != null && !removeArr.isEmpty()) {
                for (int i = 0; i < removeArr.size(); i++) {
                    JSONObject obj = removeArr.getJSONObject(i);
                    if (obj != null && obj.containsKey("recmid")) {
                        Long recmid = Convert.toLong(obj.get("recmid"));
                        if (recmid != null) removeIds.add(recmid);
                    }
                }
            }

            JSONArray insertArr = subJson.getJSONArray("insertRecords");
            if (insertArr != null && !insertArr.isEmpty()) {
                insertList = insertArr.toList(HhywRecpayregistmBo.class);
            }

        } else if (subNode instanceof JSONArray arr) {
            // 形态B：直接数组 -> 视为 insertRecords
            if (!arr.isEmpty()) {
                insertList = arr.toList(HhywRecpayregistmBo.class);
            }

        } else if (subNode == null) {
            // 无子表，跳过
        } else {
            throw new ServiceException("HhywRecpayregistm 类型错误，应为对象或数组");
        }

        // ===== 执行子表操作 =====

        // 1) update
        if (!updateList.isEmpty()) {
            for (HhywRecpayregistmBo subBo : updateList) {
                subBo.setRano(rano);
                subBo.setEmpid(LoginHelper.getUserId());


                // 自动填充 employeeid saleperson（按需保留）
                if ((subBo.getEmployeeid() == null || subBo.getEmployeeid() == 0)
                    && StrUtil.isNotBlank(subBo.getOrderno())) {
                    List<Map<String, Object>> resultList = hhywRecpayregistmMapper.selectContractByOrderno(subBo.getOrderno());
                    if (CollUtil.isNotEmpty(resultList)) {
                        Map<String, Object> c = resultList.get(0);
                        if (c != null && c.get("employeeid") != null) {
                            subBo.setEmployeeid(Convert.toInt(c.get("employeeid")));
                        }
                        if (c != null) {
                            if (c.get("saleperson") != null) {
                                subBo.setSaleperson(Math.toIntExact(Convert.toLong(c.get("saleperson"))));
                            }
                            if (c.get("employeeid") != null) {
                                subBo.setEmployeeid(Convert.toInt(c.get("employeeid")));
                            }
                        }
                    }
                    if (subBo.getEmployeeid() != null && subBo.getEmployeeid() > 0) {
                        subBo.setWtCode(String.valueOf(subBo.getEmployeeid())); // wt_code 存字符串

                        VEmp emp = vempmapper.selectOne(
                            Wrappers.lambdaQuery(VEmp.class)
                                .eq(VEmp::getEmployeeid, subBo.getEmployeeid())
                                .select(VEmp::getEmployeename)
                                .last("limit 1")
                        );
                        if (emp != null) {
                            subBo.setWtName(emp.getEmployeename()); // wt_name 存姓名
                        }
                    }
                }
                hhywRecpayregistmService.updateByBo(subBo);
            }
        }


        // 2) remove
        if (!removeIds.isEmpty()) {
            hhywRecpayregistmService.deleteOnlyChildrenByIds(removeIds);
        }

        // 3) insert
        for (HhywRecpayregistmBo insertBo : insertList) {
            insertBo.setRano(rano);
            insertBo.setDocentry(updatebo.getDocentry()); // 若主表有该字段
            insertBo.setSysdate(DateUtil.date());
            insertBo.setObjectno("SM14");

            if (insertBo.getAmntfeesum() != null && updatebo.getExchrate() != null) {
                insertBo.setAmntfeeasum(
                    insertBo.getAmntfeesum().multiply(updatebo.getExchrate())
                );
            }

            //  自动填充 employeeid saleperson（按需保留）
            if ((insertBo.getEmployeeid() == null || insertBo.getEmployeeid() == 0)
                && StrUtil.isNotBlank(insertBo.getOrderno())) {
                List<Map<String, Object>> resultList = hhywRecpayregistmMapper.selectContractByOrderno(insertBo.getOrderno());
                if (CollUtil.isNotEmpty(resultList)) {
                    Map<String, Object> c = resultList.get(0);
                    if (c != null && c.get("employeeid") != null) {
                        insertBo.setEmployeeid(Convert.toInt(c.get("employeeid")));
                    }
                    if (c != null && c.get("saleperson") != null) {
                        insertBo.setSaleperson(Convert.toInt(c.get("saleperson")));
                    }
                }

            }
            if (insertBo.getEmployeeid() != null && insertBo.getEmployeeid() > 0) {
                insertBo.setWtCode(String.valueOf(insertBo.getEmployeeid()));

                VEmp emp = vempmapper.selectOne(
                    Wrappers.lambdaQuery(VEmp.class)
                        .eq(VEmp::getEmployeeid, insertBo.getEmployeeid())
                        .select(VEmp::getEmployeename)
                        .last("limit 1")
                );
                if (emp != null) {
                    insertBo.setWtName(emp.getEmployeename());
                }
            }



            hhywRecpayregistmService.insertByBo(insertBo);
        }

        // 关键：在所有操作执行完毕后，重新查询数据库中现有的明细记录
        // 并根据这些记录确定主表业务员
        List<HhywRecpayregistm> currentDetails = hhywRecpayregistmMapper.selectList(
            Wrappers.lambdaQuery(HhywRecpayregistm.class)
                .eq(HhywRecpayregistm::getRano, rano)
                .orderByAsc(HhywRecpayregistm::getRecmid)
        );
        if (CollUtil.isEmpty(currentDetails)) {
            return baseMapper.selectVoById(rano);
        }

// 提取第一个非空业务员
        Integer firstValidSaleperson = currentDetails.stream()
            .map(HhywRecpayregistm::getSaleperson)
            .filter(Objects::nonNull)
            .findFirst()
            .orElse(null);

// 提取第一个非空部门 ID
        Integer firstValidDeptid = Convert.toInt(
            currentDetails.stream()
                .map(HhywRecpayregistm::getDeptid)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse(null)
        );

//  更新主表 saleperson 和 deptid（按需更新）
        LambdaUpdateWrapper<HhywRecpayregists> updateWrapper = Wrappers.lambdaUpdate(HhywRecpayregists.class)
            .eq(HhywRecpayregists::getRano, rano);

        if (firstValidSaleperson != null) {
            updateWrapper.set(HhywRecpayregists::getSaleperson, firstValidSaleperson);
        }


        baseMapper.update(null, updateWrapper);

// 可选：同步设置到 updatebo，用于回显
        updatebo.setSaleperson(firstValidSaleperson);


        HhywRecpayregistsVo latest = baseMapper.selectVoOne(
            Wrappers.lambdaQuery(HhywRecpayregists.class)
                .eq(HhywRecpayregists::getRano, rano)
                .last("limit 1")
        );
        LoginUser loginUser = LoginHelper.getLoginUser();
        latest.setAcctorname(loginUser.getNickname());

        return latest;
    }



    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywRecpayregists entity){
        // 必填：收款方式、收款银行、公司简称、币种、原币金额>0
        if (StrUtil.isBlank(entity.getPaymode()))       throw new ServiceException("收款方式为必填");
        if (StrUtil.isBlank(entity.getBankname1()))     throw new ServiceException("收款银行为必填");
        if (StrUtil.isBlank(entity.getConamejc()))      throw new ServiceException("公司简称为必填");
        if (StrUtil.isBlank(entity.getCurrencycode()))  throw new ServiceException("币种为必填");
        if (entity.getAmntfeesum() == null) {
            throw new ServiceException("原币金额不能为空");
        }
          // 收款编号
        if (StrUtil.isNotBlank(entity.getRano())) {
            Long cnt = baseMapper.selectCount(
                Wrappers.<HhywRecpayregists>lambdaQuery().eq(HhywRecpayregists::getRano, entity.getRano())
            );
            if (cnt != null && cnt > 0) {
                throw new ServiceException("收款编号已存在：" + entity.getRano());
            }
        }
    }

    /**
     * 校验并批量删除收款登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        if (ids == null || ids.isEmpty()) return true;

        // 可选校验：存在已确认(Y)的单据则禁止删除
//        if (Boolean.TRUE.equals(isValid)) {
//            Long locked = baseMapper.selectCount(
//                Wrappers.<HhywRecpayregists>lambdaQuery()
//                    .in(HhywRecpayregists::getRano, ids)
//                    .eq(HhywRecpayregists::getComform, "Y")
//            );
//            if (locked != null && locked > 0) {
//                throw new ServiceException("存在已确认的收款单，禁止删除。请先取消确认后再删。");
//            }
//        }

        //先删从表
        hhywRecpayregistmMapper.delete(
            Wrappers.<HhywRecpayregistm>lambdaQuery()
                .in(HhywRecpayregistm::getRano, ids)
        );

        // 主表删除
        int affected = baseMapper.delete(
            Wrappers.<HhywRecpayregists>lambdaQuery()
                .in(HhywRecpayregists::getRano, ids)
        );

        return affected > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HhywRecpayregistsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywRecpayregistsBo> HhywRecpayregistsBos) {
        List<HhywRecpayregists> HhywRecpayregistss = BeanUtil.copyToList(HhywRecpayregistsBos, HhywRecpayregists.class);
        return baseMapper.saveBatchCom(HhywRecpayregistss);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> confirmByRano(String rano) {
        HhywRecpayregists db = this.getOne(
            Wrappers.lambdaQuery(HhywRecpayregists.class)
                .eq(HhywRecpayregists::getRano, rano)
        );
        if (db == null) {
            throw new ServiceException("收款单不存在：" + rano);
        }

        // 1. 查子表
        List<HhywRecpayregistm> details = hhywRecpayregistmMapper.selectList(
            Wrappers.lambdaQuery(HhywRecpayregistm.class)
                .eq(HhywRecpayregistm::getRano, rano)
        );

        // 2. 更新主表状态
        LambdaUpdateWrapper<HhywRecpayregists> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(HhywRecpayregists::getRano, rano)
            .set(HhywRecpayregists::getComform, "Y")
            .set(HhywRecpayregists::getAcctorid, LoginHelper.getLoginUser().getEmployeeid())
            .set(HhywRecpayregists::getRecdate, DateUtil.date());

        this.update(updateWrapper);

        insertFinanceSummaryRecord(db, details);

        // 4. 查询视图对象
        HhywRecpayregistsVo vo = baseMapper.selectVoWithAcctorname(rano);



        Map<String, Object> result = new HashMap<>();
        result.put("HhywRecpayregists", vo);
        result.put("HhywRecpayregistm", details);
        return result;
    }


    /**
     * 取消确认
     * @param rano
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> unconfirmByRano(String rano) {
        HhywRecpayregists entity = this.getOne(
            Wrappers.lambdaQuery(HhywRecpayregists.class)
                .eq(HhywRecpayregists::getRano, rano)
        );
        if (entity == null) {
            throw new ServiceException("收款单不存在：" + rano);
        }

        if (!"Y".equalsIgnoreCase(entity.getComform())) {
            throw new ServiceException("该收款单未确认，无需取消");
        }

        // 更新为未确认状态
        LambdaUpdateWrapper<HhywRecpayregists> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(HhywRecpayregists::getRano, rano)
            .set(HhywRecpayregists::getComform, "N")
            .set(HhywRecpayregists::getAcctorid, null)
            .set(HhywRecpayregists::getRecdate, null);

        boolean success = this.update(updateWrapper);
        if (!success) {
            throw new ServiceException("取消确认失败，请稍后重试");
        }

        //=====================================


        // 3. 查询将要删除的台账记录
        List<HhywFinancesummary> records = hhywFinancesummaryMapper.selectList(
            Wrappers.lambdaQuery(HhywFinancesummary.class)
                .select(HhywFinancesummary::getRowNumber,
                    HhywFinancesummary::getTenantId,
                    HhywFinancesummary::getEmployeeId)
                .eq(HhywFinancesummary::getRano, rano)
                .eq(HhywFinancesummary::getSzType, "收款")
        );

        // 4. 删除记录
        if (CollUtil.isNotEmpty(records)) {
            List<Long> ids = records.stream()
                .map(HhywFinancesummary::getRowNumber)
                .filter(Objects::nonNull)
                .toList();

            String tenantId = records.get(0).getTenantId(); // 假设一致
            hhywFinancesummaryMapper.delete(
                Wrappers.lambdaQuery(HhywFinancesummary.class)
                    .in(HhywFinancesummary::getRowNumber, ids)
                    .eq(HhywFinancesummary::getTenantId, tenantId)
            );
        }
        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("rano", rano);
        result.put("message", "已取消确认");

        //按 RANO 查询
        HhywRecpayregistsVo vo = baseMapper.selectVoWithAcctornameByRano(rano);

        List<HhywRecpayregistm> details = hhywRecpayregistmMapper.selectList(
            Wrappers.lambdaQuery(HhywRecpayregistm.class)
                .eq(HhywRecpayregistm::getRano, rano)
        );

        result.put("HhywRecpayregists", vo);
        result.put("HhywRecpayregistm", details);
        return result;

    }

    @Override
    public List<Map<String, Object>> queryFlatByOrderno(String invoicNo) {
        if (StrUtil.isBlank(invoicNo)) {
            throw new ServiceException("进口发票号(到单号)不能为空");
        }
        return baseMapper.selectRecpayByImpNoticNo(invoicNo);
    }


    /**
     * 获取汇率
     * @param currencyCode
     * @return
     */
    private BigDecimal getRateByCurrency(String currencyCode) {
        if (StrUtil.isBlank(currencyCode)) {
            throw new ServiceException("币种不能为空");
        }
        if ("RMB".equalsIgnoreCase(currencyCode) || "CNY".equalsIgnoreCase(currencyCode)) {
            return BigDecimal.ONE;
        }
        Map<String, Object> map = exchangeRateService.queryBycode(currencyCode);
        if (map == null || map.get("exchrate") == null) {
            throw new ServiceException("未找到币种[" + currencyCode + "]的汇率");
        }
        return new BigDecimal(map.get("exchrate").toString());
    }

    /**
     * 台账插入
     * @param db
     */
    private void insertFinanceSummaryRecord(HhywRecpayregists db, List<HhywRecpayregistm> details) {
        for (HhywRecpayregistm item : details) {

            // 每条记录：根据 employeeid 查 empInfo（避免主表字段为 null）
            Map<String, Object> empInfo = baseMapper.selectEmpInfoByEmployeeId(Long.valueOf(item.getEmployeeid()));
            if (empInfo == null) {
                throw new ServiceException("合作方信息不存在，employeeid=" + item.getEmployeeid());
            }

            HhywFinancesummary summary = new HhywFinancesummary();

            // 主表通用信息
            summary.setRecDate(new Date());  // 收款时间
            summary.setRano(db.getRano());                   // 收款单号
            summary.setCoName(db.getPaymentco());            // 往来单位
            summary.setSzType("收款");                       // 收支类型
            summary.setCurrencyCode(db.getCurrencycode());   // 币种
            summary.setSlexchRate(db.getExchrate());         // 汇率
            summary.setSysDate(new Date());
            summary.setOrderNo(item.getOrderno());
            summary.setSaleperSon(Long.valueOf(item.getSaleperson()));
            summary.setDeptId(Long.valueOf(item.getDeptid()));

            // 子表字段
            summary.setItemType(item.getItemtype());         // 收款项目
            summary.setAmntfeeSum(item.getAmntfeesum());     // 原币金额
            summary.setAmntfeeaSum(item.getAmntfeesum().multiply(db.getExchrate())); // 人民币金额

            // 员工信息（注意字段转型）
            summary.setEmployeeId(Convert.toLong(empInfo.get("employeeid")));
            summary.setTenantId(Convert.toStr(empInfo.get("tenant_id")));
            summary.setJGCityID(Convert.toLong(empInfo.get("JGCityID")));
            summary.setStrength(Convert.toStr(empInfo.get("Strength")));
            summary.setJobDutyID(Convert.toLong(empInfo.get("JobDutyID")));
            summary.setFirstName(Convert.toStr(empInfo.get("FirstName")));

            hhywFinancesummaryMapper.insert(summary);
        }



    }




}
