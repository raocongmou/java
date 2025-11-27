package org.dromara.system.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateTime;
import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.BaobiaoSignout;
import org.dromara.system.domain.IeVendors;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.vo.baobiao.*;
import org.dromara.system.mapper.BaobiaoMapper;
import org.dromara.system.service.IBaobiaoService;
import org.dromara.system.service.VEmpService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;


@RequiredArgsConstructor
@DS("kingbase")
@Service
public class BaobiaoServiceImpl implements IBaobiaoService {
    @Autowired
    private BaobiaoMapper baseMapper;

    private Dict buildParams(Dict bo) {

        //构建查询参数
        String startdate = bo.getStr("startdate");
        if (StrUtil.isBlank(startdate)){
            startdate = DateUtil.format(DateUtil.offsetMonth(new Date(), -1), "yyyyMM");
//            startdate = "202001";
        }
        String enddate = bo.getStr("enddate");
        if (StrUtil.isBlank(enddate)){
            //等于当月
            enddate = DateUtil.format(new Date(), "yyyyMM");

        }


        Dict params = Dict.create();
        params.put("startdate", startdate);
        params.put("enddate", enddate);

        if(ObjectUtil.isEmpty(bo.getStr("deptname"))){
            bo.set("deptname", "");
        }

        params.put("deptname", bo.getStr("deptname"));

        String startdateday = bo.getStr("startdateday");
        //取当月的1号
        if (StrUtil.isBlank(startdateday)){
            startdateday = DateUtil.format(DateUtil.offsetYear(DateUtil.beginOfMonth(new Date()), -3), "yyyy-MM-dd");
        }

        String enddateday = bo.getStr("enddateday");
        if (StrUtil.isBlank(enddateday)){
            //取下一个月的第一天
            enddateday = DateUtil.format(DateUtil.offsetMonth(DateUtil.beginOfMonth(new Date()), 1), "yyyy-MM-dd");

        }
        params.put("startdateday", startdateday);
        params.put("enddateday", enddateday);


        String country = bo.getStr("country");
        if (StrUtil.isBlank(country)){
            bo.set("country", "");
        }

        params.put("country", bo.getStr("country"));

        String pdtname = bo.getStr("pdtname");
        if (StrUtil.isBlank(pdtname)){
            bo.set("pdtname", "");
        }

        params.put("pdtname", bo.getStr("pdtname"));


        String ctype = bo.getStr("ctype");
        if (StrUtil.isBlank(ctype)){
            bo.set("ctype", "");
        }

        params.put("ctype", bo.getStr("ctype"));


        Integer employeeid = bo.getInt("employeeid");
        if (ObjectUtil.isEmpty(employeeid)){
            bo.set("employeeid", 0);
        }

        params.put("employeeid", bo.get("employeeid"));


        String wlconame = bo.getStr("wlconame");
        if (StrUtil.isBlank(wlconame)){
            bo.set("wlconame", "");
        }

        params.put("wlconame", bo.getStr("wlconame"));

        String year = bo.getStr("year");
        if (StrUtil.isBlank(year)){
            //等于当月
            year = DateUtil.format(new Date(), "yyyy");

        }
        params.put("year", year);

        //单独加上租户
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isBlank(tenantId)){
            throw new ServiceException("无法获取租户信息");
        }

        params.put("tenantId", tenantId);

        return params;
    }

    /**
     * 收汇统计 -- 客户
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<SettleDeptEmpVO> getSettleDeptEmpList(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Integer employeeid = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        Page<SettleDeptEmpVO> res = baseMapper.getSettleDeptEmpList(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"),build.getStr("employeeid"),employeeid);
        return TableDataInfo.build(res);
    }

    /**
     * 收汇统计-部门
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<StatSettleDeptVo> getStatSettleDept(Dict bo, PageQuery pageQuery) {

        //构建查询参数
        Dict build = this.buildParams(bo);
        //单独加上租户
        String tenantId = build.getStr("tenantId");
        Page<StatSettleDeptVo> res = baseMapper.getStatSettleDept(pageQuery.build(),tenantId,build.getStr("startdate"), build.getStr("enddate"),build.getStr("deptname"));
        return TableDataInfo.build(res);
    }

    /**
     * 报关统计-客户
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<InvDeptEmpVo> getInvDeptEmp(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Integer employeeid = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        Page<InvDeptEmpVo> res = baseMapper.getInvDeptEmp(pageQuery.build(),build.getStr("startdateday"), build.getStr("enddateday"),build.getStr("employeeid"),employeeid);
        return TableDataInfo.build(res);
    }

    /**
     * 报关统计-部门
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<DecDeptVo> getDecDept(Dict bo, PageQuery pageQuery) {

        //构建查询参数
        Dict build = this.buildParams(bo);
        //单独加上租户
        String tenantId = build.getStr("tenantId");
        Page<DecDeptVo> res = baseMapper.getDecDept(pageQuery.build(),build.getStr("startdateday"), build.getStr("enddateday"),build.getStr("deptname"),tenantId);
        return TableDataInfo.build(res);
    }

    /**
     * 报关统计-国别
     */
    @Override
    public TableDataInfo<BaobiaoCountryVo> getBaobiaoCountry(Dict bo, PageQuery pageQuery) {

        //构建查询参数
        Dict build = this.buildParams(bo);
        //单独加上租户
        String tenantId = build.getStr("tenantId");
        Page<BaobiaoCountryVo> res = baseMapper.getBaobiaoCountry(pageQuery.build(),build.getStr("startdateday"), build.getStr("enddateday"),build.getStr("country"),tenantId);
        return TableDataInfo.build(res);
    }

    /**
     * 报关统计-商品
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<BaobiaoPdtVo> getBaobiaoPdt(Dict bo, PageQuery pageQuery) {

        //构建查询参数
        Dict build = this.buildParams(bo);
        //单独加上租户
        String tenantId = build.getStr("tenantId");
        Page<BaobiaoPdtVo> res = baseMapper.getBaobiaoPdt(pageQuery.build(),build.getStr("startdateday"), build.getStr("enddateday"),build.getStr("pdtname"),tenantId);
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 出口环比
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<InvCompareVo> getInvCompare(Dict bo, PageQuery pageQuery) {

        //构建查询参数
        Dict build = this.buildParams(bo);
        //判断startdate和enddate是否在同一年

        if(StrUtil.isBlank( bo.getStr("startdate"))){
            build.set("startdate", DateUtil.format(DateUtil.offsetMonth(new Date(), -1), "yyyyMM"));
        }
        if (!this.isSameYear(build.getStr("startdate"), build.getStr("enddate"))){
            throw new ServiceException("起始年份与截止年份不同！");
        }
        if (ObjectUtil.isEmpty(build.getStr("ctype"))){
            throw new ServiceException("类型不能为空");
        }
        Page<InvCompareVo> res = baseMapper.getInvCompare(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"),build.getStr("ctype"),build.getStr("tenantId"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     *  报关VIP客户
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<BaobiaoInvvipVo> getBaobiaoInvvip(Dict bo, PageQuery pageQuery) {
        String employeeid = "";

        //构建查询参数
        Dict build = this.buildParams(bo);
        Page<BaobiaoInvvipVo> res = baseMapper.getBaobiaoInvvip(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"),employeeid,build.getStr("tenantId"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 合作方开票付款情况
     * @param bo
     * @param pageQuery
     * @return
     */

    @Override
    public TableDataInfo<ConsignerInvVo> getConsignerInv(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        String vendorno = "";
        if (ObjectUtil.isNotEmpty(build.getStr("wlconame"))) {
            String wlconame = build.getStr("wlconame");
            LambdaQueryWrapper<IeVendors> ieVendorsLambdaQueryWrapper = Wrappers.lambdaQuery(IeVendors.class);
            ieVendorsLambdaQueryWrapper.eq(IeVendors::getConamec, wlconame);
            IeVendors one = Db.getOne(ieVendorsLambdaQueryWrapper, false);
            vendorno = one.getVendorno();
        }

        Page<ConsignerInvVo> res = baseMapper.getConsignerInv(pageQuery.build(),build.getStr("startdateday"), build.getStr("enddateday"),build.getInt("employeeid"),vendorno,build.getStr("tenantId"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 合作方开票付款情况 明细
     * @param bo
     * @param pageQuery
     * @return
     */

    @Override
    public TableDataInfo<ConsignerInvDetailVo> getConsignerInvDetail(Dict bo, PageQuery pageQuery) {
        Dict build = this.buildParams(bo);
        String vendorno = "";
        if (ObjectUtil.isNotEmpty(build.getStr("wlconame"))) {
            String wlconame = build.getStr("wlconame");
            LambdaQueryWrapper<IeVendors> ieVendorsLambdaQueryWrapper = Wrappers.lambdaQuery(IeVendors.class);
            ieVendorsLambdaQueryWrapper.eq(IeVendors::getConamec, wlconame);
            IeVendors one = Db.getOne(ieVendorsLambdaQueryWrapper, false);
            vendorno = one.getVendorno();
        }

        Page<ConsignerInvDetailVo> res = baseMapper.getConsignerInvDetail(pageQuery.build(),build.getStr("startdateday"), build.getStr("enddateday"),build.getInt("employeeid"),vendorno);
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 签约出货信息表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<BaobiaoSignoutVo> getBaobiaoSignout(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        QueryWrapper<BaobiaoSignout> lqw = Wrappers.query(BaobiaoSignout.class);
        if (ObjectUtil.isNotEmpty(bo.getInt("deptid"))){
            lqw.eq("deptid",bo.getInt("deptid"));
        }
        if (bo.get("beginSigncount") != null && bo.get("endSigncount") != null){
            lqw.between("Signcount", bo.get("beginSigncount"), bo.get("endSigncount"));
        }

        if (bo.get("beginOutcount") != null && bo.get("endOutcount") != null){
            lqw.between("outcount", bo.get("beginOutcount"), bo.get("endOutcount"));
        }
        if (bo.get("beginNooutcount") != null && bo.get("endNooutcount") != null){
            lqw.between("nooutcount",bo.get("beginNooutcount"), bo.get("endNooutcount"));
        }

        Page<BaobiaoSignoutVo> res = baseMapper.getBaobiaoSignout(pageQuery.build(),lqw);
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }
    @Autowired
    private VEmpService vEmpService;
    /**
     * 结算票数统计
     *
     * @param bo
     * @return
     */
    @Override
    public TableDataInfo<BaobiaoJiesuanVo> getBaobiaoJiesuan(Dict bo) {
        Dict build = this.buildParams(bo);
        List<BaobiaoJiesuanVo> res = baseMapper.getBaobiaoJiesuan(build.getStr("year"),build.getStr("tenantId"));
        //循环res
        for (BaobiaoJiesuanVo vo : res) {
            Integer takeoverman = vo.getTakeoverman();
            VEmp emp = vEmpService.getOne(new LambdaQueryWrapper<VEmp>().eq(VEmp::getEmployeeid, takeoverman));
            vo.setEmployeename(emp.getEmployeename());
        }
        return TableDataInfo.build(res);
    }

    /**
     * 代办退税
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<BaobiaoAgenttaxVo> getBaobiaoAgenttax(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Page<BaobiaoAgenttaxVo> res = baseMapper.getBaobiaoAgenttax(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"),build.getStr("ctype"),build.getStr("tenantId"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 一般退税
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<BaobiaoDrawbackVo> getBaobiaoDrawback(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Page<BaobiaoDrawbackVo> res = baseMapper.getBaobiaoDrawback(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"),build.getStr("ctype"),build.getStr("tenantId"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 单据票数统计 -- 单证员
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<StatInvoiceDeptDZVo> getStatInvoiceDeptDZ(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Page<StatInvoiceDeptDZVo> res = baseMapper.getStatInvoiceDeptDZ(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 单据票数统计 -- 结算员
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<StatInvoiceDeptJSVo> getStatInvoiceDeptJS(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Page<StatInvoiceDeptJSVo> res = baseMapper.getStatInvoiceDeptJS(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 单据票数统计 -- 客户
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<StatInvoiceDeptKehuVo> getStatInvoiceDeptKehu(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Page<StatInvoiceDeptKehuVo> res = baseMapper.getStatInvoiceDeptKehu(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }

    /**
     * 单据票数统计 -- 业务部
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<StatInvoiceDeptYewubuVo> getStatInvoiceDeptYewubu(Dict bo, PageQuery pageQuery) {
        //构建查询参数
        Dict build = this.buildParams(bo);
        Page<StatInvoiceDeptYewubuVo> res = baseMapper.getStatInvoiceDeptYewubu(pageQuery.build(),build.getStr("startdate"), build.getStr("enddate"),build.getStr("tenantId"));
        CommTools.clearStrBlank(res.getRecords());
        return TableDataInfo.build(res);
    }


    /**
     * 判断两个日期是否在同一年（使用Hutool工具）
     * @param startdate
     * @param enddate
     * @return
     */
    private boolean isSameYear(String startdate, String enddate) {
        DateTime startdated = DateUtil.parse(startdate,"yyyyMM");
        DateTime enddated = DateUtil.parse(enddate,"yyyyMM");
        int years = startdated.year();
        int yeare = enddated.year();
        // 比较年份部分
        return ObjectUtil.equal(years,yeare);
    }


}
