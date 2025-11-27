package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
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
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.*;
import org.dromara.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.mapper.IePoinvoicesMapper;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

/**
 * 采购发票登记Service业务层处理
 *
 * @author Xsx
 * @date 2025-04-15
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IePoinvoicesServiceImpl extends ServiceImpl<IePoinvoicesMapper, IePoinvoices> implements IIePoinvoicesService {

    private final IePoinvoicesMapper baseMapper;
    @Autowired
    private HrDepartmentxService hrDepartmentxService;

    @Autowired
    private VEmpService vEmpService;
    /**
     * 查询采购发票登记
     *
     * @param POInvoiceNo 主键
     * @return 采购发票登记
     */
    @Override
    public IePoinvoicesVo queryById(String POInvoiceNo){

        //加个权限判断
        HashMap<String, Object> check = MapUtil.newHashMap();
        check.put("POInvoiceNo",POInvoiceNo);
        this.checkUser(check);


        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);
        LambdaQueryWrapper<IePoinvoices> law = Wrappers.lambdaQuery(IePoinvoices.class);
        law.eq(IePoinvoices::getPOInvoiceNo,POInvoiceNo);
        Page<IePoinvoicesVo> iePoinvoicesVoPage = baseMapper.getvPageList("*", "", pageQuery.build(), law);
        IePoinvoicesVo iePoinvoicesVo = iePoinvoicesVoPage.getRecords().get(0);
        CommTools.clearStrBlankone(iePoinvoicesVo);
        IePoinvoicem1Bo m1bo = new IePoinvoicem1Bo();
        m1bo.setPOInvoiceNo(POInvoiceNo);
        List<IePoinvoicem1Vo> vos = iePoinvoicem1Service.queryList(m1bo);
        CommTools.clearStrBlank(vos);
        iePoinvoicesVo.setGoods(vos);
        if (iePoinvoicesVo.getDeptId() != null){
            HrDepartmentx dept = hrDepartmentxService.getById(iePoinvoicesVo.getDeptId());
            CommTools.clearStrBlankone(dept);
            iePoinvoicesVo.setDeptName(dept.getDeptname());
        }
        if (iePoinvoicesVo.getEmployeeId() != null){
            VEmp Employee = vEmpService.getOne(new QueryWrapper<VEmp>().eq("employeeid", iePoinvoicesVo.getEmployeeId()));
            CommTools.clearStrBlankone(Employee);
            iePoinvoicesVo.setEmployeeName(Employee.getEmployeename());
        }
        if (iePoinvoicesVo.getEmpId() != null){
            VEmp emp = vEmpService.getOne(new QueryWrapper<VEmp>().eq("employeeid", iePoinvoicesVo.getEmpId()));
            CommTools.clearStrBlankone(emp);
            iePoinvoicesVo.setEmpName(emp.getEmployeename());

        }


        return iePoinvoicesVo;
    }

    /**
     * 检查当前用户是否可以获取信息
     * @param map
     * @return
     */
    @Override
    public boolean checkUser(Map<String, Object> map) {


        String pOInvoiceNo = Convert.toStr(map.get("POInvoiceNo"));
        if (ObjectUtil.isNull(pOInvoiceNo)){
            throw new ServiceException("请输入正确的单据号");
        }
        Integer userId = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);



        IePoinvoicesBo bo = new IePoinvoicesBo();
        Map<String, Object> params = bo.getParams();
        params.put("pOInvoiceNo",pOInvoiceNo);

        TableDataInfo<IePoinvoicesVo> res = this.queryPageList(userId, bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }

    @Autowired
    CommFuncServiceImpl commFuncServicebean;
    /**
     * 分页查询采购发票登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 采购发票登记分页列表
     */
    @Override
    public TableDataInfo<IePoinvoicesVo> queryPageList(Integer userid,IePoinvoicesBo bo, PageQuery pageQuery) {
        String objectno = "PI01";
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "IE_PoinvoiceS.EmployeeId", "IE_PoinvoiceS.EmpId");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);
        String field = "IE_PoinvoiceS.*";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePoinvoices> lqw = buildQueryWrapper(bo);
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
            sd01 = StrUtil.format("(IE_PoinvoiceS.EmployeeId = {} or IE_PoinvoiceS.EmpId = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());

        }


        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
            //如果有查询条件
            whereOr = sd01;
        } else {
            //没有查询条件  一般情况下
            whereOr = StrUtil.format("{} AND {} AND {}", "UPPER ( IE_PoinvoiceS.AuditStatu ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", StrUtil.trim(IniQuerySyntax1), sd01);
        }


        Page<IePoinvoicesVo> result = baseMapper.getvPageList(field, whereOr, pageQuery.build(), lqw);
        List<IePoinvoicesVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的采购发票登记列表
     *
     * @param bo 查询条件
     * @return 采购发票登记列表
     */
    @Override
    public List<IePoinvoicesVo> queryList(IePoinvoicesBo bo) {
        LambdaQueryWrapper<IePoinvoices> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IePoinvoices> buildQueryWrapper(IePoinvoicesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePoinvoices> lqw = Wrappers.lambdaQuery();

        lqw.eq(StringUtils.isNotBlank(bo.getPOInvoiceLoc()), IePoinvoices::getPOInvoiceLoc, bo.getPOInvoiceLoc());


        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceType()), IePoinvoices::getInvoiceType, bo.getInvoiceType());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorNo()), IePoinvoices::getVendorNo, bo.getVendorNo());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorId()), IePoinvoices::getVendorId, bo.getVendorId());
        if(params.get("pOInvoiceNo") != null){
            lqw.eq(IePoinvoices::getPOInvoiceNo, params.get("pOInvoiceNo"));
        }else{
            lqw.like(StringUtils.isNotBlank(bo.getPOInvoiceNo()), IePoinvoices::getPOInvoiceNo, bo.getPOInvoiceNo());
        }
        lqw.like(StringUtils.isNotBlank(bo.getCoNameE()), IePoinvoices::getCoNameE, bo.getCoNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getReferenceNo()), IePoinvoices::getReferenceNo, bo.getReferenceNo());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxNo()), IePoinvoices::getTaxNo, bo.getTaxNo());
        lqw.eq(StringUtils.isNotBlank(bo.getAccountNo()), IePoinvoices::getAccountNo, bo.getAccountNo());
        lqw.like(StringUtils.isNotBlank(bo.getBankName()), IePoinvoices::getBankName, bo.getBankName());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), IePoinvoices::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), IePoinvoices::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getExchRate() != null, IePoinvoices::getExchRate, bo.getExchRate());
//        lqw.eq(bo.getTotalPrice() != null, IePoinvoices::getTotalPrice, bo.getTotalPrice());
        lqw.ge(params.get("beginTotalPrice") != null, IePoinvoices::getTotalPrice, params.get("beginTotalPrice"));
        lqw.le(params.get("endTotalPrice") != null, IePoinvoices::getTotalPrice, params.get("endTotalPrice"));


        lqw.eq(bo.getTotalPriceA() != null, IePoinvoices::getTotalPriceA, bo.getTotalPriceA());
        lqw.eq(bo.getTotalPriceNt() != null, IePoinvoices::getTotalPriceNt, bo.getTotalPriceNt());
        lqw.eq(StringUtils.isNotBlank(bo.getTotalAmountW()), IePoinvoices::getTotalAmountW, bo.getTotalAmountW());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), IePoinvoices::getStatus, bo.getStatus());
        lqw.eq(bo.getManagNO() != null, IePoinvoices::getManagNO, bo.getManagNO());
        lqw.eq(bo.getManagdate() != null, IePoinvoices::getManagdate, bo.getManagdate());
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), IePoinvoices::getAuditStatu, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        lqw.eq(bo.getEmployeeId() != null, IePoinvoices::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getGroupID() != null, IePoinvoices::getGroupID, bo.getGroupID());
        lqw.eq(bo.getDeptId() != null, IePoinvoices::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getUserCommit()), IePoinvoices::getUserCommit, bo.getUserCommit());
        lqw.eq(bo.getEmpId() != null, IePoinvoices::getEmpId, bo.getEmpId());
        lqw.eq(bo.getRPDate() != null, IePoinvoices::getRPDate, bo.getRPDate());
        lqw.eq(StringUtils.isNotBlank(bo.getConform()), IePoinvoices::getConform, bo.getConform());
        lqw.eq(bo.getConformdate() != null, IePoinvoices::getConformdate, bo.getConformdate());
        lqw.eq(StringUtils.isNotBlank(bo.getContrla()), IePoinvoices::getContrla, bo.getContrla());
        lqw.eq(StringUtils.isNotBlank(bo.getContrlb()), IePoinvoices::getContrlb, bo.getContrlb());
        lqw.eq(StringUtils.isNotBlank(bo.getContrlc()), IePoinvoices::getContrlc, bo.getContrlc());
        lqw.eq(StringUtils.isNotBlank(bo.getContrld()), IePoinvoices::getContrld, bo.getContrld());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), IePoinvoices::getObjectno, bo.getObjectno());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IePoinvoices::getConamejc, bo.getConamejc());
        lqw.eq(bo.getPosid() != null, IePoinvoices::getPosid, bo.getPosid());
        lqw.eq(bo.getIstakeover() != null, IePoinvoices::getIstakeover, bo.getIstakeover());
        lqw.eq(bo.getTakeoverdate() != null, IePoinvoices::getTakeoverdate, bo.getTakeoverdate());
        lqw.eq(bo.getTakeoverman() != null, IePoinvoices::getTakeoverman, bo.getTakeoverman());
        if (bo.getIstakeover1() != null){
            if (bo.getIstakeover1() == 1){
                lqw.eq(IePoinvoices::getIstakeover1, 1);
            } else if (bo.getIstakeover1() == 0) {
                lqw.ne(IePoinvoices::getIstakeover1, 1);
            }

        }


        lqw.eq(bo.getTakeoverman1() != null, IePoinvoices::getTakeoverman1, bo.getTakeoverman1());
        lqw.eq(bo.getQtysum() != null, IePoinvoices::getQtysum, bo.getQtysum());
        lqw.eq(StringUtils.isNotBlank(bo.getDatafrom()), IePoinvoices::getDatafrom, bo.getDatafrom());
        lqw.eq(StringUtils.isNotBlank(bo.getRzBelong()), IePoinvoices::getRzBelong, bo.getRzBelong());

        //录入日期
        lqw.between(params.get("beginIssuedate") != null && params.get("endIssuedate") != null,
            IePoinvoices::getIssuedate, params.get("beginIssuedate"), params.get("endIssuedate"));
        //发票日期
        lqw.between(params.get("beginInvoiceDate") != null && params.get("endInvoiceDate") != null,
            IePoinvoices::getInvoiceDate, params.get("beginInvoiceDate"), params.get("endInvoiceDate"));

        lqw.between(params.get("beginTakeoverdate1") != null && params.get("endTakeoverdate1") != null,
            IePoinvoices::getTakeoverdate1, params.get("beginTakeoverdate1"), params.get("endTakeoverdate1"));

        //认证时间
        lqw.between(params.get("beginrzDatetime") != null && params.get("endrzDatetime") != null,
            IePoinvoices::getRzDatetime, params.get("beginrzDatetime"), params.get("endrzDatetime"));

//        lqw.eq(bo.getTakeoverdate1() != null, IePoinvoices::getTakeoverdate1, bo.getTakeoverdate1());

        //是否结算
        if(params.get("isJiesuan") != null){

            if(params.get("isJiesuan").equals("1")){
                lqw.notExists("SELECT 1 FROM IE_PoinvoiceM1 m WHERE LTRIM(RTRIM(m.POInvoiceNo)) = IE_PoinvoiceS.POInvoiceNo AND not EXISTS (SELECT 1 FROM ie_jiesuan_s j WHERE m.invoiceno=j.invoiceno)");
            }else if (params.get("isJiesuan").equals("0")){
                lqw.exists("SELECT 1 FROM IE_PoinvoiceM1 m WHERE LTRIM(RTRIM(m.POInvoiceNo)) = IE_PoinvoiceS.POInvoiceNo AND not EXISTS (SELECT 1 FROM ie_jiesuan_s j WHERE m.invoiceno=j.invoiceno)");
            }
//            lqw.exists("EXISTS (SELECT 1 FROM IE_PoinvoiceM1 m LEFT JOIN ie_jiesuan_s j ON m.invoiceno = j.invoiceno WHERE LTRIM(RTRIM(m.POInvoiceNo)) = IE_PoinvoiceS.POInvoiceNo)");
        }

        return lqw;
    }

    /**
     * 新增采购发票登记
     *
     * @param bo 采购发票登记
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePoinvoicesBo bo) {
        IePoinvoices add = MapstructUtils.convert(bo, IePoinvoices.class);

        if(ObjectUtil.isEmpty(add.getCurrencyCode())){
            add.setCurrencyCode("RMB");
        }
        if(ObjectUtil.isEmpty(add.getExchRate())){
            add.setExchRate(BigDecimal.ONE);
        }
        if(ObjectUtil.isEmpty(add.getConform())){
            add.setConform("N");
        }
        if(add.getConform() == "Y" && ObjectUtil.isEmpty(add.getConformdate())){
            add.setConformdate(DateUtil.date());
        }
        if(ObjectUtil.isEmpty(add.getContrld())){
            add.setContrld("N");
        }
        if (ObjectUtil.isEmpty(add.getObjectno())){
            add.setObjectno("PM02");
        }
        if(ObjectUtil.isEmpty(add.getIstakeover())){
            add.setIstakeover(0L);
        }

        if( ObjectUtil.equal(add.getIstakeover(),1) && ObjectUtil.isEmpty(add.getTakeoverdate())){
            add.setTakeoverdate(DateUtil.date());
        }

        if(ObjectUtil.isEmpty(add.getIstakeover1())){
            add.setIstakeover1(0L);
        }


//        if (ObjectUtil.isEmpty(add.getDatafrom())){
//            add.setDatafrom("手工制单");
//        }

        //获取采购发票号

        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPosid(add.getPosid());
        }
        return flag;
    }

    /**
     * 修改采购发票登记
     *
     * @param bo 采购发票登记
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePoinvoicesBo bo) {
        IePoinvoices update = MapstructUtils.convert(bo, IePoinvoices.class);
        String poInvoiceNo = update.getPOInvoiceNo();
        if(ObjectUtil.isNotEmpty(bo)){
            //不允许修改主键
            update.setPOInvoiceNo(null);
            update.setTotalAmountW(null);
            update.setPosid(null);
        }
        validEntityBeforeSave(update);

        LambdaUpdateWrapper<IePoinvoices> updateWrapper = Wrappers.lambdaUpdate(IePoinvoices.class);
        updateWrapper.eq(IePoinvoices::getPOInvoiceNo, poInvoiceNo);


        return baseMapper.update(update, updateWrapper) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePoinvoices entity){
        //TODO 做一些数据校验,如唯一约束


    }

    /**
     * 校验并批量删除采购发票登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IePoinvoicesBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IePoinvoicesBo> IePoinvoicesBos) {
        List<IePoinvoices> IePoinvoicess = BeanUtil.copyToList(IePoinvoicesBos, IePoinvoices.class);
        return baseMapper.saveBatchCom(IePoinvoicess);
    }

    @Autowired
    private IIePoinvoicem1Service iePoinvoicem1Service;
    @Autowired
    private  IeFilesuploadServiceImpl ieFilesuploadService;


    /**
     * 添加接口
     * @param param
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public IePoinvoicesBo add(JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }

        //添加主表数据
        JSONObject IePoinvoicesJSON = param.getJSONObject("IePoinvoices");
        IePoinvoicesJSON.set("EmpId", loginUser.getEmployeeid());
        IePoinvoicesBo iePoinvoicesBo = BeanUtil.toBean(IePoinvoicesJSON, IePoinvoicesBo.class);
        // 判断采购发票号是否重复
        LambdaQueryWrapper<IePoinvoices> lqwcheckinvono = Wrappers.lambdaQuery(IePoinvoices.class);
        lqwcheckinvono.eq(IePoinvoices::getPOInvoiceNo, iePoinvoicesBo.getPOInvoiceNo());
        long count = Db.count(lqwcheckinvono);
        if (count >= 1) {
            throw new ServiceException("该采购发票号已存在,不允许保存");
        }

        //添加主表数据
        this.insertByBo(iePoinvoicesBo);


        //添加明细数据
        List<IePoinvoicem1Bo> iePoinvoicem1bos = BeanUtil.copyToList(param.getJSONObject("IePoinvoicem1").getJSONArray("insertRecords"), IePoinvoicem1Bo.class);
        if (CollUtil.isNotEmpty(iePoinvoicem1bos)) {
            CollUtil.map(iePoinvoicem1bos, obj -> {
                obj.setPOInvoiceNo(iePoinvoicesBo.getPOInvoiceNo());
                return obj;
            }, false);

            iePoinvoicem1Service.insertBatch(iePoinvoicem1bos);
        }
        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(iePoinvoicesBo.getPosid());
                obj.setObjno(iePoinvoicesBo.getPOInvoiceNo());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        return iePoinvoicesBo;
    }

    @Autowired
    private IIeInvoicesService ieInvoicesService;


    /**
     * 编辑
     * @param param
     */
    @Override
    public void edit(JSONObject param) {
        IePoinvoicesBo iePoinvoicesBo = BeanUtil.toBean(param.getJSONObject("IePoinvoices"), IePoinvoicesBo.class);
        ieInvoicesService.checkJiesuanauditstatus(iePoinvoicesBo.getTotalAmountW());

        //更新明细
        iePoinvoicem1Service.edit(param, iePoinvoicesBo);

        //附件
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(iePoinvoicesBo.getPosid());
                obj.setObjno(iePoinvoicesBo.getPOInvoiceNo());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }

        this.updateByBo(iePoinvoicesBo);


    }
    private final IIeInvoicemService ieInvoicemService;
    private final VIeInvoicesService vieInvoicesService;
    private final IIeInvoices1Service ieInvoices1Service;


    /**
     * 获取商品信息
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<HashMap<String, Object>> getInvomlist(IeInvoicemBo bo, PageQuery pageQuery) {
        TableDataInfo<HashMap<String, Object>> hashMapTableDataInfo = ieInvoicemService.queryPageList(bo, pageQuery);
        List<HashMap<String, Object>> invomList = hashMapTableDataInfo.getRows();


        QueryWrapper<VIeInvoices> wq = new QueryWrapper<>();
        wq.eq("InvoiceNo", bo.getInvoiceno());
        VIeInvoices vIeInvoices = vieInvoicesService.getOne(wq,false);
        CommTools.clearStrBlankone(vIeInvoices);

        IeInvoices1Vo ieInvoices1Vo = ieInvoices1Service.queryByNo(bo.getInvoiceno());
        CommTools.clearStrBlankone(ieInvoices1Vo);

        //对数据做处理
        String confirmno = "";
        //从ie_invoices1表confirmno取值（ie_invoices1.invoiceno = 出口发票号），如果为空，则从IE_ForeignListS表frgnarcno取值（IE_ForeignListS.invoiceno = 出口发票号)

        if (ieInvoices1Vo != null) {
            confirmno = ieInvoices1Vo.getConfirmNo();
        } else {
            LambdaQueryWrapper<IeForeignlists> law2 = Wrappers.lambdaQuery(IeForeignlists.class);
            law2.eq(IeForeignlists::getInvoiceno, bo.getInvoiceno());
            IeForeignlists ieForeignListS = Db.getOne(law2);
            CommTools.clearStrBlankone(ieForeignListS);
            if (ieForeignListS != null) {
                confirmno = ieForeignListS.getFrgnarcno();
            }
        }

        //consignid 出口发票的委托方，select employeeid from ie_invoices where invoiceno = 出口发票号
        Long consignid = vIeInvoices.getEmployeeId();
        String employeeName = vIeInvoices.getEmployeeName();
        //循环invomList
        if (ObjectUtil.isNotEmpty(invomList)){
            for (int i = 0; i < invomList.size(); i++) {
                HashMap<String, Object> item = invomList.get(i);
                item.put("confirmno", confirmno);
                item.put("consignid", consignid);
                item.put("employeeName", employeeName);
                Double quatity = Convert.toDouble(item.get("Quatity"), 0.0);
                item.put("notequantity", quatity);
                String uom = Convert.toStr(item.get("UOM"), "");
                item.put("noteuom", uom);

                item.put("appquantity", quatity);
                item.put("appuom", uom);
                Long invoiceMId = Convert.toLong(item.get("InvoiceMId"), 0L);
                item.put("invmid", invoiceMId);
                String refNo = Convert.toStr(item.get("RefNo"), "");
                item.put("detailno", refNo);
            }
        }


        return TableDataInfo.build(invomList);
    }
    @Autowired
    private IIeFileprocessService ieFileprocessService;
    /**
     * 提交审批
     *
     * @return
     */

    @Override
    public boolean auditapply(spFileaudit spf, Long userId) {
        spf.setApplytype(1);
        spf.setAuditclass(1);
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
        HashMap<String, Object> adg =hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0){
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag == 1 || flag == 2){
            auditstatus = "Y2";

            LambdaUpdateWrapper<IePoinvoices> upw = Wrappers.lambdaUpdate(IePoinvoices.class);
            upw.eq(IePoinvoices::getPOInvoiceNo, spf.getObjno());
            upw.set(IePoinvoices::getAuditStatu, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<IePoinvoices> upw = Wrappers.lambdaUpdate(IePoinvoices.class);
            upw.eq(IePoinvoices::getPOInvoiceNo, spf.getObjno());
            upw.set(IePoinvoices::getAuditStatu, auditstatus);
            return Db.update(upw);
        }

        return false;
    }

    /**
     * 申请撤销
     *
     * @return
     */

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        IePoinvoicesVo iePoinvoicesVo = this.queryById(spf.getObjno());
        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(iePoinvoicesVo.getAuditStatu(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }

        return true;
    }

    /**
     * 更新采购发票信息的qtysum ， 汇总对应的IE_PoinvoiceM1的notequantity给qtysum
     * @param param
     */
    @Override
    public void updateqtysum(JSONObject param) {
        IePoinvoicesBo iePoinvoicesBo = BeanUtil.toBean(param.getJSONObject("IePoinvoices"), IePoinvoicesBo.class);
        LambdaQueryWrapper<IePoinvoicem1> law = Wrappers.lambdaQuery(IePoinvoicem1.class);
        law.eq(IePoinvoicem1::getPOInvoiceNo, iePoinvoicesBo.getPOInvoiceNo());
        List<IePoinvoicem1> list = Db.list(law);
        BigDecimal totalNoteQuantity = list.stream()
            .map(IePoinvoicem1::getNotequantity) // 获取 notequantity 字段值
            .filter(Objects::nonNull) // 过滤 null 值
            .reduce(BigDecimal.ZERO, BigDecimal::add); // 累加
        //汇总对应的IE_PoinvoiceM1的notequantity给qtysum

        IePoinvoicesBo updatebo = new IePoinvoicesBo();
        updatebo.setQtysum(totalNoteQuantity);
        updatebo.setPOInvoiceNo(iePoinvoicesBo.getPOInvoiceNo());
        this.updateByBo(updatebo);
    }


}
