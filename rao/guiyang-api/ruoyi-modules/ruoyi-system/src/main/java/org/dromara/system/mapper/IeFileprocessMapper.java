package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeAuditgroupmember;
import org.dromara.system.domain.IeFileprocess;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.FileauditQueryVo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.vo.IeFileprocessVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 审批流程Mapper接口
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Mapper
public interface IeFileprocessMapper extends BaseMapperPlus<IeFileprocess, IeFileprocessVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeFileprocesss
     * @return
    */
    boolean saveBatchCom(List<IeFileprocess> IeFileprocesss);
    List<IeAuditgroupmemberVo> getNextAudit(@Param(Constants.WRAPPER) Wrapper<IeAuditgroupmember> lqw1);

    List<HashMap<String, Object>> getAuditprocess(@Param(Constants.WRAPPER) QueryWrapper<Object> lqw2);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    HashMap<String, Object> spFileaudit(@Param("param") spFileaudit sfa);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    List<HashMap<String, Object>> spGetAuditgroup(@Param("objectno") String objectno, @Param("objid") Integer objid, @Param("objno") String objno, @Param("audittype") Integer audittype, @Param("auditclass") Integer auditclass);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    void pOaFileaudit(@Param("action") String action,@Param("empid") Long empid,@Param("processid") Integer processid,@Param("objectno") String objectno,@Param("objid") Integer objid,@Param("objno") String objno,@Param("auditstatus") String auditstatus,@Param("memo") String memo,@Param("auditgroupno") String auditgroupno,@Param("empid1") Integer empid1);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    ArrayList<HashMap<String, Object>> getAuditTrace(Integer processid, String objectno, Integer objid, String objno);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    List<FileauditQueryVo> spFileauditQuery(String type, String startDateParam, String endDateParam, Integer history, Long empid, String cond);

    HashMap<String, Object> getPaymentsEmpinfo(String objno);

    HashMap<String, Object> getJiesuanEmpinfo(Long objid);

    FileauditQueryVo getForwardsetsEmpinfo(Long objid);

    FileauditQueryVo getFinancManagementsEmpinfo(Long objid);

    HashMap<String, Object> getInvoEmpinfo(String objno);

    HashMap<String, Object> getPurOrderEmpinfo(String objno);

    FileauditQueryVo getPoinvoiceSinfo(String objno);

    Page<IeFileprocessVo> queryPageList(@Param("page") Page<IeFileprocessVo> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeFileprocess> lqw);

    HashMap<String, Object> getHhprotocollocinfo(String objno);

    HashMap<String, Object> getHhywImpnoticsInfo(Long objid);

    HashMap<String, Object> getHhywImpcontractsInfo(Long objid);

    HashMap<String, Object> getHhywWarehousesInfo(Long objid);

    HashMap<String, Object> getHhywImpinvSettlesInfo(Long objid);

    HashMap<String, Object> getHhywIsinvoicesInfo(Long objid);
}
