package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.nacos.shaded.com.google.common.base.Preconditions;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.IeTransportcotItemEnum;
import org.dromara.system.mapper.*;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 国内公司Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-26
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsServiceImpl extends ServiceImpl<IeVendorsMapper, IeVendors> implements IIeVendorsService {

    private final IeVendorsMapper baseMapper;


    private final IeContactBlacklistMapper ieContactBlacklistMapper;


    @Autowired
    private IIePaymentsService iePaymentsService;


    @Autowired
    private IIeVendcontpersonService iIeVendcontpersonService;


    @Autowired
    private final CommFuncServiceImpl commFuncService;


    @Autowired
    IIeVendemployeeService iIeVendemployeeService;

    private final IeBanksMapper ieBanksMapper;


    private final HrEmployeexMapper hrEmployeexMapper;


    private final IeTable3xMapper ieTable3xMapper;



    /**
     * 查询国内公司
     *
     * @param vendorno 主键
     * @return 国内公司
     */
    @Override
    public IeVendorsVo queryById(String vendorno) {
        IeVendorsVo ieVendorsVo = baseMapper.queryVoOne(vendorno);
        CommTools.clearStrBlankone(ieVendorsVo);
        IeVendcontpersonBo ieVendcontpersonBo = new IeVendcontpersonBo();
        ieVendcontpersonBo.setVendorNo(vendorno);
        List<IeVendcontpersonVo> ieVendcontpersonVos = iIeVendcontpersonService.queryList(ieVendcontpersonBo);
        IeVendemployeeBo ieVendemployeeBo = new IeVendemployeeBo();
        ieVendemployeeBo.setVendorno(vendorno);
        List<IeVendemployeeVo> ieVendemployeeVos = iIeVendemployeeService.queryList(ieVendemployeeBo);
        LambdaQueryWrapper<IeBanks> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeBanks::getCustNo, ieVendorsVo.getVendorno());
        List<IeBanksVo> ieBanksVos = ieBanksMapper.selectVoList(lqw);
        ieVendorsVo.setAccountNoList(ieBanksVos);
        ieVendorsVo.setIeVendemployeeVos(ieVendemployeeVos);
        if (CollectionUtils.isNotEmpty(ieVendcontpersonVos)) {
            ieVendorsVo.setIeVendcontpersonVos(ieVendcontpersonVos);
        }
        LambdaQueryWrapper<IeTable3x> table3xLqw = Wrappers.lambdaQuery();
        table3xLqw.in(IeTable3x::getRefObj, "VendorGrade", "VendorStatus", "CmpSt", "CoType");
        List<IeTable3x> table3xList = ieTable3xMapper.selectList(table3xLqw);
        CommTools.clearStrBlank(table3xList);
        Map<String, List<IeTable3x>> tableMap = table3xList.stream().collect(Collectors.groupingBy(IeTable3x::getRefObj, Collectors.toList()));
        ieVendorsVo.setGradeName(getRefValue(tableMap, "VendorGrade", ieVendorsVo.getGrade()));
        ieVendorsVo.setStatusName(getRefValue(tableMap, "VendorStatus", ieVendorsVo.getStatus()));
        ieVendorsVo.setCompetionsituationName(getRefValue(tableMap, "CmpSt", ieVendorsVo.getCompetionsituation()));
        ieVendorsVo.setCotypeName(getRefValue(tableMap, "CoType", ieVendorsVo.getCotype()));
        return ieVendorsVo;
    }



    public String getRefValue(Map<String, List<IeTable3x>> tableMap,String refObj,String refvalueE){
        List<IeTable3x> ieTable3xes = tableMap.get(refObj);
        if(CollectionUtils.isNotEmpty(ieTable3xes)){
            Map<String, String> collect = ieTable3xes.stream().collect(Collectors.toMap(IeTable3x::getRefvalueE, IeTable3x::getRefValue));
            return collect.get(refvalueE);
        }
        return "";
    }

    /**
     * 分页查询国内公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内公司分页列表
     */
    @Override
    public TableDataInfo<IeVendorsVo> queryPageListV(IeVendorsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendors> lqw = buildQueryWrapper(bo);
        Page<IeVendorsVo> result = baseMapper.queryPageListV(pageQuery.build(), lqw);
        List<IeVendorsVo> listre = result.getRecords();
        LambdaQueryWrapper<IeTable3x> table3xLqw = Wrappers.lambdaQuery();
        table3xLqw.in(IeTable3x::getRefObj, "VendorGrade", "VendorStatus", "CmpSt", "CoType");
        List<IeTable3x> table3xList = ieTable3xMapper.selectList(table3xLqw);
        CommTools.clearStrBlank(table3xList);
        Map<String, List<IeTable3x>> tableMap = table3xList.stream().collect(Collectors.groupingBy(IeTable3x::getRefObj, Collectors.toList()));
        CommTools.clearStrBlank(listre);
        listre.forEach(ieVendorsVo -> {
            ieVendorsVo.setGradeName(getRefValue(tableMap, "VendorGrade", ieVendorsVo.getGrade()));
            ieVendorsVo.setStatusName(getRefValue(tableMap, "VendorStatus", ieVendorsVo.getStatus()));
            ieVendorsVo.setCompetionsituationName(getRefValue(tableMap, "CmpSt", ieVendorsVo.getCompetionsituation()));
            ieVendorsVo.setCotypeName(getRefValue(tableMap, "CoType", ieVendorsVo.getCotype()));
        });
        //去除字符串属性的前后空格
        return TableDataInfo.build(result);
    }

    /**
     * 判断供应商是否唯一
     * @param bo
     * @return  true 唯一  false 不唯一
     */
    @Override
    public boolean checkvendors(IeVendorsBo bo) {

        LambdaQueryWrapper<IeVendors> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getConamec()!=null,IeVendors::getConamec, bo.getConamec());
        lqw.or();
        lqw.eq(bo.getTaxno()!=null,IeVendors::getTaxno, bo.getTaxno());

        return count(lqw) > 0 ? false : true;
    }


    /**
     * 查询符合条件的国内公司列表
     *
     * @param bo 查询条件
     * @return 国内公司列表
     */
    @Override
    public List<IeVendorsVo> queryList(IeVendorsBo bo) {
        LambdaQueryWrapper<IeVendors> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }



    private LambdaQueryWrapper<IeVendors> buildQueryWrapper(IeVendorsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendors> lqw = Wrappers.lambdaQuery();
        lqw.apply(StringUtils.isNotBlank(bo.getVendorno()), "v.vendorno = '" + bo.getVendorno() + "'");
        lqw.eq(StringUtils.isNotBlank(bo.getConamee()), IeVendors::getConamee, bo.getConamee());
        lqw.apply(StringUtils.isNotBlank(bo.getConamec()), "v.conamec like {0}", "%" + bo.getConamec() + "%");
        lqw.eq(StringUtils.isNotBlank(bo.getAbbreviation()), IeVendors::getAbbreviation, bo.getAbbreviation());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrye()), IeVendors::getCountrye, bo.getCountrye());
        lqw.eq(StringUtils.isNotBlank(bo.getStatee()), IeVendors::getStatee, bo.getStatee());
        lqw.eq(StringUtils.isNotBlank(bo.getCitye()), IeVendors::getCitye, bo.getCitye());
        lqw.eq(StringUtils.isNotBlank(bo.getCoaddre()), IeVendors::getCoaddre, bo.getCoaddre());
        lqw.eq(StringUtils.isNotBlank(bo.getZipcode()), IeVendors::getZipcode, bo.getZipcode());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IeVendors::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), IeVendors::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), IeVendors::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getGrade()), IeVendors::getGrade, bo.getGrade());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), IeVendors::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getCotype()), IeVendors::getCotype, bo.getCotype());
        lqw.eq(bo.getSalevolume() != null, IeVendors::getSalevolume, bo.getSalevolume());
        lqw.eq(StringUtils.isNotBlank(bo.getFacility()), IeVendors::getFacility, bo.getFacility());
        lqw.eq(StringUtils.isNotBlank(bo.getCompetionsituation()), IeVendors::getCompetionsituation, bo.getCompetionsituation());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecialremarks()), IeVendors::getSpecialremarks, bo.getSpecialremarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), IeVendors::getTaxno, bo.getTaxno());
        lqw.eq(StringUtils.isNotBlank(bo.getAccountno()), IeVendors::getAccountno, bo.getAccountno());
        lqw.like(StringUtils.isNotBlank(bo.getBankname()), IeVendors::getBankname, bo.getBankname());
        lqw.eq(StringUtils.isNotBlank(bo.getLegalman()), IeVendors::getLegalman, bo.getLegalman());
        lqw.eq(StringUtils.isNotBlank(bo.getSpplyno()), IeVendors::getSpplyno, bo.getSpplyno());
        lqw.eq(StringUtils.isNotBlank(bo.getVndcst()), IeVendors::getVndcst, bo.getVndcst());
        lqw.eq(StringUtils.isNotBlank(bo.getSharesign()), IeVendors::getSharesign, bo.getSharesign());
        lqw.like(StringUtils.isNotBlank(bo.getIpName()), IeVendors::getIpName, bo.getIpName());
        lqw.eq(StringUtils.isNotBlank(bo.getContact()), IeVendors::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), IeVendors::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getShipdesc()), IeVendors::getShipdesc, bo.getShipdesc());
        lqw.eq(bo.getEmployeeId() != null, IeVendors::getEmployeeId, bo.getEmployeeId());
        lqw.eq(StringUtils.isNotBlank(bo.getQastatus()), IeVendors::getQastatus, bo.getQastatus());
        lqw.eq(bo.getDeptId() != null, IeVendors::getDeptId, bo.getDeptId());
        lqw.eq(bo.getContactDate() != null, IeVendors::getContactDate, bo.getContactDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAppraisement()), IeVendors::getAppraisement, bo.getAppraisement());
        lqw.apply(bo.getEmpid() != null, "v.empid = '" + bo.getEmpid() + "'");
        lqw.eq(bo.getMngid() != null, IeVendors::getMngid, bo.getMngid());
        lqw.eq(bo.getMngDate() != null, IeVendors::getMngDate, bo.getMngDate());
        lqw.eq(StringUtils.isNotBlank(bo.getMngFlag()), IeVendors::getMngFlag, bo.getMngFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getSalesLicence()), IeVendors::getSalesLicence, bo.getSalesLicence());
        lqw.eq(bo.getRegisteredCap() != null, IeVendors::getRegisteredCap, bo.getRegisteredCap());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkingArea()), IeVendors::getWorkingArea, bo.getWorkingArea());
        lqw.eq(StringUtils.isNotBlank(bo.getBanknum()), IeVendors::getBanknum, bo.getBanknum());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnbank()), IeVendors::getOwnbank, bo.getOwnbank());
        lqw.eq(bo.getFlag1() != null, IeVendors::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, IeVendors::getFlag2, bo.getFlag2());
        lqw.apply(params.get("beginContactDate") != null && params.get("endContactDate") != null, "v.ContactDate>='" + params.get("beginContactDate") + "' and v.ContactDate < '" +params.get("endContactDate")+"'");
        if(ObjectUtil.isNotEmpty(params.get("beginChangeNameDate")) && ObjectUtil.isNotEmpty(params.get("endChangeNameDate"))){
            lqw.apply("v.vendorno in (select c.vendorno from ie_vendors_change c where c.sysdate >= '"+ params.get("beginChangeNameDate") + "' and c.sysdate <'"+params.get("endChangeNameDate")+"')");
        }
        lqw.apply(params.get("beginSalevolume") != null && params.get("endSalevolume") != null, "v.salevolume >= '" + params.get("beginSalevolume") + "' and v.salevolume < '" +
            params.get("endSalevolume") + "'");
        lqw.apply(ObjectUtil.isNotNull(bo.getReadflag()), "v.eid in (select l.eid from ie_vendors_qxb_log l where l.readflag = '"+bo.getReadflag() +"')" );
        return lqw;
    }

    /**
     * 新增国内公司
     *
     * @param bo 国内公司
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public String  insertByBo(IeVendorsBo bo) {
        IeVendors add = MapstructUtils.convert(bo, IeVendors.class);
        if (add.getVendorno() == null){
            String cst04 = Convert.toStr(commFuncService.getNextObjno("CST04", ""));
            add.setVendorno(cst04);
        }

        LambdaQueryWrapper<IeVendors> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeVendors::getConamec, add.getConamec());
        Long nameCount = baseMapper.selectCount(lqw);
        Preconditions.checkArgument(nameCount == 0, "公司名称已存在，不能添加");
        int i = baseMapper.selectCountByRiskBasedata(add.getConamee());
        Preconditions.checkArgument(i == 0, "该公司已被制裁，不能添加");
        lqw.clear();
        lqw.eq(IeVendors::getTaxno, add.getTaxno());
        Long taxnaoCount = baseMapper.selectCount(lqw);
        Preconditions.checkArgument(taxnaoCount == 0, "该税号已存在，不能添加");
        validEntityBeforeSave(add);
        Object nextObjno = commFuncService.getNextObjno("VD05", "");
        add.setVendorno(nextObjno.toString());
        add.setContactDate(new Date());
        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        Long deptId = LoginHelper.getDeptId();
        add.setEmpid(userId);
        add.setDeptId(deptId);
        if (CollectionUtils.isNotEmpty(bo.getInsertContpersonList())) {
            bo.getInsertContpersonList().forEach(item -> {
                item.setVendorNo(add.getVendorno());
            });
            iIeVendcontpersonService.insertBatch(bo.getInsertContpersonList());
        }
        List<IeBanksBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(accountNoList, IeBanks.class);
            convert.forEach(item -> {
                item.setCustNo(add.getVendorno());
                Long nextObjid = Convert.toLong(commFuncService.getNextObjid("IE_BANKS_ID"));
                item.setBandNo(nextObjid);
                item.setItem1(IeTransportcotItemEnum.TRANSPORTCOT_ITEM.getCode());
            });
            add.setAccountno(convert.get(0).getAccountNo());
            ieBanksMapper.saveBatchCom(convert);
        }
        if(CollectionUtils.isNotEmpty(bo.getInsertEmployeeList())){
            List<IeVendemployeeBo> insertEmployeeList = bo.getInsertEmployeeList();
            insertEmployeeList.forEach(item -> {
                item.setVendorno(add.getVendorno());
            });
            iIeVendemployeeService.insertBatch(insertEmployeeList);
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setVendorno(add.getVendorno());
        }
        return add.getVendorno();
    }

    /**
     * 修改国内公司
     *
     * @param bo 国内公司
     * @return 是否修改成功
     */
    @Override
    public String updateByBo(IeVendorsBo bo) {
        IeVendors update = MapstructUtils.convert(bo, IeVendors.class);
        validEntityBeforeSave(update);
        if (CollectionUtils.isNotEmpty(bo.getInsertContpersonList())) {
            bo.getInsertContpersonList().forEach(item -> {
                item.setVendorNo(update.getVendorno());
            });
            iIeVendcontpersonService.insertBatch(bo.getInsertContpersonList());
        }
        if (CollectionUtils.isNotEmpty(bo.getUpdateContpersonList())) {
            iIeVendcontpersonService.updateBatch(bo.getUpdateContpersonList());
        }
        if (CollectionUtils.isNotEmpty(bo.getDeleteContpersonList())) {
            iIeVendcontpersonService.deleteWithValidByIds(bo.getDeleteContpersonList(), false);
        }

        List<IeBanksBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(accountNoList, IeBanks.class);
            convert.forEach(item -> {
                item.setCustNo(update.getVendorno());
                Long nextObjid = (Long) commFuncService.getNextObjid("IE_BANKS_ID");
                item.setBandNo(nextObjid);
                item.setItem1(IeTransportcotItemEnum.TRANSPORTCOT_ITEM.getCode());
            });
            update.setAccountno(convert.get(0).getAccountNo());
            ieBanksMapper.saveBatchCom(convert);
        }
        List<IeBanksBo> updateAccountNoList = bo.getUpdateAccountNoList();
        if (CollectionUtils.isNotEmpty(updateAccountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(updateAccountNoList, IeBanks.class);
            ieBanksMapper.updateBatchById(convert);
            update.setAccountno(convert.get(0).getAccountNo());
        }
        List<String> deleteAccountNoList = bo.getDeleteAccountNoList();
        if (CollectionUtils.isNotEmpty(deleteAccountNoList)) {
            ieBanksMapper.deleteBatchIds(deleteAccountNoList);
        }
         if(CollectionUtils.isNotEmpty(bo.getInsertEmployeeList())){
            iIeVendemployeeService.deleteByVendorno(update.getVendorno());
            List<IeVendemployeeBo> insertEmployeeList = bo.getInsertEmployeeList();
            insertEmployeeList.forEach(item -> {
                item.setVendorno(update.getVendorno());
            });
            iIeVendemployeeService.insertBatch(insertEmployeeList);
        }


        baseMapper.updateById(update);
        return  update.getVendorno();
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendors entity) {
        //TODO 做一些数据校验,如唯一约束
        LambdaQueryWrapper<IeContactBlacklist> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeContactBlacklist::getDoctype, "GCHMD");
        lqw.eq(IeContactBlacklist::getFlag1, 1);
        lqw.in(IeContactBlacklist::getAuditstatus, "Y1,Y2,Y");
        lqw.eq(IeContactBlacklist::getConame, entity.getConamee());
        Long l = ieContactBlacklistMapper.selectCount(lqw);
        Preconditions.checkArgument(l == 0, "该公司存在黑名单中，不能修改或录入");
    }

    /**
     * 校验并批量删除国内公司信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            for (String id : ids) {
                IeVendorsVo ieVendorsVo = baseMapper.selectVoById(id);
                int i = baseMapper.selectCountByPurchaseOrder(ieVendorsVo.getVendorno());
                Preconditions.checkArgument(i == 0, "该供应商有采购订单，不能删除");
                IePaymentsBo iePaymentsBo = new IePaymentsBo();
                iePaymentsBo.setCompanyNo(id);
                iePaymentsBo.setCotype("T");
                List<IePaymentsVo> iePaymentsVos = iePaymentsService.queryList(iePaymentsBo);
                if(CollectionUtils.isNotEmpty(iePaymentsVos)){
                    Preconditions.checkArgument(true, "该国内公司号：" + id + "已被付款单:" + iePaymentsVos.get(0).getPayNo() + "使用，不能删除");
                }
                int i1 = baseMapper.selectCountByPoinvoiceS(ieVendorsVo.getVendorno());
                Preconditions.checkArgument(i1 == 0, "该国内公司号：" + id + "已被发票使用，不能删除");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeVendorsBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeVendorsBo> IeVendorsBos) {
        List<IeVendors> IeVendorss = BeanUtil.copyToList(IeVendorsBos, IeVendors.class);
        return baseMapper.saveBatchCom(IeVendorss);
    }

    @Override
    public TableDataInfo<IeVendorsVo> queryPageListByPurchase(IeVendorsBo bo, PageQuery pageQuery) {

        String objectno = "VD05";
        String sd01 = commFuncService.getDatashareSyntax(objectno, Convert.toInt(bo.getEmployeeId()), "ie_vendors.EmployeeId", "ie_vendors.empid");
        //查询登陆人信息
        LoginUser loginUser = LoginHelper.getLoginUser();
        //查询客户的信息
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, loginUser.getEmployeeid());
        VEmp emp = Db.getOne(vEmpLambdaQueryWrapper);


        String whereex = StrUtil.format("( {} OR (" +
            "( IE_VendorS.ShareSign = 'Y' OR ( IE_VendorS.ShareSign = 'D' AND IE_VendorS.deptid = {} ) ) OR (" +
            "EXISTS ( ( SELECT 1 FROM IE_VendEmployee WHERE ie_vendors.vendorno = IE_VendEmployee.vendorno AND employeeid = {} ) ) " +
            "OR EXISTS (" +
            "SELECT 1 FROM IE_VendEmployee LEFT OUTER JOIN hr_employeex ON IE_VendEmployee.employeeid = hr_employeex.employeeid" +
            " WHERE ie_vendors.vendorno = IE_VendEmployee.vendorno " +
            "AND hr_employeex.jobdutyid = {} ))))", sd01, emp.getDeptid(), bo.getEmployeeId(), bo.getEmployeeId());

        LambdaQueryWrapper<IeVendors> lqw = Wrappers.lambdaQuery(IeVendors.class);


        //单独加上租户
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isNotBlank(tenantId)){
            lqw.apply("ie_vendors.tenant_id = {0}", tenantId);
        }else{
            throw new ServiceException("无法获取租户信息");
        }

        if (ObjectUtil.isNotEmpty(bo.getVendorno())){
            lqw.like(IeVendors::getVendorno, bo.getVendorno());
        }
        if (ObjectUtil.isNotEmpty(bo.getConamec())){
            lqw.like(IeVendors::getConamec, bo.getConamec());
        }
        if (ObjectUtil.isNotEmpty(bo.getConamee())){
            lqw.like(IeVendors::getConamee, bo.getConamee());
        }
        if (ObjectUtil.isNotEmpty(bo.getEmployeeNo())){
            lqw.apply("f_get_empinfo ( ie_vendors.EmployeeId, 'no' ) like {0} ",bo.getEmployeeNo()+"%");
        }
        if (ObjectUtil.isNotEmpty(bo.getEmployeeName())){
            lqw.apply("f_get_empinfo ( ie_vendors.EmployeeId, 'name' ) like {0} ",bo.getEmployeeName()+"%");
        }

        lqw.apply("( UPPER ( ie_vendors.contrlb ) <> 'Y' OR ie_vendors.contrlb IS NULL )");


        Page<IeVendorsVo> result = baseMapper.queryPageListByPurchase(whereex, pageQuery.build(), lqw);
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(result.getRecords());
        return TableDataInfo.build(result);
    }


    public IeVendors selectByNameNo(String vendorNo, String vendorName) {
        QueryWrapper<IeVendors> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("vendorno", vendorNo).eq("conamec", vendorName);
        return getOne(queryWrapper);
    }

}
