package org.dromara.system.service.impl;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.DecHeadBo;
import org.dromara.system.domain.bo.DecHeadPageBo;
import org.dromara.system.domain.vo.DecHeadInExcelVo;
import org.dromara.system.domain.vo.DecHeadOutExcelVo;
import org.dromara.system.domain.vo.DecHeadPageVo;
import org.dromara.system.domain.vo.DecHeadVo;
import org.dromara.system.mapper.*;
import org.dromara.system.service.IDecHeadService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 报关单Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class DecHeadServiceImpl extends ServiceImpl<DecHeadMapper, DecHead> implements IDecHeadService {

    private final DecHeadMapper baseMapper;
    private final TCodesMapper codesMapper;
    private final HrDepartmentxMapper hrDepartmentxMapper;
    private final HrEmployeexMapper hrEmployeexMapper;
    private final IeCmpytinfotMapper ieCmpytinfotMapper;

    /**
     * 查询报关单
     *
     * @param entryId 主键
     * @return 报关单
     */
    @Override
    public DecHeadVo queryById(String entryId) {
        return baseMapper.selectVoById(entryId);
    }

    /**
     * 分页查询报关单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报关单分页列表
     */
    @Override
    public TableDataInfo<DecHeadPageVo> queryPageList(DecHeadPageBo bo, PageQuery pageQuery) {
        if (bo.getDdateEnd() != null)
            bo.setDdateEnd(DateUtil.offset(bo.getDdateEnd(), DateField.DAY_OF_MONTH, 1));
        if (bo.getIEDateEnd() != null)
            bo.setIEDateEnd(DateUtil.offset(bo.getIEDateEnd(), DateField.DAY_OF_MONTH, 1));
        if (bo.getConfirmdateEnd() != null)
            bo.setConfirmdateEnd(DateUtil.offset(bo.getConfirmdateEnd(), DateField.DAY_OF_MONTH, 1));
        if (bo.getInvTakeOverDateEnd() != null)
            bo.setInvTakeOverDateEnd(DateUtil.offset(bo.getInvTakeOverDateEnd(), DateField.DAY_OF_MONTH, 1));
        if (StringUtils.isNotBlank(bo.getTradeShortName())) {
            List<IeCmpytinfot> cmps = ieCmpytinfotMapper.selectList(Wrappers.<IeCmpytinfot>lambdaQuery().select(IeCmpytinfot::getCocode, IeCmpytinfot::getConamejc).like(IeCmpytinfot::getConamejc, bo.getTradeShortName()));
            if (cmps.isEmpty()) {
                bo.setTradeShortNames(Collections.singletonList(bo.getTradeShortName()));
            } else {
                bo.setTradeShortNames(cmps.stream().map(o -> StringUtils.trim(o.getCocode())).toList());
            }
        }
        Page<DecHeadPageVo> page = pageQuery.build();
        String otherWhere = "";

        LoginUser loginUser = LoginHelper.getLoginUser();

        if (!StpUtil.hasPermission("system:dechead:admindata")) {
            otherWhere = "(matchflag = 0 or empid = " + loginUser.getEmployeeid() + ")";
        }


        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
            otherWhere = StrUtil.format("employeeid = {} ", loginUser.getEmployeeid());

        }

        List<DecHeadPageVo> list = baseMapper.selectDecHeadPageList(bo, otherWhere, page);
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(list);

        //报关单状态
        List<TCodes> docstatus = codesMapper.selectList(Wrappers.<TCodes>lambdaQuery()
            .select(TCodes::getCode, TCodes::getNamec).eq(TCodes::getCodeobj, "DocStatus"));
        //监管方式
        List<TCodes> tradeMode = codesMapper.selectList(Wrappers.<TCodes>lambdaQuery()
            .select(TCodes::getCode, TCodes::getNamec).eq(TCodes::getCodeobj, "Supervise"));
        //指运港
        List<TCodes> openport = codesMapper.selectList(Wrappers.<TCodes>lambdaQuery()
            .select(TCodes::getCode, TCodes::getNamec).eq(TCodes::getCodeobj, "OpenPort"));
        //出口口岸
        List<TCodes> customs = codesMapper.selectList(Wrappers.<TCodes>lambdaQuery()
            .select(TCodes::getCode, TCodes::getNamec).eq(TCodes::getCodeobj, "Customs"));
        //运抵国
        List<TCodes> country = codesMapper.selectList(Wrappers.<TCodes>lambdaQuery()
            .select(TCodes::getCode, TCodes::getNamec).eq(TCodes::getCodeobj, "Country"));
        //部门
        List<HrDepartmentx> depts = hrDepartmentxMapper.selectList(Wrappers.<HrDepartmentx>lambdaQuery().select(HrDepartmentx::getDeptid, HrDepartmentx::getDeptname));
        //人员
        List<HrEmployeex> emps = hrEmployeexMapper.selectList(Wrappers.<HrEmployeex>lambdaQuery().select(HrEmployeex::getEmployeeid, HrEmployeex::getEmployeename));
        //公司
        List<IeCmpytinfot> cmps = ieCmpytinfotMapper.selectList(Wrappers.<IeCmpytinfot>lambdaQuery().select(IeCmpytinfot::getCocode, IeCmpytinfot::getConamejc).eq(IeCmpytinfot::getContinfotype, 1));
        CommTools.clearStrBlank(cmps);
        list.forEach(item -> {
            //报关单状态
            item.setDocstatusName(docstatus.stream().filter(o -> Objects.equals(o.getCode(), item.getDocstatus())).map(TCodes::getNamec).findFirst().orElse(item.getDocstatus()));
            //监管方式
            item.setTradeModeName(tradeMode.stream().filter(o -> Objects.equals(o.getCode(), item.getTradeMode())).map(TCodes::getNamec).findFirst().orElse(item.getTradeMode()));
            //出口口岸
            item.setIEPortName(customs.stream().filter(o -> Objects.equals(o.getCode(), item.getIEPort())).map(TCodes::getNamec).findFirst().orElse(item.getIEPort()));
            //运抵国
            item.setTradeCountryName(country.stream().filter(o -> Objects.equals(o.getCode(), item.getTradeCountry())).map(TCodes::getNamec).findFirst().orElse(item.getTradeCountry()));
            //指运港
            item.setDistinatePortName(openport.stream().filter(o -> Objects.equals(o.getCode(), item.getDistinatePort())).map(TCodes::getNamec).findFirst().orElse(item.getDistinatePort()));
            //部门
            if (item.getDeptid() != null && item.getDeptid() != 0)
                item.setDeptName(depts.stream().filter(o -> Objects.equals(o.getDeptid(), item.getDeptid().intValue())).map(HrDepartmentx::getDeptname).findFirst().orElse(item.getDeptid().toString()));
            //业务员
            if (item.getEmployeeid() != null && item.getEmployeeid() != 0)
                item.setEmployeeName(emps.stream().filter(o -> Objects.equals(o.getEmployeeid(), item.getEmployeeid().intValue())).map(HrEmployeex::getEmployeename).findFirst().orElse(item.getEmployeeid().toString()));
            //单证员
            if (item.getEmpid() != null && item.getEmpid() != 0)
                item.setEmpName(emps.stream().filter(o -> Objects.equals(o.getEmployeeid(), item.getEmpid().intValue())).map(HrEmployeex::getEmployeename).findFirst().orElse(item.getEmpid().toString()));
            //确认人
            if (item.getConfirmid() != null && item.getConfirmid() != 0)
                item.setConfirmName(emps.stream().filter(o -> Objects.equals(o.getEmployeeid(), item.getConfirmid().intValue())).map(HrEmployeex::getEmployeename).findFirst().orElse(item.getConfirmid().toString()));
            //公司简称
            item.setTradeShortName(cmps.stream().filter(o -> Objects.equals(o.getCocode(), item.getTradeCode())).map(IeCmpytinfot::getConamejc).findFirst().orElse(item.getTradeCode()));
        });

        page.setRecords(list);

        return TableDataInfo.build(page);
    }

    @Override
    public List<DecHeadOutExcelVo> getExportList(DecHeadPageBo bo) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(99999);
        TableDataInfo<DecHeadPageVo> decHeadPageVoTableDataInfo = this.queryPageList(bo, pageQuery);
        List<DecHeadPageVo> rows = decHeadPageVoTableDataInfo.getRows();
        List<DecHeadOutExcelVo> list;
        list = BeanUtil.copyToList(rows, DecHeadOutExcelVo.class);
        return list;
    }

    @Override
    public List<DecHeadInExcelVo> getExportListIn(DecHeadPageBo bo) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(99999);
        TableDataInfo<DecHeadPageVo> decHeadPageVoTableDataInfo = this.queryPageList(bo, pageQuery);
        List<DecHeadPageVo> rows = decHeadPageVoTableDataInfo.getRows();
        List<DecHeadInExcelVo> list;
        list = BeanUtil.copyToList(rows, DecHeadInExcelVo.class);
        return list;
    }

    /**
     * 查询符合条件的报关单列表
     *
     * @param bo 查询条件
     * @return 报关单列表
     */
    @Override
    public List<DecHeadVo> queryList(DecHeadBo bo) {
        LambdaQueryWrapper<DecHead> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecHead> buildQueryWrapper(DecHeadBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecHead> lqw = Wrappers.lambdaQuery();


        lqw.eq(StringUtils.isNotBlank(bo.getEntryId()), DecHead::getEntryId, bo.getEntryId());
        lqw.eq(StringUtils.isNotBlank(bo.getSeqNo()), DecHead::getSeqNo, bo.getSeqNo());
        lqw.eq(StringUtils.isNotBlank(bo.getAgentCode()), DecHead::getAgentCode, bo.getAgentCode());
        lqw.like(StringUtils.isNotBlank(bo.getAgentName()), DecHead::getAgentName, bo.getAgentName());
        lqw.eq(StringUtils.isNotBlank(bo.getApprNo()), DecHead::getApprNo, bo.getApprNo());
        lqw.eq(StringUtils.isNotBlank(bo.getBillNo()), DecHead::getBillNo, bo.getBillNo());
        lqw.eq(StringUtils.isNotBlank(bo.getContrNo()), DecHead::getContrNo, bo.getContrNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCopCode()), DecHead::getCopCode, bo.getCopCode());
        lqw.like(StringUtils.isNotBlank(bo.getCopName()), DecHead::getCopName, bo.getCopName());
        lqw.eq(StringUtils.isNotBlank(bo.getCustomMaster()), DecHead::getCustomMaster, bo.getCustomMaster());
        lqw.eq(StringUtils.isNotBlank(bo.getCutMode()), DecHead::getCutMode, bo.getCutMode());
        lqw.eq(StringUtils.isNotBlank(bo.getDataSource()), DecHead::getDataSource, bo.getDataSource());
        lqw.eq(StringUtils.isNotBlank(bo.getDeclTrnRel()), DecHead::getDeclTrnRel, bo.getDeclTrnRel());
        lqw.eq(StringUtils.isNotBlank(bo.getDeclCiqCode()), DecHead::getDeclCiqCode, bo.getDeclCiqCode());
        lqw.eq(StringUtils.isNotBlank(bo.getDistinatePort()), DecHead::getDistinatePort, bo.getDistinatePort());
        lqw.eq(StringUtils.isNotBlank(bo.getEdiId()), DecHead::getEdiId, bo.getEdiId());
        lqw.eq(StringUtils.isNotBlank(bo.getEntryType()), DecHead::getEntryType, bo.getEntryType());
        lqw.eq(StringUtils.isNotBlank(bo.getEntyPortCode()), DecHead::getEntyPortCode, bo.getEntyPortCode());
        lqw.eq(StringUtils.isNotBlank(bo.getFeeCurr()), DecHead::getFeeCurr, bo.getFeeCurr());
        lqw.eq(StringUtils.isNotBlank(bo.getFeeMark()), DecHead::getFeeMark, bo.getFeeMark());
        lqw.eq(bo.getFeeRate() != null, DecHead::getFeeRate, bo.getFeeRate());
        lqw.eq(bo.getGrossWet() != null, DecHead::getGrossWet, bo.getGrossWet());
        lqw.eq(bo.getIEDate() != null, DecHead::getIEDate, bo.getIEDate());
        lqw.eq(StringUtils.isNotBlank(bo.getIEFlag()), DecHead::getIEFlag, bo.getIEFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getIEPort()), DecHead::getIEPort, bo.getIEPort());
        lqw.like(StringUtils.isNotBlank(bo.getInputerName()), DecHead::getInputerName, bo.getInputerName());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurCurr()), DecHead::getInsurCurr, bo.getInsurCurr());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurMark()), DecHead::getInsurMark, bo.getInsurMark());
        lqw.eq(bo.getInsurRate() != null, DecHead::getInsurRate, bo.getInsurRate());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenseNo()), DecHead::getLicenseNo, bo.getLicenseNo());
        lqw.eq(StringUtils.isNotBlank(bo.getManualNo()), DecHead::getManualNo, bo.getManualNo());
        lqw.eq(bo.getNetWt() != null, DecHead::getNetWt, bo.getNetWt());
        lqw.eq(StringUtils.isNotBlank(bo.getNoteS()), DecHead::getNoteS, bo.getNoteS());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherCurr()), DecHead::getOtherCurr, bo.getOtherCurr());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherMark()), DecHead::getOtherMark, bo.getOtherMark());
        lqw.eq(bo.getOtherRate() != null, DecHead::getOtherRate, bo.getOtherRate());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnerCode()), DecHead::getOwnerCode, bo.getOwnerCode());
        lqw.like(StringUtils.isNotBlank(bo.getOwnerName()), DecHead::getOwnerName, bo.getOwnerName());
        lqw.eq(bo.getPackNo() != null, DecHead::getPackNo, bo.getPackNo());
        lqw.eq(StringUtils.isNotBlank(bo.getPartenerID()), DecHead::getPartenerID, bo.getPartenerID());
        lqw.eq(bo.getPDate() != null, DecHead::getPDate, bo.getPDate());
        lqw.eq(StringUtils.isNotBlank(bo.getPreEntryId()), DecHead::getPreEntryId, bo.getPreEntryId());
        lqw.eq(StringUtils.isNotBlank(bo.getRisk()), DecHead::getRisk, bo.getRisk());
        lqw.eq(StringUtils.isNotBlank(bo.getTgdNo()), DecHead::getTgdNo, bo.getTgdNo());
        lqw.eq(StringUtils.isNotBlank(bo.getTradeCountry()), DecHead::getTradeCountry, bo.getTradeCountry());
        lqw.eq(StringUtils.isNotBlank(bo.getTradeMode()), DecHead::getTradeMode, bo.getTradeMode());
        lqw.eq(StringUtils.isNotBlank(bo.getTradeCode()), DecHead::getTradeCode, bo.getTradeCode());
        lqw.like(StringUtils.isNotBlank(bo.getTradeName()), DecHead::getTradeName, bo.getTradeName());
        lqw.eq(StringUtils.isNotBlank(bo.getTrafMode()), DecHead::getTrafMode, bo.getTrafMode());
        lqw.like(StringUtils.isNotBlank(bo.getTrafName()), DecHead::getTrafName, bo.getTrafName());
        lqw.eq(StringUtils.isNotBlank(bo.getTransMode()), DecHead::getTransMode, bo.getTransMode());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), DecHead::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getTypistNo()), DecHead::getTypistNo, bo.getTypistNo());
        lqw.eq(StringUtils.isNotBlank(bo.getWrapType()), DecHead::getWrapType, bo.getWrapType());
        lqw.eq(StringUtils.isNotBlank(bo.getChkSurety()), DecHead::getChkSurety, bo.getChkSurety());
        lqw.eq(StringUtils.isNotBlank(bo.getBillType()), DecHead::getBillType, bo.getBillType());
        lqw.eq(StringUtils.isNotBlank(bo.getCopCodeScc()), DecHead::getCopCodeScc, bo.getCopCodeScc());
        lqw.eq(StringUtils.isNotBlank(bo.getTradeCoScc()), DecHead::getTradeCoScc, bo.getTradeCoScc());
        lqw.eq(StringUtils.isNotBlank(bo.getAgentCodeScc()), DecHead::getAgentCodeScc, bo.getAgentCodeScc());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnerCodeScc()), DecHead::getOwnerCodeScc, bo.getOwnerCodeScc());
        lqw.eq(StringUtils.isNotBlank(bo.getPromisItems()), DecHead::getPromisItems, bo.getPromisItems());
        lqw.eq(StringUtils.isNotBlank(bo.getTradeAreaCode()), DecHead::getTradeAreaCode, bo.getTradeAreaCode());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckFlow()), DecHead::getCheckFlow, bo.getCheckFlow());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxAaminMark()), DecHead::getTaxAaminMark, bo.getTaxAaminMark());
        lqw.eq(StringUtils.isNotBlank(bo.getMarkNo()), DecHead::getMarkNo, bo.getMarkNo());
        lqw.eq(StringUtils.isNotBlank(bo.getDespPortCode()), DecHead::getDespPortCode, bo.getDespPortCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGoodsPlace()), DecHead::getGoodsPlace, bo.getGoodsPlace());
        lqw.eq(StringUtils.isNotBlank(bo.getBLNo()), DecHead::getBLNo, bo.getBLNo());
        lqw.eq(StringUtils.isNotBlank(bo.getInspOrgCode()), DecHead::getInspOrgCode, bo.getInspOrgCode());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecDeclFlag()), DecHead::getSpecDeclFlag, bo.getSpecDeclFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getPurpOrgCode()), DecHead::getPurpOrgCode, bo.getPurpOrgCode());
        lqw.eq(bo.getDespDate() != null, DecHead::getDespDate, bo.getDespDate());
        lqw.eq(bo.getCmplDschrgDt() != null, DecHead::getCmplDschrgDt, bo.getCmplDschrgDt());
        lqw.eq(StringUtils.isNotBlank(bo.getCorrelationReasonFlag()), DecHead::getCorrelationReasonFlag, bo.getCorrelationReasonFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getVsaOrgCode()), DecHead::getVsaOrgCode, bo.getVsaOrgCode());
        lqw.eq(StringUtils.isNotBlank(bo.getOrigBoxFlag()), DecHead::getOrigBoxFlag, bo.getOrigBoxFlag());
        lqw.like(StringUtils.isNotBlank(bo.getDeclareName()), DecHead::getDeclareName, bo.getDeclareName());
        lqw.eq(StringUtils.isNotBlank(bo.getNoOtherPack()), DecHead::getNoOtherPack, bo.getNoOtherPack());
        lqw.eq(StringUtils.isNotBlank(bo.getOrgCode()), DecHead::getOrgCode, bo.getOrgCode());
        lqw.eq(StringUtils.isNotBlank(bo.getOverseasConsignorCode()), DecHead::getOverseasConsignorCode, bo.getOverseasConsignorCode());
        lqw.like(StringUtils.isNotBlank(bo.getOverseasConsignorCname()), DecHead::getOverseasConsignorCname, bo.getOverseasConsignorCname());
        lqw.like(StringUtils.isNotBlank(bo.getOverseasConsignorEname()), DecHead::getOverseasConsignorEname, bo.getOverseasConsignorEname());
        lqw.eq(StringUtils.isNotBlank(bo.getOverseasConsignorAddr()), DecHead::getOverseasConsignorAddr, bo.getOverseasConsignorAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getOverseasConsigneeCode()), DecHead::getOverseasConsigneeCode, bo.getOverseasConsigneeCode());
        lqw.like(StringUtils.isNotBlank(bo.getOverseasConsigneeEname()), DecHead::getOverseasConsigneeEname, bo.getOverseasConsigneeEname());
        lqw.like(StringUtils.isNotBlank(bo.getDomesticConsigneeEname()), DecHead::getDomesticConsigneeEname, bo.getDomesticConsigneeEname());
        lqw.eq(StringUtils.isNotBlank(bo.getCorrelationNo()), DecHead::getCorrelationNo, bo.getCorrelationNo());
        lqw.eq(StringUtils.isNotBlank(bo.getEdiRemark()), DecHead::getEdiRemark, bo.getEdiRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getEdiRemark2()), DecHead::getEdiRemark2, bo.getEdiRemark2());
        lqw.eq(StringUtils.isNotBlank(bo.getTradeCiqCode()), DecHead::getTradeCiqCode, bo.getTradeCiqCode());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnerCiqCode()), DecHead::getOwnerCiqCode, bo.getOwnerCiqCode());
        lqw.eq(bo.getExpdate() != null, DecHead::getExpdate, bo.getExpdate());
        lqw.eq(StringUtils.isNotBlank(bo.getContainers()), DecHead::getContainers, bo.getContainers());
        lqw.like(StringUtils.isNotBlank(bo.getSpname()), DecHead::getSpname, bo.getSpname());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrency()), DecHead::getCurrency, bo.getCurrency());
        lqw.eq(bo.getAmount() != null, DecHead::getAmount, bo.getAmount());
        lqw.eq(bo.getDdate() != null, DecHead::getDdate, bo.getDdate());
        lqw.eq(StringUtils.isNotBlank(bo.getVoyageNo()), DecHead::getVoyageNo, bo.getVoyageNo());
        lqw.eq(bo.getContaCount() != null, DecHead::getContaCount, bo.getContaCount());
        lqw.eq(bo.getModifyDate() != null, DecHead::getModifyDate, bo.getModifyDate());
        return lqw;
    }

    /**
     * 新增报关单
     *
     * @param bo 报关单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(DecHeadBo bo) {
        DecHead add = MapstructUtils.convert(bo, DecHead.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEntryId(add.getEntryId());
        }
        return flag;
    }

    /**
     * 修改报关单
     *
     * @param bo 报关单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(DecHeadBo bo) {
        DecHead update = MapstructUtils.convert(bo, DecHead.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecHead entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除报关单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param DecHeadBos
     * @return
     */
    @Override
    public boolean insertBatch(List<DecHeadBo> DecHeadBos) {
        List<DecHead> DecHeads = BeanUtil.copyToList(DecHeadBos, DecHead.class);
        return baseMapper.saveBatchCom(DecHeads);
    }

    @Override
    public void cancel(String entryId, String invNo) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (loginUser == null)
            throw new ServiceException("用户信息获取失败");
        String param = StringUtils.format("id={};invno={};empid={}", entryId, invNo, loginUser.getEmployeeid());
        baseMapper.cancel(param);
    }

    @Override
    public R<?> match(String entryId, String invNo) {
        String param = StringUtils.format("id={};mode=1;invno={};confirm=2", entryId == null ? "" : entryId, invNo == null ? "" : invNo);
        List<HashMap<String,Object>> match = baseMapper.match(param);
        HashMap<String, Object> res = match.get(0);

        if (ObjectUtil.equals(res.get("flag"), 2)) {
            return R.ok();
        } else {
            return R.fail(res.get("msg"));
        }
    }

    /**
     * 查询人员列表字典
     *
     * @param keyword
     * @return
     */
    @Override
    public TableDataInfo<SysDictData> employeexPageList(String keyword) {
        IPage<HrEmployeex> page = new Page<>(1, 50);
        hrEmployeexMapper.selectPage(page, Wrappers.<HrEmployeex>lambdaQuery().select(HrEmployeex::getEmployeeid, HrEmployeex::getEmployeename)
            .like(StringUtils.isNotBlank(keyword), HrEmployeex::getEmployeename, keyword)
            .orderByAsc(HrEmployeex::getEmployeename)
        );
        List<SysDictData> list = new ArrayList<>();
        page.getRecords().forEach(item -> {
            SysDictData sysDictData = new SysDictData();
            sysDictData.setDictValue(item.getEmployeeid().toString());
            sysDictData.setDictLabel(item.getEmployeename());
            list.add(sysDictData);
        });
        return TableDataInfo.build(list);
    }


}
