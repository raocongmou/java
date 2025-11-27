package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.servlet.http.HttpServletResponse;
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
import org.dromara.system.mapper.HhywImpinvSettlesMapper;
import org.dromara.system.mapper.IePaymentmMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywFinancesummaryBo;
import org.dromara.system.domain.vo.HhywFinancesummaryVo;
import org.dromara.system.domain.HhywFinancesummary;
import org.dromara.system.mapper.HhywFinancesummaryMapper;
import org.dromara.system.service.IHhywFinancesummaryService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.*;

/**
 * 进口资金台账Service业务层处理
 *
 * @author Xsx
 * @date 2025-11-10
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywFinancesummaryServiceImpl extends ServiceImpl<HhywFinancesummaryMapper, HhywFinancesummary> implements IHhywFinancesummaryService {

    private final HhywFinancesummaryMapper baseMapper;
    private final IePaymentmMapper iePaymentmService;
    private final HhywImpinvSettlesMapper ieSettlesService;
    @Autowired
    CommFuncServiceImpl commFuncServicebean;


    /**
     * 查询进口资金台账
     *
     * @param employeeId 主键
     * @return 进口资金台账
     */
    @Override
    public TableDataInfo<HhywFinancesummaryVo> queryById(PageQuery pageQuery,Long employeeId){
//        IPage<HhywFinancesummaryVo> page = baseMapper.selectVoByIdEx(pageQuery.build(), employeeId);
//        return TableDataInfo.build(page);
        String tenantId = LoginHelper.getLoginUser().getTenantId();
        List<HhywFinancesummaryVo> list = baseMapper.selectVoByIdEx(employeeId, tenantId);
        return TableDataInfo.build(list); // RuoYi 支持 List → TableDataInfo
    }

    /**
     * 分页查询进口资金台账列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口资金台账分页列表
     */
    @Override
    public TableDataInfo<HhywFinancesummaryVo> queryPageList(HhywFinancesummaryBo bo, PageQuery pageQuery) {
//        QueryWrapper<HhywFinancesummary> qw = new QueryWrapper<>();
//        if (StringUtils.isNotBlank(bo.getCoName())) {
//            qw.like("t.coName", bo.getCoName());
//        }
//        if (bo.getEmployeeId() != null) {
//            // 模糊查询用 apply，并确保字段加前缀
////            qw.apply("CAST(t.employeeId AS VARCHAR) LIKE {0}", "%" + bo.getEmployeeId() + "%");
//            qw.eq("t.employeeId", bo.getEmployeeId());
//        }
//        if (bo.getRecDate() != null) {
//            qw.eq("t.recDate", bo.getRecDate());
//        }
//
//        // 分页查询
//        Page<HhywFinancesummaryVo> result = baseMapper.selectVoPageEx(pageQuery.build(), qw);
//        List<HhywFinancesummaryVo> listre = result.getRecords();
//
//        // 去除字符串空格
//        CommTools.clearStrBlank(listre);
//        return TableDataInfo.build(result);
        // ========== 1. 模块识别（默认台账模块） ==========
        String objectno = "SM20";
        String whereOr = "";
        // ========== 2. 登录用户 ==========
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L); // 超级管理员特殊处理
        }
        Long employeeId = loginUser.getEmployeeid();

        // ========== 3. 权限语法构造 ==========
        String sd01 = commFuncServicebean.getDatashareSyntax(
            objectno,
            Math.toIntExact(employeeId),  // 注意：必须避免 overflow
            "t.employeeid",
            "t.saleperson"
        );
        String iniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        // ========== 4. 构造查询条件 ==========
        QueryWrapper<HhywFinancesummary> qw = new QueryWrapper<>();
        Map<String, Object> params = bo.getParams();
        String tenantId = LoginHelper.getLoginUser().getTenantId();
        qw.eq("t.tenant_id", tenantId);

        if (!LoginHelper.isSuperAdmin()) {
            // 非超管强制只查当前 employeeId 的记录
            qw.eq("t.employeeId", loginUser.getEmployeeid());
        }
        if (StrUtil.isNotBlank(bo.getCoName())) {
            qw.like("t.coName", bo.getCoName());
        }
        if (bo.getEmployeeId() != null) {
            qw.eq("t.employeeId", bo.getEmployeeId());
        }
        if (bo.getRecDate() != null) {
            qw.eq("t.recDate", bo.getRecDate());
        }
        if (StringUtils.isNotBlank(whereOr)) {
            qw.apply(whereOr); // 注意安全防止 SQL 注入
        }

        // ========== 5. 拼接权限 whereOr 条件 ==========
        boolean hasCondition = !qw.getExpression().getNormal().isEmpty()
            || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")));

        if (!LoginHelper.isSuperAdmin() && !hasCondition) {
            List<String> parts = new ArrayList<>();
            if (StrUtil.isNotBlank(iniQuerySyntax1)) parts.add(iniQuerySyntax1.trim());
            if (StrUtil.isNotBlank(sd01)) parts.add(sd01.trim());
            whereOr = String.join(" AND ", parts);
            whereOr = StrUtil.replace(whereOr, "t.", "t.");
        }

        // ========== 6. 分页查询 ==========
        Page<HhywFinancesummaryVo> result = baseMapper.selectVoPageEx(pageQuery.build(), qw);
        List<HhywFinancesummaryVo> records = result.getRecords();
        CommTools.clearStrBlank(records);

        // ========== 7. 返回结果 ==========
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进口资金台账列表
     *
     * @param bo 查询条件
     * @return 进口资金台账列表
     */
    @Override
    public List<HhywFinancesummaryVo> queryList(HhywFinancesummaryBo bo) {
//        LambdaQueryWrapper<HhywFinancesummary> lqw = buildQueryWrapper(bo);
//        List<HhywFinancesummaryVo> list = baseMapper.selectVoPageEx(lqw);
//        for (HhywFinancesummaryVo vo : list) {
//            Long empId = Long.parseLong(String.valueOf(vo.getEmployeeId())); // 转回原始 ID
//            Map<String, Object> empInfo = ieSettlesService.selectEmpInfoByEmployeeId(empId);
//            if (empInfo != null) {
//                String empName = (String) empInfo.get("employeename");
//                vo.setEmployeeNameDisplay(empId + "-" + empName);
//            }
//        }

        return baseMapper.selectVoListEx(bo);
    }

    private LambdaQueryWrapper<HhywFinancesummary> buildQueryWrapper(HhywFinancesummaryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywFinancesummary> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getRowNumber() != null, HhywFinancesummary::getRowNumber, bo.getRowNumber());
        lqw.eq(bo.getRecDate() != null, HhywFinancesummary::getRecDate, bo.getRecDate());
        lqw.like(StringUtils.isNotBlank(bo.getCoName()), HhywFinancesummary::getCoName, bo.getCoName());
        lqw.eq(StringUtils.isNotBlank(bo.getRano()), HhywFinancesummary::getRano, bo.getRano());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderNo()), HhywFinancesummary::getOrderNo, bo.getOrderNo());
        lqw.eq(StringUtils.isNotBlank(bo.getItemType()), HhywFinancesummary::getItemType, bo.getItemType());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), HhywFinancesummary::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getAmntfeeSum() != null, HhywFinancesummary::getAmntfeeSum, bo.getAmntfeeSum());
        lqw.eq(bo.getSlexchRate() != null, HhywFinancesummary::getSlexchRate, bo.getSlexchRate());
        lqw.eq(bo.getAmntfeeaSum() != null, HhywFinancesummary::getAmntfeeaSum, bo.getAmntfeeaSum());
        lqw.eq(bo.getDueAmount() != null, HhywFinancesummary::getDueAmount, bo.getDueAmount());
        lqw.eq(bo.getZcexchRate() != null, HhywFinancesummary::getZcexchRate, bo.getZcexchRate());
        lqw.eq(bo.getDueAmountS() != null, HhywFinancesummary::getDueAmountS, bo.getDueAmountS());
        lqw.eq(bo.getEmployeeId() != null, HhywFinancesummary::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getSysDate() != null, HhywFinancesummary::getSysDate, bo.getSysDate());

        return lqw;
    }

    /**
     * 新增进口资金台账
     *
     * @param bo 进口资金台账
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywFinancesummaryBo bo) {
        HhywFinancesummary add = MapstructUtils.convert(bo, HhywFinancesummary.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setRowNumber(add.getRowNumber());
        }
        return flag;
    }

    /**
     * 修改进口资金台账
     *
     * @param bo 进口资金台账
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywFinancesummaryBo bo) {
        HhywFinancesummary update = MapstructUtils.convert(bo, HhywFinancesummary.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywFinancesummary entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进口资金台账信息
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
     * @param HhywFinancesummaryBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywFinancesummaryBo> HhywFinancesummaryBos) {
        List<HhywFinancesummary> HhywFinancesummarys = BeanUtil.copyToList(HhywFinancesummaryBos, HhywFinancesummary.class);
        return baseMapper.saveBatchCom(HhywFinancesummarys);
    }

    @Override
    public HhywFinancesummaryVo queryLatestByEmployeeId(Long employeeId) {
        HhywFinancesummaryVo vo = baseMapper.selectLatestVoByEmployeeId(employeeId.toString());
        if (vo != null && vo.getEmployeeId() != null) {
            if (StrUtil.isNotBlank(vo.getEmployeeName())) {
                vo.setEmployeeNameDisplay(vo.getEmployeeNo() + "-" + vo.getEmployeeName());
            }
        }
        return vo;
    }

    @Override
    public List<HhywFinancesummaryVo> queryAllByEmployeeId(Long employeeId) {
        return baseMapper.selectVoAllById(employeeId);
    }

    @Override
    public void exportExcel(HhywFinancesummaryBo bo, HttpServletResponse response) {
        List<HhywFinancesummaryVo> list = baseMapper.selectVoListEx(bo);

        // 运行时排除字段
        Set<String> excludeFields = new HashSet<>(Arrays.asList(
            "rowNumber", "recDate", "coName", "rano", "orderNo", "itemType", "currencyCode", "amntfeeSum", "slexchRate",
            "amntfeeaSum", "dueAmount", "zcexchRate", "dueAmountS", "oveRage", "employeeId", "sysDate", "szType", "employeeNameDisplay"
        ));

        try {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("进口资金台账详情", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

            EasyExcel.write(response.getOutputStream(), HhywFinancesummaryVo.class)
                .excludeColumnFiledNames(excludeFields)
                .sheet("进口资金台账详情")
                .doWrite(list);

        } catch (IOException e) {
            throw new RuntimeException("导出失败", e);
        }

    }
}
