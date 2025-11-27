package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.checkerframework.checker.units.qual.Prefix;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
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
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.domain.vo.FileauditQueryVo;
import org.dromara.system.domain.vo.HhywImpnoticsVo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeFileprocessBo;
import org.dromara.system.domain.vo.IeFileprocessVo;
import org.dromara.system.mapper.IeFileprocessMapper;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.*;

import static org.checkerframework.checker.units.qual.Prefix.one;

/**
 * 审批流程Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-04
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeFileprocessServiceImpl extends ServiceImpl<IeFileprocessMapper, IeFileprocess> implements IIeFileprocessService {

    private final IeFileprocessMapper baseMapper;

    /**
     * 查询审批流程
     *
     * @param processid 主键
     * @return 审批流程
     */
    @Override
    public IeFileprocessVo queryById(Long processid) {
        return baseMapper.selectVoById(processid);
    }

    /**
     * 分页查询审批流程列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批流程分页列表
     */
    @Override
    public TableDataInfo<IeFileprocessVo> queryPageList(IeFileprocessBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeFileprocess> lqw = buildQueryWrapper(bo);
        lqw.eq(IeFileprocess::getEmployeeid, LoginHelper.getLoginUser().getEmployeeid());
//        Page<IeFileprocessVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        Page<IeFileprocessVo> result = baseMapper.queryPageList(pageQuery.build(), lqw);
        List<IeFileprocessVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的审批流程列表
     *
     * @param bo 查询条件
     * @return 审批流程列表
     */
    @Override
    public List<IeFileprocessVo> queryList(IeFileprocessBo bo) {
        LambdaQueryWrapper<IeFileprocess> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeFileprocess> buildQueryWrapper(IeFileprocessBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeFileprocess> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getProcessid() != null, IeFileprocess::getProcessid, bo.getProcessid());
        lqw.eq(bo.getObjid() != null, IeFileprocess::getObjid, bo.getObjid());
        lqw.eq(StringUtils.isNotBlank(bo.getObjno()), IeFileprocess::getObjno, bo.getObjno());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), IeFileprocess::getObjectno, bo.getObjectno());
        lqw.like(StringUtils.isNotBlank(bo.getObjname()), IeFileprocess::getObjname, bo.getObjname());

        lqw.between(params.get("beginObjdate1") != null && params.get("endObjdate1") != null,
            IeFileprocess::getObjdate1, params.get("beginObjdate1"), params.get("endObjdate1"));

        lqw.eq(bo.getObjpriority() != null, IeFileprocess::getObjpriority, bo.getObjpriority());
        lqw.eq(bo.getEmployeeid() != null, IeFileprocess::getEmployeeid, bo.getEmployeeid());
        lqw.eq(bo.getDeptid() != null, IeFileprocess::getDeptid, bo.getDeptid());
        lqw.eq(bo.getObjdate() != null, IeFileprocess::getObjdate, bo.getObjdate());
        lqw.eq(bo.getLastauditdate() != null, IeFileprocess::getLastauditdate, bo.getLastauditdate());
        lqw.eq(StringUtils.isNotBlank(bo.getProposerCmnt()), IeFileprocess::getProposerCmnt, bo.getProposerCmnt());
        lqw.eq(bo.getEmployeeid1() != null, IeFileprocess::getEmployeeid1, bo.getEmployeeid1());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditgroupno()), IeFileprocess::getAuditgroupno, bo.getAuditgroupno());

        lqw.eq(StringUtils.isNotBlank(bo.getStatusflag()), IeFileprocess::getStatusflag, bo.getStatusflag());
        lqw.eq(StringUtils.isNotBlank(bo.getUndoflag()), IeFileprocess::getUndoflag, bo.getUndoflag());
        lqw.eq(bo.getUndodate() != null, IeFileprocess::getUndodate, bo.getUndodate());
        lqw.eq(StringUtils.isNotBlank(bo.getControl1()), IeFileprocess::getControl1, bo.getControl1());
        lqw.eq(StringUtils.isNotBlank(bo.getControl2()), IeFileprocess::getControl2, bo.getControl2());
        lqw.eq(bo.getAuditClass() != null, IeFileprocess::getAuditClass, bo.getAuditClass());
        lqw.eq(StringUtils.isNotBlank(bo.getContral()), IeFileprocess::getContral, bo.getContral());
        lqw.eq(bo.getEmployeeid2() != null, IeFileprocess::getEmployeeid2, bo.getEmployeeid2());
        lqw.eq(bo.getApplytype() != null, IeFileprocess::getApplytype, bo.getApplytype());
        lqw.eq(bo.getTableid() != null, IeFileprocess::getTableid, bo.getTableid());
        lqw.eq(bo.getObjdate2() != null, IeFileprocess::getObjdate2, bo.getObjdate2());
        lqw.eq(StringUtils.isNotBlank(bo.getUndomemo()), IeFileprocess::getUndomemo, bo.getUndomemo());
        if (bo.getType() != null) {
            if (ObjectUtil.equals(bo.getType(), "WAITORUP")) {
                String applystr = "(statusflag = 'S' or statusflag = 'S1' or statusflag = 'UP' or statusflag = 'U1' or undoflag = 'Y')";
                lqw.apply(applystr);
            } else if (ObjectUtil.equals(bo.getType(), "UNDO")) {
                String applystr = "(statusflag <> 'UN' and statusflag <> 'UA' and undoflag = 'Y' )";
                lqw.apply(applystr);
            } else if (ObjectUtil.equals(bo.getType(), "PASS")) {
                String applystr = "( statusflag = 'Y' or statusflag = 'Y1')";
                lqw.apply(applystr);
            } else if (ObjectUtil.equals(bo.getType(), "FAIL")) {
                String applystr = "( statusflag = 'N' or statusflag = 'N1')";
                lqw.apply(applystr);
            } else if (ObjectUtil.equals(bo.getType(), "OK")) {
                String applystr = "( statusflag = 'UN' or statusflag = 'UA')";
                lqw.apply(applystr);
            }
        }
        return lqw;
    }

    /**
     * 新增审批流程
     *
     * @param bo 审批流程
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeFileprocessBo bo) {
        IeFileprocess add = MapstructUtils.convert(bo, IeFileprocess.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setProcessid(add.getProcessid());
        }
        return flag;
    }

    /**
     * 修改审批流程
     *
     * @param bo 审批流程
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeFileprocessBo bo) {
        IeFileprocess update = MapstructUtils.convert(bo, IeFileprocess.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeFileprocess entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除审批流程信息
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
     *
     * @param IeFileprocessBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeFileprocessBo> IeFileprocessBos) {
        List<IeFileprocess> IeFileprocesss = BeanUtil.copyToList(IeFileprocessBos, IeFileprocess.class);
        return baseMapper.saveBatchCom(IeFileprocesss);
    }


    /**
     * 获取下一级审批人信息
     */
    @Override
    public List<IeAuditgroupmemberVo> getNextAudit(Map<String, Object> map) {
        JSONObject param = JSONUtil.parseObj(map);
        if (ObjectUtil.isEmpty(param.getStr("deptid")) || ObjectUtil.isEmpty(param.getStr("objectno")) || ObjectUtil.isEmpty(param.getStr("auditclass"))) {
            throw new ServiceException("deptid、objectno、auditclass是不填参数，不能为空");
        }
        LambdaQueryWrapper<IeAuditgroupmember> lqw1 = Wrappers.lambdaQuery(IeAuditgroupmember.class);
        lqw1.eq(IeAuditgroupmember::getDeptid, param.getStr("deptid"))
            .eq(IeAuditgroupmember::getObjectno, param.getStr("objectno"))
            .eq(IeAuditgroupmember::getAuditclass, param.getStr("auditclass"));
        List<IeAuditgroupmemberVo> lists = baseMapper.getNextAudit(lqw1);
        CommTools.clearStrBlank(lists);
        return lists;
    }

    /**
     * 获取执行审批情况 未知
     *
     * @param map
     * @return
     */
    @Override
    public List<HashMap<String, Object>> getAuditprocess(Map<String, Object> map) {
        JSONObject param = JSONUtil.parseObj(map);
        if (ObjectUtil.isEmpty(param.getStr("objid")) || ObjectUtil.isEmpty(param.getStr("objectno")) || ObjectUtil.isEmpty(param.getStr("objno"))) {
            throw new ServiceException("objid、objectno、objno，不能为空");
        }

        //先查进程
        LambdaQueryWrapper<IeFileprocess> lqw1 = Wrappers.lambdaQuery(IeFileprocess.class);
        lqw1.eq(IeFileprocess::getObjid, param.getStr("objid"))
            .eq(IeFileprocess::getObjno, param.getStr("objno"))
            .eq(IeFileprocess::getObjectno, param.getStr("objectno"));

        IeFileprocess onefp = Db.getOne(lqw1);
        if (ObjectUtil.isEmpty(onefp)) {
            return CollUtil.newArrayList();
        }
        QueryWrapper<Object> lqw2 = new QueryWrapper<>();
        lqw2.eq("ProcessId", onefp.getProcessid());
        List<HashMap<String, Object>> res = baseMapper.getAuditprocess(lqw2);
        CommTools.clearStrBlank(res);

        return res;
    }





    @Override
    public int auditcancel(spFileaudit spf) {
        if (ObjectUtil.isEmpty(spf.getObjid()) || ObjectUtil.isEmpty(spf.getObjectno()) || ObjectUtil.isEmpty(spf.getObjno())) {
            throw new ServiceException("objid、objectno、objno，不能为空");
        }
        LambdaQueryWrapper<IeFileprocess> lqw1 = Wrappers.lambdaQuery(IeFileprocess.class);
        lqw1.eq(IeFileprocess::getObjid, spf.getObjid())
            .eq(IeFileprocess::getObjno, spf.getObjno())
            .eq(IeFileprocess::getObjectno, spf.getObjectno());

        IeFileprocess onefp = Db.getOne(lqw1);
        if (ObjectUtil.isEmpty(onefp)) {
            throw new ServiceException("没有找到审批流程");
        }

        onefp.setUndoflag("Y");
        onefp.setUndodate(DateUtil.date());

        return baseMapper.updateById(onefp);

    }


    /**
     * 获取下一级审批组信息sp_get_auditgroup
     *
     * @param param --	@objectno	varchar(10)		文件标识
     *              --	@objid		int				文件id   如果没有就传 0
     *              --	@objno		varchar(30)		文件编号
     *              --	@audittype	tinyint			--审批类型（1：正常审批；2：异常审批）
     *              --	@auditclass tinyint			--审批级次
     * @return
     */
    @Override
    public List<HashMap<String, Object>> spGetAuditgroup(Map<String, Object> param) {
//        List<HashMap<String, Object>> hashMaps = CollUtil.newArrayList();
        List<HashMap<String, Object>> hashMaps = baseMapper.spGetAuditgroup(StrUtil.trim(Convert.toStr(param.get("objectno"))),
            Convert.toInt(param.get("objid")), Convert.toStr(param.get("objno")), Convert.toInt(param.get("audittype")), Convert.toInt(param.get("auditclass")));
        return hashMaps;
    }

    @Override
    public List<HashMap<String, Object>> spGetAuditgroup(spFileaudit spf) {
        List<HashMap<String, Object>> hashMaps = baseMapper.spGetAuditgroup(StrUtil.trim(Convert.toStr(spf.getObjectno())),
            Convert.toInt(spf.getObjid()), Convert.toStr(spf.getObjno()), Convert.toInt(spf.getApplytype()), Convert.toInt(spf.getAuditclass()));


        return hashMaps;
    }


    /**
     * 提交审批
     * 此方法用于提交审批流程，根据提供的审批文件和员工ID，执行相应的审批操作
     *
     * @param spf   审批文件对象，包含审批所需的各种信息和参数
     * @param empid 员工ID，表示提交审批的员工
     * @return
     */
    @Override
    public Integer apply(spFileaudit spf, Long empid) {
        Integer auditman = ObjectUtil.isNotEmpty(spf.getAuditmode()) && (spf.getAuditmode() == 2) ? spf.getAuditman() : 0;
        String auditgroupno = Convert.toStr(spf.getAuditgroupno());
        if (ObjectUtil.isEmpty(auditgroupno)) {
            throw new ServiceException("审批组为空");
        }

        baseMapper.pOaFileaudit("apply", empid, 0, spf.getObjectno(), spf.getObjid(), spf.getObjno(), "S", spf.getProposercmnt(), auditgroupno, auditman);
        return 1;


    }

    /**
     * 执行审批
     *
     * @param spf   spFileaudit类型的对象，包含了审批所需的文件信息
     * @param empid 执行审批的员工ID，用于记录是谁进行了审批操作
     */
    @Override
    public void audit(spFileaudit spf, Long empid) {
//        Integer auditman = ObjectUtil.isNotEmpty(spf.getAuditmode()) && (spf.getAuditmode() == 2) ? spf.getAuditman() : 0;
        List<HashMap<String, Object>> hashMaps = CollUtil.newArrayList();
        //判断不能撤销审批的情况
        //查询审批组信息   applytype  1  正常审批  2 异常审批
        int applytype = ObjectUtil.isEmpty(spf.getApplytype()) ? 1 : Convert.toInt(spf.getApplytype());
        int auditclass = ObjectUtil.isEmpty(spf.getAuditclass()) ? null : Convert.toInt(spf.getAuditclass()) + 1;
        List<HashMap<String, Object>> auditgroup = baseMapper.spGetAuditgroup(spf.getObjectno(), spf.getObjid(), spf.getObjno(), applytype, auditclass);
        String auditgroupno = Convert.toStr(auditgroup.get(0).get("auditgroupno"));
        Integer auditman = ObjectUtil.isNotEmpty(auditgroup.get(0).get("auditman")) ? Convert.toInt(auditgroup.get(0).get("auditman")) : 0;
        spf.setAuditman(Convert.toInt(empid));


        //修改单据状态
        /**
         * 不同意，如果是申请撤销，不用改变，如果是申请审批，审批状态改为N，
         * 同意，如果是申请撤销，就是UN,如果是申请审批，有下级审批组，就是上报UP,没有下级审批组，就是同意Y
         */
        if (ObjectUtil.equals(spf.getAuditstatus(), "N")) {
            auditgroupno = "";
            auditman = 0;
            //不同意
            if (ObjectUtil.equals(spf.getStatusflag(), "S") && Objects.equals(spf.getUndoflag(), "Y")) {
                //申请撤销

            } else if (ObjectUtil.equals(spf.getStatusflag(), "S") || ObjectUtil.equals(spf.getStatusflag(), "UP")) {
                //申请审批
                this.editObjAuditStatus(spf, "N");
            }
        } else if (ObjectUtil.equals(spf.getAuditstatus(), "Y")) {

            //同意
            if (Objects.equals(spf.getUndoflag(), "Y")) {
                //申请撤销
                this.editObjAuditStatus(spf, "UN");
                this.afterAuditCancel(spf);
            } else if ((ObjectUtil.equals(spf.getStatusflag(), "S") || ObjectUtil.equals(spf.getStatusflag(), "UP")) && ObjectUtil.isNotEmpty(auditgroupno)) {
                //申请审批  有下级审批组
                this.editObjAuditStatus(spf, "UP");
            } else if ((ObjectUtil.equals(spf.getStatusflag(), "S") || ObjectUtil.equals(spf.getStatusflag(), "UP")) && ObjectUtil.isEmpty(auditgroupno)) {
                //申请审批  没有下级审批组  通过
                this.editObjAuditStatus(spf, "Y");
                this.afterAuditFinish(spf);
            }
        }

        baseMapper.pOaFileaudit("audit", empid, spf.getProcessid(), spf.getObjectno(), spf.getObjid(), spf.getObjno(), spf.getAuditstatus(), spf.getProposercmnt(), auditgroupno, auditman);
    }

    /**
     * 同意撤销审批 ，
     * @param spf
     */
    private void afterAuditCancel(spFileaudit spf) {
        if (ObjectUtil.equals(spf.getObjectno(), "PM09")) {
            //付款通知单触发逻辑
            ErpIePaymentService erpIePaymentService = SpringUtils.getBean(ErpIePaymentService.class);
            erpIePaymentService.AuditCancelHandle(spf);

        }else if (ObjectUtil.equals(spf.getObjectno(), "JS02")){
            //进口结算单
            IHhywImpinvSettlesService hhywImpinvSettlesService = SpringUtils.getBean(IHhywImpinvSettlesService.class);
            hhywImpinvSettlesService.AuditCancelHandle(spf);
        }
    }

    /**
     * 完成审批 ，整个流程结束，触发后续操作
     * @param spf
     */
    public void afterAuditFinish(spFileaudit spf) {
        Integer userId = LoginHelper.getLoginUser().getEmployeeid().intValue();
        //判断是什么类型的单据
        if (ObjectUtil.equals(spf.getObjectno(), "PM09")) {
            //付款通知单触发逻辑
            ErpIePaymentService erpIePaymentService = SpringUtils.getBean(ErpIePaymentService.class);


            erpIePaymentService.AuditPassHandle(spf);

        } else if (ObjectUtil.equals(spf.getObjectno(), "SM17" ) || ObjectUtil.equals(spf.getObjectno(), "LC04")) {
            //进口到单 或者 进口信用证
            IHhywImpnoticsService hhywImpnoticsService = SpringUtils.getBean(IHhywImpnoticsService.class);
            hhywImpnoticsService.AuditPassHandle(spf);

        }else if(ObjectUtil.equals(spf.getObjectno(), "PM26")){
            //国内销售开票
            IHhywIsinvoicesService hhywIsinvoicesService = SpringUtils.getBean(IHhywIsinvoicesService.class);
            hhywIsinvoicesService.AuditPassHandle(spf);
        }else if (ObjectUtil.equals(spf.getObjectno(), "SM14")){
            //进口订单
            IHhywImpcontractsService hhywImpcontractsService = SpringUtils.getBean(IHhywImpcontractsService.class);
            hhywImpcontractsService.AuditPassHandle(spf);

        }else if (ObjectUtil.equals(spf.getObjectno(), "PM07") || ObjectUtil.equals(spf.getObjectno(), "PM08")){
            // 出入库单
            IHhywWarehousesService hhywWarehousesService = SpringUtils.getBean(IHhywWarehousesService.class);
            hhywWarehousesService.AuditPassHandle(spf);
        }else if (ObjectUtil.equals(spf.getObjectno(), "JS02")){
            //进口结算单
            IHhywImpinvSettlesService hhywImpinvSettlesService = SpringUtils.getBean(IHhywImpinvSettlesService.class);
            hhywImpinvSettlesService.AuditPassHandle(spf);
        }
    }

    /**
     * 修改对应的单据的审批状态
     *
     * @param spf         前端传的参数
     * @param auditstatus 要修改的审批状态
     */
    private void editObjAuditStatus(spFileaudit spf, String auditstatus) {
        //根据objectno 判断是哪种单据
        String objectno = spf.getObjectno();
        if (ObjectUtil.equals(objectno, "PM09")) {
            //付款单
            LambdaUpdateWrapper<IePayments> lau = Wrappers.lambdaUpdate(IePayments.class);
            lau.eq(IePayments::getPayNo, spf.getObjno());
            lau.set(IePayments::getAuditStatus, auditstatus);
            Db.update(lau);
        } else if (ObjectUtil.equals(objectno, "JS20")) {
            //出口结算单
            LambdaUpdateWrapper<IeJiesuanS> lau = Wrappers.lambdaUpdate(IeJiesuanS.class);
            lau.eq(IeJiesuanS::getSID, spf.getObjid());
            lau.set(IeJiesuanS::getAuditstatus, auditstatus);
            Db.update(lau);
        } else if (ObjectUtil.equals(objectno, "SU02")) {
            //远期结汇  IeForwardsets
            LambdaUpdateWrapper<IeForwardsets> lau = Wrappers.lambdaUpdate(IeForwardsets.class);
            lau.eq(IeForwardsets::getPkid, spf.getObjid());
            lau.set(IeForwardsets::getAuditstatus, auditstatus);
            Db.update(lau);
        } else if (ObjectUtil.equals(objectno, "SU03")) {
            //融资管理  IeFinancManagements
            LambdaUpdateWrapper<IeFinancManagements> lau = Wrappers.lambdaUpdate(IeFinancManagements.class);
            lau.eq(IeFinancManagements::getPkid, spf.getObjid());
            lau.set(IeFinancManagements::getAuditstatus, auditstatus);
            Db.update(lau);
        } else if (ObjectUtil.equals(objectno, "SD01")) {
            //出口单证
            LambdaUpdateWrapper<IeInvoices> lau = Wrappers.lambdaUpdate(IeInvoices.class);
            lau.eq(IeInvoices::getInvoiceNo, spf.getObjno());
            lau.set(IeInvoices::getAUDITSTATU, auditstatus);
            Db.update(lau);
        } else if (ObjectUtil.equals(objectno, "PM02")) {
            //国内采购合同
            LambdaUpdateWrapper<IePurchaseorders> lau = Wrappers.lambdaUpdate(IePurchaseorders.class);
            lau.eq(IePurchaseorders::getPONo, spf.getObjno());
            lau.set(IePurchaseorders::getAuditStatus, auditstatus);
            Db.update(lau);
        } else if (ObjectUtil.equals(objectno, "PI01")) {
            //采购发票登记
            LambdaUpdateWrapper<IePoinvoices> lau = Wrappers.lambdaUpdate(IePoinvoices.class);
            lau.eq(IePoinvoices::getPOInvoiceNo, spf.getObjno());
            lau.set(IePoinvoices::getAuditStatu, auditstatus);
            Db.update(lau);
        } else if (ObjectUtil.equals(objectno, "PM30")) {
            //进口协议
            LambdaUpdateWrapper<HhywProtocolloc> lau = Wrappers.lambdaUpdate(HhywProtocolloc.class);
            lau.eq(HhywProtocolloc::getProtocolno, spf.getObjno());
            lau.set(HhywProtocolloc::getAuditstatus, auditstatus);
            Db.update(lau);
        }else if (ObjectUtil.equals(objectno, "SM17") || ObjectUtil.equals(objectno, "LC04")){
            //进口到单  或者 进口信用证
            LambdaUpdateWrapper<HhywImpnotics> upw = Wrappers.lambdaUpdate(HhywImpnotics.class)
                .eq(HhywImpnotics::getImpNoticNo, spf.getObjno())
                .eq(HhywImpnotics::getImpNoticsId, spf.getObjid())
                .set(HhywImpnotics::getAuditstatus, auditstatus);
            Db.update(upw);
        } else if (ObjectUtil.equals(objectno, "SM14")) {
            //进口订单
            LambdaUpdateWrapper<HhywImpcontracts> upw = Wrappers.lambdaUpdate(HhywImpcontracts.class);
            upw.eq(HhywImpcontracts::getImpordersid, spf.getObjid());
            upw.set(HhywImpcontracts::getAuditstatus, auditstatus);
            Db.update(upw);
        }else if (ObjectUtil.equals(objectno, "PM07") || ObjectUtil.equals(objectno, "PM08")) {
            // 出入库单
            LambdaUpdateWrapper<HhywWarehouses> upw = Wrappers.lambdaUpdate(HhywWarehouses.class);
            upw.eq(HhywWarehouses::getWareHsId, spf.getObjid());
            upw.set(HhywWarehouses::getAuditStatus, auditstatus);
            Db.update(upw);
        }else if (ObjectUtil.equals(objectno, "JS02")) {
            //进口结算单
            LambdaUpdateWrapper<HhywImpinvSettles> upw = Wrappers.lambdaUpdate(HhywImpinvSettles.class);
            upw.eq(HhywImpinvSettles::getPkid, spf.getObjid());
            upw.set(HhywImpinvSettles::getAuditstatus, auditstatus);
            Db.update(upw);
        }else if (ObjectUtil.equals(objectno, "PM26")) {
            //国内销售开票
            LambdaUpdateWrapper<HhywIsinvoices> upw = Wrappers.lambdaUpdate(HhywIsinvoices.class);
            upw.eq(HhywIsinvoices::getDocentry, spf.getObjid());
            upw.set(HhywIsinvoices::getAuditstatus, auditstatus);
            Db.update(upw);
        }

    }

    /**
     * 撤销审批
     *
     * @param spf
     */

    @Override
    public void undo(spFileaudit spf, Long empid) {

        Integer auditman = ObjectUtil.isNotEmpty(spf.getAuditmode()) && (spf.getAuditmode() == 2) ? spf.getAuditman() : 0;

        baseMapper.pOaFileaudit("undo", empid, spf.getProcessid(), spf.getObjectno(), spf.getObjid(), spf.getObjno(), "", spf.getProposercmnt(), spf.getAuditgroupno(), auditman);
    }

    /**
     * 获取指定模块的审批情况
     *
     * @param mp
     * @return
     */
    @Override
    public ArrayList<HashMap<String, Object>> getAuditTrace(Map<String, Object> mp) {
        //根据mp中的值objectno、objid、objno去表中ie_fileprocess查出processid
        String objectno = Convert.toStr(mp.getOrDefault("objectno", ""));
        Integer objid = Convert.toInt(mp.getOrDefault("objid", 0));
        String objno = Convert.toStr(mp.getOrDefault("objno", ""));
        if (StrUtil.isBlank(objectno)) {
            throw new ServiceException("objectno不能为空");
        }

        ArrayList<HashMap<String, Object>> ret = baseMapper.getAuditTrace(0, objectno, objid, objno);
        CommTools.clearStrBlank(ret);
        return ret;
    }

    /**
     * 审批人获取执行审批列表  比如待审批、已审批等等
     *
     * @param mp
     * @return
     */
    @Override
    public List<FileauditQueryVo> auditlist(Map<String, Object> mp) {
        //请求参数获取
        JSONObject paramObj = JSONUtil.parseObj(mp);

        //获取开始时间
        String startDate = paramObj.getStr("startDate");

//        Date startDate = paramObj.getDate("startDate",DateUtil.offsetDay(DateUtil.date(),-6));
        String startDateParam = StrUtil.isBlank(startDate) ? DateUtil.format(DateUtil.offsetDay(DateUtil.date(), -6), "yyyy-MM-dd") : startDate;
        //获取结束时间
        String endDate = paramObj.getStr("endDate");
        String endDateParam = StrUtil.isBlank(endDate) ? DateUtil.format(DateUtil.tomorrow(), "yyyy-MM-dd") : endDate;

        //如果结束时间小于开始时间，报错
        if (DateUtil.compare(DateUtil.parse(startDateParam), DateUtil.parse(endDateParam)) > 0) {
            throw new ServiceException("开始时间不能大于结束时间");
        }


        //获取当前登录人的id
        LoginUser loginUser = LoginHelper.getLoginUser();
        Long empid = loginUser.getEmployeeid();
//        Long empid = 1988L;
        //获取执行审批的状态
        String type = paramObj.getStr("type");
        type = StrUtil.isBlank(type) ? "WAITORUP" : type;
        //组装其他搜索条件
        String cond = "";
        String objectno = paramObj.getStr("objectno");
        HashMap<Object, Object> condHashMap = MapUtil.newHashMap();
        if (StrUtil.isNotBlank(objectno)) {
            condHashMap.put("objectno", objectno);
        }
        String objno = paramObj.getStr("objno");
        if (StrUtil.isNotBlank(objno)) {
            condHashMap.put("objno", objno);
        }

        if (MapUtil.isNotEmpty(condHashMap)) {
            cond = MapUtil.join(condHashMap, ";", "=");
        }


        List<FileauditQueryVo> ret = baseMapper.spFileauditQuery(type, startDateParam, endDateParam, 0, empid, cond);
        CommTools.clearStrBlank(ret);
        //循环ret
        for (FileauditQueryVo fileauditQueryVo : ret) {
//            if (ObjectUtil.isNotEmpty(fileauditQueryVo.getUndoflag()) && fileauditQueryVo.getUndoflag().equals("UP")) {
//                fileauditQueryVo.setStatusflag("上报");
//            } else if (ObjectUtil.isNotEmpty(fileauditQueryVo.getStatusflag()) && fileauditQueryVo.getStatusflag().equals("S")) {
//                fileauditQueryVo.setStatusflag("申请审批");
//            }

            this.addExt(fileauditQueryVo);


        }
        return ret;
    }

    /**
     * 判断可执行的按钮状态
     *
     * @param param
     * @return
     */
    @Override
    public JSONObject checkbtn(JSONObject param) {
        JSONObject ret = new JSONObject();
        spFileaudit spf = param.toBean(spFileaudit.class);
        IeFileprocessVo ieFileprocessVo = this.baseMapper.selectVoById(spf.getProcessid());
        CommTools.clearStrBlankone(ieFileprocessVo);
        //先判断撤销审批按钮
        if (ObjectUtil.equals(ieFileprocessVo.getUndoflag(), "Y")) {
            ret.put("cexiao", true);
        } else {
            ret.put("cexiao", false);
        }

        /**
         * 判断按钮状态
         * 审批状态为申请审批(S)或上报（UP），申请撤销标记(undoflag)不为Y
         * 还要判断用户是否是当前审批组的成员
         * ie_auditgroupmember表的数据，根据审批组编号(auditgroupno)来查找
         */
        boolean b = (ObjectUtil.equals(ieFileprocessVo.getStatusflag(), "S")
            || ObjectUtil.equals(ieFileprocessVo.getStatusflag(), "UP"))
            && !ObjectUtil.equals(ieFileprocessVo.getUndoflag(), "Y");
        LambdaQueryWrapper<IeAuditgroupmember> lqwmember = Wrappers.lambdaQuery(IeAuditgroupmember.class);
        lqwmember.eq(IeAuditgroupmember::getAuditgroupno, ieFileprocessVo.getAuditgroupno());
        List<IeAuditgroupmember> m = Db.list(lqwmember);
        List<Long> employeeids = CollUtil.getFieldValues(m, "employeeid", Long.class);
        //当前登录人的userid是否在employeeids内
        boolean contains = CollUtil.contains(employeeids, LoginHelper.getLoginUser().getEmployeeid());
        if (b && contains) {

            ret.put("jielun", true);
        } else {
            ret.put("jielun", false);
        }


        return ret;
    }

    /**
     * 统一提交审批方法
     *
     * @param spf
     * @param userId
     * @return
     */
    @Override
    public boolean auditapply(spFileaudit spf, Long userId) {

        spf.setApplytype(1);
        spf.setAuditclass(1);

        List<HashMap<String, Object>> hashMaps = this.spGetAuditgroup(spf);
        HashMap<String, Object> adg = hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0) {
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag == 1 || flag == 2) {
            auditstatus = "Y2"; // 同意无需审批

            this.afterAuditapply(spf, auditstatus);
            return true;

        } else if (flag == 3 || flag == 4 || flag == 5) {
            auditstatus = "S"; // 审批中

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)) {
                throw new ServiceException("审批组为空");
            }

            spf.setAuditgroupno(auditgroupno);
            this.apply(spf, userId);

            this.afterAuditapply(spf, auditstatus);
            return true;
        }

        return true;

    }

    /**
     * 提交审批后续处理
     *
     * @param spf
     * @param auditstatus
     * @return
     */
    private boolean afterAuditapply(spFileaudit spf, String auditstatus) {

        this.editObjAuditStatus(spf, auditstatus);

        //没有对应的设置
        return true;
    }

    /**
     * 统一 撤销审批 方法
     * @param spf
     * @param userId
     * @return
     */
    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        String auditstatus = "";
        String objectno = spf.getObjectno();
        if (ObjectUtil.equals(objectno, "PM09")) {
            //付款单
            LambdaQueryWrapper<IePayments> lqw = Wrappers.lambdaQuery(IePayments.class);
            lqw.eq(IePayments::getPayNo, spf.getObjno());
            IePayments one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditStatus();
        } else if (ObjectUtil.equals(objectno, "JS20")) {
            //出口结算单
            LambdaQueryWrapper<IeJiesuanS> lqw = Wrappers.lambdaQuery(IeJiesuanS.class);
            lqw.eq(IeJiesuanS::getSID, spf.getObjid());
            IeJiesuanS one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        } else if (ObjectUtil.equals(objectno, "SU02")) {
            //远期结汇  IeForwardsets
            LambdaQueryWrapper<IeForwardsets> lqw = Wrappers.lambdaQuery(IeForwardsets.class);
            lqw.eq(IeForwardsets::getPkid, spf.getObjid());
            IeForwardsets one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        } else if (ObjectUtil.equals(objectno, "SU03")) {
            //融资管理  IeFinancManagements
            LambdaQueryWrapper<IeFinancManagements> lqw = Wrappers.lambdaQuery(IeFinancManagements.class);
            lqw.eq(IeFinancManagements::getPkid, spf.getObjid());
            IeFinancManagements one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        } else if (ObjectUtil.equals(objectno, "SD01")) {
            //出口单证
            LambdaQueryWrapper<IeInvoices> lqw = Wrappers.lambdaQuery(IeInvoices.class);
            lqw.eq(IeInvoices::getInvoiceNo, spf.getObjno());
            IeInvoices one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAUDITSTATU();
        } else if (ObjectUtil.equals(objectno, "PM02")) {
            //国内采购合同
            LambdaQueryWrapper<IePurchaseorders> lqw = Wrappers.lambdaQuery(IePurchaseorders.class);
            lqw.eq(IePurchaseorders::getPONo, spf.getObjno());
            IePurchaseorders one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditStatus();
        } else if (ObjectUtil.equals(objectno, "PI01")) {
            //采购发票登记
            LambdaQueryWrapper<IePoinvoices> lqw = Wrappers.lambdaQuery(IePoinvoices.class);
            lqw.eq(IePoinvoices::getPOInvoiceNo, spf.getObjno());
            IePoinvoices one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditStatu();
        } else if (ObjectUtil.equals(objectno, "PM30")) {
            //进口协议
            LambdaQueryWrapper<HhywProtocolloc> lqw = Wrappers.lambdaQuery(HhywProtocolloc.class);
            lqw.eq(HhywProtocolloc::getProtocolno, spf.getObjno());
            HhywProtocolloc one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        }else if(objectno.equals("SM17") || objectno.equals("LC04")){
            //进口到单 或者 进口信用证
            LambdaQueryWrapper<HhywImpnotics> lqw = Wrappers.lambdaQuery(HhywImpnotics.class);
            lqw.eq(HhywImpnotics::getImpNoticNo, spf.getObjno());
            HhywImpnotics one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        } else if (ObjectUtil.equals(objectno, "SM14")) {
            //进口订单
            LambdaQueryWrapper<HhywImpcontracts> lqw = Wrappers.lambdaQuery(HhywImpcontracts.class);
            lqw.eq(HhywImpcontracts::getImpordersid, spf.getObjid());
            HhywImpcontracts one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        }else if (ObjectUtil.equals(objectno, "PM07") || ObjectUtil.equals(objectno, "PM08")) {
            // 出入库单
            LambdaQueryWrapper<HhywWarehouses> lqw = Wrappers.lambdaQuery(HhywWarehouses.class);
            lqw.eq(HhywWarehouses::getWareHsId, spf.getObjid());
            HhywWarehouses one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditStatus();
        } else if (ObjectUtil.equals(objectno, "PM26")) {
            //国内销售开票
            LambdaQueryWrapper<HhywIsinvoices> lqw = Wrappers.lambdaQuery(HhywIsinvoices.class);
            lqw.eq(HhywIsinvoices::getDocentry, spf.getObjid());
            HhywIsinvoices one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        }else if (ObjectUtil.equals(objectno, "JS02")){
            //进口结算单
            LambdaQueryWrapper<HhywImpinvSettles> lqw = Wrappers.lambdaQuery(HhywImpinvSettles.class);
            lqw.eq(HhywImpinvSettles::getPkid, spf.getObjid());
            HhywImpinvSettles one = Db.getOne(lqw, false);
            auditstatus = ObjectUtil.isEmpty(one) ? "" : one.getAuditstatus();
        }


        if (ObjectUtil.isNotEmpty(auditstatus)){
            this.afterAuditcancel(spf, userId, auditstatus);
        }

        return true;
    }


    /**
     * 撤销审批后执行
     *
     * @param spf
     * @return
     */
    @Override
    public boolean afterAuditcancel(spFileaudit spf, Long userId, String auditstatus) {

        // 只有不是“同意无需审批”状态时才能撤销
        if (ObjectUtil.notEqual(auditstatus, "Y2")) {
            this.undo(spf, userId);
        }
        return true;
    }

    @Autowired
    private VEmpService vempService;


    private final IePaymentsServiceImpl mainServiceImpl;

    /**
     * 查询合作方信息等信息
     *
     * @param fileauditQueryVo
     */
    private void addExt(FileauditQueryVo fileauditQueryVo) {
        //查询申请人名字
        VEmp emp = vempService.getOne(new LambdaQueryWrapper<VEmp>().eq(VEmp::getEmployeeid, fileauditQueryVo.getEmployeeid()).select(VEmp::getEmployeename));
        fileauditQueryVo.setEmpname(emp.getEmployeename());

        //查询合作方名字和编号
        FileauditQueryVo info = new FileauditQueryVo();
        if (ObjectUtil.equals("PM09", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjno())) {
            //查询付款通知单
            HashMap<String, Object> resmap = baseMapper.getPaymentsEmpinfo(fileauditQueryVo.getObjno());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        } else if (ObjectUtil.equals("JS20", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjid())) {
            //结算单
            HashMap<String, Object> resmap = baseMapper.getJiesuanEmpinfo(fileauditQueryVo.getObjid());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        } else if (ObjectUtil.equals("SU02", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjid())) {
            //远期结汇
            info = baseMapper.getForwardsetsEmpinfo(fileauditQueryVo.getObjid());

        } else if (ObjectUtil.equals("SU03", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjid())) {
            //融资管理
            info = baseMapper.getFinancManagementsEmpinfo(fileauditQueryVo.getObjid());
        } else if (ObjectUtil.equals("SD01", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjno())) {

            HashMap<String, Object> resmap = baseMapper.getInvoEmpinfo(fileauditQueryVo.getObjno());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        } else if (ObjectUtil.equals("PM02", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjno())) {
            HashMap<String, Object> resmap = baseMapper.getPurOrderEmpinfo(fileauditQueryVo.getObjno());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        } else if (ObjectUtil.equals("PI01", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjid())) {
            info = baseMapper.getPoinvoiceSinfo(fileauditQueryVo.getObjno());
        } else if (ObjectUtil.equals("PM30", fileauditQueryVo.getObjectno()) && ObjectUtil.isNotEmpty(fileauditQueryVo.getObjno())) {
            //进口协议
            HashMap<String, Object> resmap = baseMapper.getHhprotocollocinfo(fileauditQueryVo.getObjno());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        } else if (ObjectUtil.equals("SM17", fileauditQueryVo.getObjectno()) || ObjectUtil.equals("LC04", fileauditQueryVo.getObjectno())) {
            //进口到单 和 信用证
            HashMap<String, Object> resmap = baseMapper.getHhywImpnoticsInfo(fileauditQueryVo.getObjid());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        } else if (ObjectUtil.equals("SM14", fileauditQueryVo.getObjectno())) {
            //进口订单
            HashMap<String, Object> resmap = baseMapper.getHhywImpcontractsInfo(fileauditQueryVo.getObjid());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        }else if (ObjectUtil.equals("PM07", fileauditQueryVo.getObjectno()) || ObjectUtil.equals("PM08", fileauditQueryVo.getObjectno())) {
            //出入库单
            HashMap<String, Object> resmap = baseMapper.getHhywWarehousesInfo(fileauditQueryVo.getObjid());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        }else if (ObjectUtil.equals("JS02", fileauditQueryVo.getObjectno())) {
            //进口结算单
            HashMap<String, Object> resmap = baseMapper.getHhywImpinvSettlesInfo(fileauditQueryVo.getObjid());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        }else if (ObjectUtil.equals("PM26", fileauditQueryVo.getObjectno())) {
            //国内销售开票
            HashMap<String, Object> resmap = baseMapper.getHhywIsinvoicesInfo(fileauditQueryVo.getObjid());
            info = BeanUtil.toBean(resmap, FileauditQueryVo.class);
            fileauditQueryVo.setObjinfo(resmap);
        }


        fileauditQueryVo.setEmployeename(ObjectUtil.isEmpty(info) ? null : info.getEmployeename());
        fileauditQueryVo.setEmployeeno(ObjectUtil.isEmpty(info) ? null : info.getEmployeeno());
        fileauditQueryVo.setAmount(ObjectUtil.isEmpty(info) ? null : info.getAmount());
    }


}
