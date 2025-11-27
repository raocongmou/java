package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.Baobiao;
import org.dromara.system.domain.BaobiaoSignout;
import org.dromara.system.domain.vo.baobiao.*;

import java.util.List;

@Mapper
public interface BaobiaoMapper extends BaseMapper<Baobiao> {
    Page<SettleDeptEmpVO> getSettleDeptEmpList(@Param("page") Page<SettleDeptEmpVO> page, String startdate, String enddate, String deptname, Integer employeeid);

    Page<StatSettleDeptVo> getStatSettleDept(@Param("page") Page<Object> build, String tenantId, String startdate, String enddate, String deptname);

    Page<InvDeptEmpVo> getInvDeptEmp(@Param("page") Page<Object> build, String startdateday, String enddateday, String deptname, Integer employeeid);

    Page<DecDeptVo> getDecDept(@Param("page") Page<Object> build, String startdateday, String enddateday, String deptname, String tenantId);

    Page<BaobiaoCountryVo> getBaobiaoCountry(@Param("page") Page<Object> build, String startdateday, String enddateday, String country, String tenantId);

    Page<BaobiaoPdtVo> getBaobiaoPdt(@Param("page") Page<Object> build, String startdateday, String enddateday, String pdtname, String tenantId);

    Page<InvCompareVo> getInvCompare(@Param("page") Page<Object> build, String startdate, String enddate, String ctype, String tenantId);

    Page<BaobiaoInvvipVo> getBaobiaoInvvip(@Param("page") Page<Object> build, String startdate, String enddate, String employeeid, String tenantId);

    Page<ConsignerInvVo> getConsignerInv(@Param("page") Page<Object> build, String startdateday, String enddateday, Integer employeeid, String vendorno, String tenantId);

    Page<ConsignerInvDetailVo> getConsignerInvDetail(@Param("page") Page<Object> build, String startdateday, String enddateday, Integer employeeid, String vendorno);

    Page<BaobiaoSignoutVo> getBaobiaoSignout(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) QueryWrapper<BaobiaoSignout> lqw);

    List<BaobiaoJiesuanVo> getBaobiaoJiesuan(String year, String tenantId);

    Page<BaobiaoAgenttaxVo> getBaobiaoAgenttax(@Param("page") Page<Object> build, String startdate, String enddate, String ctype, String tenantId);

    Page<BaobiaoDrawbackVo> getBaobiaoDrawback(@Param("page") Page<Object> build, String startdate, String enddate, String ctype, String tenantId);

    Page<StatInvoiceDeptDZVo> getStatInvoiceDeptDZ(Page<Object> build, String startdate, String enddate);

    Page<StatInvoiceDeptJSVo> getStatInvoiceDeptJS(Page<Object> build, String startdate, String enddate);

    Page<StatInvoiceDeptKehuVo> getStatInvoiceDeptKehu(Page<Object> build, String startdate, String enddate);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    Page<StatInvoiceDeptYewubuVo> getStatInvoiceDeptYewubu(Page<Object> build, String startdate, String enddate, String tenantId);
}
