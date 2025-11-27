package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.bo.IeSettlementdBo;
import org.dromara.system.domain.vo.IeSettlementdVo;
import org.dromara.system.domain.vo.IeSettlementsVo;
import org.dromara.system.mapper.IeSettlementdMapper;
import org.dromara.system.mapper.IeSettlementsMapper;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-23
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeSettlementdServiceImpl extends ServiceImpl<IeSettlementdMapper, IeSettlementd> implements IIeSettlementdService {

    private final IeSettlementdMapper baseMapper;
    private final IeSettlementsMapper ieSettlementsMapper;
    private final HrEmployeexService hrEmployeexService;
    private final HrDepartmentxService hrDepartmentxService;
    private final IIeSettlementsService ieSettlementsService;
    private final IIeSettlementmService ieSettlementmService;
//    private final IIeFilesuploadService ieFilesuploadService;
    private final IeFilesuploadServiceImpl ieFilesuploadService;
    private final IIeProtocollocService ieProtocollocService;
    private final IIeJiesuanSService ieJiesuanSService;
    private final VEmpService vEmpService;

    /**
     * 查询【请填写功能名称】
     *
     * @param Pkdid 主键
     * @return 【请填写功能名称】
     */
    @Override
    public IeSettlementdVo queryById(Long Pkdid){
        return baseMapper.selectVoById(Pkdid);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<IeSettlementdVo> queryPageList(IeSettlementdBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeSettlementd> lqw = buildQueryWrapper(bo);
        Page<IeSettlementdVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeSettlementdVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<IeSettlementdVo> queryList(IeSettlementdBo bo) {
        LambdaQueryWrapper<IeSettlementd> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeSettlementd> buildQueryWrapper(IeSettlementdBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeSettlementd> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeSettlementdBo bo) {
        IeSettlementd add = MapstructUtils.convert(bo, IeSettlementd.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkdid(add.getPkdid());
        }
        return flag;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeSettlementdBo bo) {
        IeSettlementd update = MapstructUtils.convert(bo, IeSettlementd.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeSettlementd entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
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
     * @param IeSettlementdBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeSettlementdBo> IeSettlementdBos) {
        List<IeSettlementd> IeSettlementds = BeanUtil.copyToList(IeSettlementdBos, IeSettlementd.class);
        return false;
    }

    @Override
    public List<IeSettlementdVo> getByFpkid(Long fpkid) {
        List<IeSettlementdVo> voList = baseMapper.selectVoList(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .eq(IeSettlementd::getFpkid, fpkid)
                .orderByAsc(IeSettlementd::getPkdid)
        );
        for (IeSettlementdVo vo : voList) {
            // 客户
            HrEmployeex employeex = hrEmployeexService.getOne(
                Wrappers.lambdaQuery(HrEmployeex.class)
                    .eq(HrEmployeex::getEmployeeid, vo.getEmployeeid())
            );
            if (Objects.nonNull(employeex)) {
                vo.setEmployeeno(employeex.getEmployeeno());
                vo.setEmployeename(employeex.getEmployeename());
            }
            // 客户部门
            HrDepartmentx hrDepartmentx = hrDepartmentxService.getOne(
                Wrappers.lambdaQuery(HrDepartmentx.class)
                    .eq(HrDepartmentx::getDeptid, vo.getDeptid())
            );
            if (Objects.nonNull(hrDepartmentx)) {
                vo.setDeptname(hrDepartmentx.getDeptname());
            }
            // 录入人
            HrEmployeex inputer = hrEmployeexService.getOne(
                Wrappers.lambdaQuery(HrEmployeex.class)
                    .eq(HrEmployeex::getEmployeeid, vo.getEmpid())
            );
            if (Objects.nonNull(inputer)) {
                vo.setEmpname(inputer.getEmployeename());
            }
            // 确认人
            if (Objects.nonNull(vo.getEmpid1())) {
                HrEmployeex confirmedBy = hrEmployeexService.getOne(
                    Wrappers.lambdaQuery(HrEmployeex.class)
                        .eq(HrEmployeex::getEmployeeid, vo.getEmpid1())
                );
                if (Objects.nonNull(confirmedBy)) {
                    vo.setEmpid1name(confirmedBy.getEmployeename());
                }
            }
        }
        return voList;
    }

    @Transactional
    @Override
    public IeSettlementsVo manage(JSONObject param) {
        Long pkid = param.getJSONObject("settlements").getLong("pkid");
        IeSettlementsVo ieSettlements = ieSettlementsService.queryById(pkid);



        if (Objects.isNull(ieSettlements)) {
            throw new ServiceException("收汇水单不存在");
        }
        if (ieSettlements.getIsAudit() == 1L) {
            throw new ServiceException("收汇水单已审核，不允许修改");
        }
        String settlementno = ieSettlements.getSettlementno();
        // 新增
        List<IeSettlementd> addList = param.getJSONObject("settlementd").getJSONArray("insertRecords").toList(IeSettlementd.class);
        if (CollectionUtils.isNotEmpty(addList)) {
            for (IeSettlementd ieSettlementd : addList) {
                ieSettlementd.setFpkid(pkid);
                ieSettlementd.setFlagchar("N");
                ieSettlementd.setObjectno("SD01");
                if (LoginHelper.isSuperAdmin()) {
                    ieSettlementd.setEmpid(1988L);
                } else {
                    ieSettlementd.setEmpid(LoginHelper.getUserId());
                }
            }
            baseMapper.saveBatch(addList);
        }
        // 更新
        List<IeSettlementd> updateList = param.getJSONObject("settlementd").getJSONArray("updateRecords").toList(IeSettlementd.class);
        if (CollectionUtils.isNotEmpty(updateList)) {
            baseMapper.updateBatchById(updateList);
        }
        // 删除
        List<IeSettlementd> removeList = param.getJSONObject("settlementd").getJSONArray("removeRecords").toList(IeSettlementd.class);
        if (CollectionUtils.isNotEmpty(removeList)) {
            List<Long> ids = removeList.stream().map(IeSettlementd::getPkdid).collect(Collectors.toList());
            baseMapper.deleteByIds(ids);
        }

        List<IeSettlementd> allList = list(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .eq(IeSettlementd::getFpkid, ieSettlements.getPkid())
        );
        if (CollectionUtils.isNotEmpty(allList)) {
            // 领用保存的时候需要增加控制，领用记录的应收汇金额（原币）合计>水单的应收汇金额时，要给出提示“领用合计金额>水单金额，请核查！”不给保存
            BigDecimal total = allList.stream().map(IeSettlementd::getTotalmoney).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
            if (NumberUtil.isGreater(total, ieSettlements.getSettlementmoney())) {
                throw new ServiceException("领用合计金额>水单金额，请核查！");
            }
            // 合作方对应的公司简称与水单的公司简称不一致，不允许保存
            for (IeSettlementd ieSettlementd : allList) {
                long count = ieProtocollocService.count(
                    Wrappers.lambdaQuery(IeProtocolloc.class)
                        .in(IeProtocolloc::getEmployeeID, ieSettlementd.getEmployeeid())
                        .eq(IeProtocolloc::getConamejc, ieSettlements.getConamejc())
                );
                if (count == 0) {
                    throw new ServiceException("合作方所属公司与水单公司简称不一致，暂不能保存，请修改！");
                }
            }
        }

        //  处理附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(pkid);
                obj.setObjno(settlementno);
                return obj;
            }, false);
            ieFilesuploadService.addall(ieFilesuploads);
        }
        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }
        ieSettlementsService.updateControl3(ieSettlements.getPkid());


        //修改flag4数据
        ieSettlementsService.updateFlag4(ieSettlements.getPkid());

        return ieSettlementsService.queryById(ieSettlements.getPkid());
    }

    @Transactional
    @Override
    public List<String> confirm(Long pkdid) {
        IeSettlementdVo dbOne = baseMapper.selectVoById(pkdid);
        if (Objects.isNull(dbOne)) {
            throw new ServiceException("收汇单领用表数据不存在");
        }
        IeSettlementsVo ieSettlementsVo = ieSettlementsService.queryById(dbOne.getFpkid());
        if (Objects.isNull(ieSettlementsVo)) {
            throw new ServiceException("收汇水单数据不存在");
        }
        IeSettlementd firstOne = getOne(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .eq(IeSettlementd::getFpkid, ieSettlementsVo.getPkid())
                .orderByAsc(IeSettlementd::getPkdid),
            false
        );
        VEmp employeex = ieSettlementsService.getEmployeeInfo(firstOne.getEmployeeid());
        if (Objects.isNull(employeex)) {
            throw new ServiceException("客户数据不存在");
        }
        List<String> checkList = checkBeforeConfirm(dbOne, ieSettlementsVo);
        Long empId = LoginHelper.isSuperAdmin() ? 1988L : LoginHelper.getUserId();
        dbOne.setEmpid1(empId);
        long count = count(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .ne(IeSettlementd::getFpkid, dbOne.getFpkid())
                .eq(IeSettlementd::getEmployeeid, dbOne.getEmployeeid())
        );
        update(
            Wrappers.lambdaUpdate(IeSettlementd.class)
                .eq(IeSettlementd::getPkdid, pkdid)
                .set(IeSettlementd::getFlagchar, "Y")
                .set(IeSettlementd::getConfDate, new Date())
                .set(IeSettlementd::getEmpid1, empId)
                .set(IeSettlementd::getControl1, count > 0 ? 1L : 0L)
        );
        ieSettlementsService.update(
            Wrappers.lambdaUpdate(IeSettlements.class)
                .set(IeSettlements::getEmployeeid, employeex.getEmployeeid())
                .set(IeSettlements::getEmployeeno, employeex.getEmployeeno())
                .set(IeSettlements::getFlag3, 1L)
                .eq(IeSettlements::getPkid, ieSettlementsVo.getPkid())
        );
        ieSettlementmService.confirm(ieSettlementsVo, dbOne);
        return checkList;
    }

    @Transactional
    @Override
    public List<String> cancelConfirm(Long pkdid) {
        IeSettlementdVo dbOne = baseMapper.selectVoById(pkdid);
        if (Objects.isNull(dbOne)) {
            throw new ServiceException("收汇单领用表数据不存在");
        }
        IeSettlementsVo ieSettlementsVo = ieSettlementsService.queryById(dbOne.getFpkid());
        if (Objects.isNull(ieSettlementsVo)) {
            throw new ServiceException("收汇水单数据不存在");
        }
        long count = count(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .ne(IeSettlementd::getFpkid, dbOne.getFpkid())
                .eq(IeSettlementd::getEmployeeid, dbOne.getEmployeeid())
        );
        update(
            Wrappers.lambdaUpdate(IeSettlementd.class)
                .eq(IeSettlementd::getPkdid, pkdid)
                .set(IeSettlementd::getFlagchar, "N")
                .set(IeSettlementd::getConfDate, null)
                .set(IeSettlementd::getEmpid1, null)
                .set(IeSettlementd::getControl1, count > 0 ? 1L : 0L)
        );
        List<String> checkList = checkBeforeConfirm(dbOne, ieSettlementsVo);
        long count2 = count(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .eq(IeSettlementd::getFpkid, dbOne.getFpkid())
                .eq(IeSettlementd::getFlagchar, "Y")
        );
        IeSettlementd firstOne = getOne(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .eq(IeSettlementd::getFpkid, ieSettlementsVo.getPkid())
                .orderByAsc(IeSettlementd::getPkdid),
            false
        );
        VEmp employeex = ieSettlementsService.getEmployeeInfo(firstOne.getEmployeeid());
        if (Objects.isNull(employeex)) {
            throw new ServiceException("客户数据不存在");
        }

//        long count3 = count(
//            Wrappers.lambdaQuery(IeSettlementd.class)
//                .eq(IeSettlementd::getFpkid, dbOne.getFpkid())
//        );
        // D表没有数据，则设置flag4 = 0
        LambdaUpdateWrapper<IeSettlements> luw = Wrappers.lambdaUpdate(IeSettlements.class);
        luw.set(IeSettlements::getFlag3, count2 > 0 ? 1L : 0L)
            .set(IeSettlements::getEmployeeid, employeex.getEmployeeid())
            .set(IeSettlements::getEmployeeno, employeex.getEmployeeno())
            .eq(IeSettlements::getPkid, dbOne.getFpkid());


        ieSettlementsService.update(luw);
        ieSettlementmService.cancel(dbOne);
        return checkList;
    }

    @Override
    public VEmp getEmployee(String employeeno) {
        return vEmpService.getOne(
            Wrappers.lambdaQuery(VEmp.class)
                .eq(VEmp::getEmployeeno, employeeno)
        );
    }

    private List<String> checkBeforeConfirm(IeSettlementdVo ieSettlementdVo, IeSettlementsVo ieSettlementsVo) {
        List<IeSettlementm> settlementmList = ieSettlementmService.list(
            Wrappers.lambdaQuery(IeSettlementm.class)
                .eq(IeSettlementm::getFpkid, ieSettlementdVo.getFpkid())
        );
        if (CollectionUtils.isNotEmpty(settlementmList)) {
            List<String> invoiceNoList = settlementmList.stream()
                .map(o -> StrUtil.trim(o.getInvoiceno()))
                .filter(StrUtil::isNotEmpty)
                .collect(Collectors.toList());
            if (CollectionUtils.isNotEmpty(invoiceNoList)) {
                long count = ieJiesuanSService.count(
                    Wrappers.lambdaQuery(IeJiesuanS.class)
                        .in(IeJiesuanS::getInvoiceno, invoiceNoList)
                        .likeRight(IeJiesuanS::getAuditstatus, "Y")
                );
                if (count > 0) {
                    throw new ServiceException("所选收汇水单中的出口发票已结算，不能修改!");
                }
            }
        }

        return this.checkBeforeClaim(ieSettlementsVo);

    }


    /**
     * 判断付款公司是否已被认领
     */
    @Override
    public List<String> checkBeforeClaim(IeSettlementsVo ieSettlementsVo) {
        List<String> checkList = new ArrayList<>();
        List<String> tmpList = ieSettlementsMapper.queryREmployeeNos(ieSettlementsVo.getCmpid(), ieSettlementsVo.getPkid());
        if (CollectionUtils.isNotEmpty(tmpList)) {
            String str = StrUtil.join(",", tmpList);
            checkList.add(StrUtil.format("付款公司({})已被{}认领过，请注意!", ieSettlementsVo.getCmpid(), str));
        }
        return checkList;
    }

}
