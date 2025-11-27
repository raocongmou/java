package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.*;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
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
import org.dromara.system.tools.NumberToWordsConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.mapper.IeInvoicespendingMapper;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

/**
 * 单证受理主表Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-01
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvoicespendingServiceImpl extends ServiceImpl<IeInvoicespendingMapper, IeInvoicespending> implements IIeInvoicespendingService {

    private final IeInvoicespendingMapper baseMapper;
    private final IAcctCurrencycodeService acctCurrencycodeService;
    @Autowired
    private IIeInvcontactinfopendingService ieInvcontactinfopendingService;

    @Autowired
    private VEmpService vEmpService;
    @Autowired
    private IIeInvoicempendingService ieInvoicempendingService;
    @Autowired
    private IIeInvoices1pendingService ieInvoices1pendingService;
    @Autowired
    private IIeInvoiceAttach1pendingService ieInvoiceAttach1pendingService;

    private final IeFilesuploadServiceImpl ieFilesuploadService;

    @Autowired
    private CommFuncServiceImpl commFuncService;


    /**
     * 查询单证受理主表
     *
     * @param InvoiceNo 主键
     * @return 单证受理主表
     */
    @Override
    public IeInvoicespendingVo queryById(String InvoiceNo) {
        return baseMapper.selectVoById(InvoiceNo);
    }


    @Autowired
    CommFuncServiceImpl commFuncServicebean;

    /**
     * 分页查询单证受理主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理主表分页列表
     */
    @Override
    public TableDataInfo<IeInvoicespendingVo> queryPageList(IeInvoicespendingBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        String objectno = "SD01";
        String sd01 = StrUtil.format("(v_ie_invpending.EmployeeId = {} or v_ie_invpending.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String whereOr = "";

        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<IeInvoicespending> lqw = buildQueryWrapper(bo);

        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {
            sd01 = "1=1";
            lqw.eq(ObjectUtil.isEmpty(bo.getTijiaoStatus()),IeInvoicespending::getTijiaoStatus, "Y");
        } else {
            lqw.eq(IeInvoicespending::getEmployeeId, loginUser.getEmployeeid());

        }


        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
        } else {
            //没有查询条件  一般情况下

            whereOr = StrUtil.replace(StrUtil.format("{} AND {}", StrUtil.trim(IniQuerySyntax1), sd01), "IE_INVOICES", "v_ie_invpending");
        }

        Page<IeInvoicespendingVo> ieInvoicesVos = baseMapper.getvInvoiceList(whereOr, pageQuery.build(), lqw);
        CommTools.clearStrBlank(ieInvoicesVos.getRecords());

        if (CollUtil.isEmpty(ieInvoicesVos.getRecords())) {
            return TableDataInfo.build();
        }

        return TableDataInfo.build(ieInvoicesVos);
    }

    /**
     * 查询符合条件的单证受理主表列表
     *
     * @param bo 查询条件
     * @return 单证受理主表列表
     */
    @Override
    public List<IeInvoicespendingVo> queryList(IeInvoicespendingBo bo) {
        LambdaQueryWrapper<IeInvoicespending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvoicespending> buildQueryWrapper(IeInvoicespendingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvoicespending> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotBlank(bo.getInvoiceNo())) {
            lqw.apply("v_ie_invpending.InvoiceNo = {0}", bo.getInvoiceNo());
        }

        lqw.eq(StringUtils.isNotBlank(bo.getObjectNo()), IeInvoicespending::getObjectNo, bo.getObjectNo());
        lqw.between(params.get("beginInvoiceDate") != null && params.get("endInvoiceDate") != null,
            IeInvoicespending::getInvoiceDate, params.get("beginInvoiceDate"), StrUtil.format("{} 23:59:59", params.get("endInvoiceDate")));


        //出口日期
        lqw.apply(params.get("beginExportDate") != null && params.get("endExportDate") != null,
            "IE_INVOICES1.ExportDate BETWEEN {0} AND {1}", params.get("beginExportDate"), params.get("endExportDate"));
        //交单日期
//        lqw.between(params.get("beginshipdate") != null && params.get("endshipdate") != null,
//             IeInvoicespending::getShipdate, params.get("beginshipdate"), params.get("endshipdate"));
        //申报日期
        lqw.apply(params.get("beginsbdate") != null && params.get("endsbdate") != null,
            "IE_INVOICES1.sbdate BETWEEN {0} AND {1}", params.get("beginsbdate"), params.get("endsbdate"));

        //退单日期
        lqw.apply(params.get("begintddate") != null && params.get("endtddate") != null,
            "IE_INVOICES1.tddate BETWEEN {0} AND {1}", params.get("begintddate"), params.get("endtddate"));

        //是否退单
        if (ObjectUtil.isNotEmpty(params.get("hastddate"))) {
            String hastddatestr = Convert.toInt(params.get("hastddate")) == 1 ? "IS NOT NULL" : "IS NULL";

            lqw.apply(StrUtil.format("IE_INVOICES1.tddate {0}", hastddatestr));
        }


        lqw.eq(StringUtils.isNotBlank(bo.getCountryCode()), IeInvoicespending::getCountryCode, bo.getCountryCode());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryNameC()), IeInvoicespending::getCountryNameC, bo.getCountryNameC());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryNameE()), IeInvoicespending::getCountryCode, bo.getCountryNameE());
        lqw.likeRight(StringUtils.isNotBlank(bo.getCoNameE()), IeInvoicespending::getCoNameE, bo.getCoNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), IeInvoicespending::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getExchRate() != null, IeInvoicespending::getExchRate, bo.getExchRate());
        lqw.eq(StringUtils.isNotBlank(bo.getDLVTerm()), IeInvoicespending::getDLVTerm, bo.getDLVTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getPayTerm()), IeInvoicespending::getPayTerm, bo.getPayTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getExpectDays()), IeInvoicespending::getExpectDays, bo.getExpectDays());
        lqw.eq(bo.getLatShipDate() != null, IeInvoicespending::getLatShipDate, bo.getLatShipDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDlvPort()), IeInvoicespending::getDlvPort, bo.getDlvPort());
        lqw.eq(StringUtils.isNotBlank(bo.getPortShiping()), IeInvoicespending::getPortShiping, bo.getPortShiping());
        lqw.eq(StringUtils.isNotBlank(bo.getPortShipCode()), IeInvoicespending::getPortShipCode, bo.getPortShipCode());
        lqw.eq(StringUtils.isNotBlank(bo.getPortDesignation()), IeInvoicespending::getPortDesignation, bo.getPortDesignation());
        lqw.eq(StringUtils.isNotBlank(bo.getExptport()), IeInvoicespending::getExptport, bo.getExptport());
        lqw.eq(StringUtils.isNotBlank(bo.getExptportCode()), IeInvoicespending::getExptportCode, bo.getExptportCode());


        lqw.eq(StringUtils.isNotBlank(bo.getTRANSHIPMENT()), IeInvoicespending::getTRANSHIPMENT, bo.getTRANSHIPMENT());
        lqw.eq(StringUtils.isNotBlank(bo.getPARTIALSHIPMENT()), IeInvoicespending::getPARTIALSHIPMENT, bo.getPARTIALSHIPMENT());
        lqw.eq(StringUtils.isNotBlank(bo.getShipMark()), IeInvoicespending::getShipMark, bo.getShipMark());

        lqw.eq(StringUtils.isNotBlank(bo.getSTATUS()), IeInvoicespending::getSTATUS, bo.getSTATUS());
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), IeInvoicespending::getAUDITSTATU, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        lqw.eq(bo.getEmployeeId() != null, IeInvoicespending::getEmployeeId, bo.getEmployeeId());

        lqw.eq(bo.getDeptId() != null, IeInvoicespending::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getCONTRLA()), IeInvoicespending::getCONTRLA, bo.getCONTRLA());
        lqw.eq(bo.getEMPID() != null, IeInvoicespending::getEMPID, bo.getEMPID());

        lqw.eq(StringUtils.isNotBlank(bo.getDiscComm()), IeInvoicespending::getDiscComm, bo.getDiscComm());

        lqw.eq(bo.getInvoiceType() != null, IeInvoicespending::getInvoiceType, bo.getInvoiceType());
        lqw.eq(StringUtils.isNotBlank(bo.getNegotiationFlag()), IeInvoicespending::getNegotiationFlag, bo.getNegotiationFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IeInvoicespending::getConamejc, bo.getConamejc());

        lqw.eq(bo.getInvsid() != null, IeInvoicespending::getInvsid, bo.getInvsid());


        lqw.eq(bo.getAdminId() != null, IeInvoicespending::getAdminId, bo.getAdminId());
        lqw.like(StringUtils.isNotBlank(bo.getAdminName()), IeInvoicespending::getAdminName, bo.getAdminName());
        lqw.like(StringUtils.isNotBlank(bo.getAdminNickname()), IeInvoicespending::getAdminNickname, bo.getAdminNickname());
        lqw.eq(StringUtils.isNotBlank(bo.getLiushuihao()), IeInvoicespending::getLiushuihao, bo.getLiushuihao());
        lqw.eq(StringUtils.isNotBlank(bo.getShouliStatus()), IeInvoicespending::getShouliStatus, bo.getShouliStatus());
        lqw.eq(bo.getShouliDate() != null, IeInvoicespending::getShouliDate, bo.getShouliDate());
//        lqw.eq(StringUtils.isNotBlank(bo.getTijiaoStatus()), IeInvoicespending::getTijiaoStatus, bo.getTijiaoStatus());
        if(StringUtils.isNotBlank(bo.getTijiaoStatus())){
            if (bo.getTijiaoStatus().equals("A")){

            }else if (bo.getTijiaoStatus().equals("N") || bo.getTijiaoStatus().equals("Y")){
                lqw.eq(StringUtils.isNotBlank(bo.getTijiaoStatus()), IeInvoicespending::getTijiaoStatus, bo.getTijiaoStatus());
            }

        }


        lqw.eq(bo.getTijiaoDate() != null, IeInvoicespending::getTijiaoDate, bo.getTijiaoDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDenymsg1()), IeInvoicespending::getDenymsg1, bo.getDenymsg1());
        lqw.eq(StringUtils.isNotBlank(bo.getDenymsg2()), IeInvoicespending::getDenymsg2, bo.getDenymsg2());
        return lqw;
    }

    /**
     * 新增单证受理主表
     *
     * @param bo 单证受理主表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoicespendingBo bo) {
        IeInvoicespending add = MapstructUtils.convert(bo, IeInvoicespending.class);
        validEntityBeforeSave(add);

        add.setObjectNo("SD01");
        add.setAUDITSTATU("D");
        add.setCONTRLB("N");
        add.setSTATUS("U");
        add.setNegotiationFlag("N");
        add.setTRANSHIPMENT("N");
        add.setPARTIALSHIPMENT("N");
        add.setCONTRLA("Agent");

        Double totalProce = Convert.toDouble(add.getTotalPrice(), 0.0);
        //金额大写
        String codebizhong = "U.S. DOLLARS";
        if (add.getCurrencyCode() != null) {
            AcctCurrencycodeVo acctCurrencycodeVo = acctCurrencycodeService.queryById(add.getCurrencyCode());
            codebizhong = acctCurrencycodeVo.getCurrencynameE();
        }
        if (ObjectUtil.isNotEmpty(totalProce) && totalProce > 0) {
            String aw = StrUtil.format("SAY  {} {} ONLY", NumberToWordsConverter.convert(totalProce), codebizhong);
            add.setTotalAmountW(aw);
        }

        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInvsid(add.getInvsid());
        }
        return flag;
    }

    /**
     * 修改单证受理主表
     *
     * @param bo 单证受理主表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoicespendingBo bo) {
        IeInvoicespending update = MapstructUtils.convert(bo, IeInvoicespending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoicespending entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单证受理主表信息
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
     * @param IeInvoicespendingBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeInvoicespendingBo> IeInvoicespendingBos) {
        List<IeInvoicespending> IeInvoicespendings = BeanUtil.copyToList(IeInvoicespendingBos, IeInvoicespending.class);
        return baseMapper.saveBatchCom(IeInvoicespendings);
    }


    /**
     * 新增单证受理主表
     */

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public IeInvoicespendingBo add(JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        JSONObject ieInvoicesJSON = param.getJSONObject("IeInvoices");
        ieInvoicesJSON.set("EMPID", loginUser.getEmployeeid());
        ieInvoicesJSON.set("EmployeeId", loginUser.getEmployeeid());

        IeInvoicespendingBo ieInvoicespendingBo = BeanUtil.toBean(ieInvoicesJSON, IeInvoicespendingBo.class);
        IeInvoices1pendingBo ieInvoicespending1Bo = BeanUtil.toBean(param.get("IeInvoices1"), IeInvoices1pendingBo.class);


        if (ObjectUtil.isNotEmpty(ieInvoicespendingBo.getInvoiceNo())) {
            LambdaQueryWrapper<IeInvoicespending> lqwcheckinvono = Wrappers.lambdaQuery(IeInvoicespending.class);
            lqwcheckinvono.eq(IeInvoicespending::getInvoiceNo, ieInvoicespendingBo.getInvoiceNo());
            long count = Db.count(lqwcheckinvono);
            if (count >= 1) {
                throw new ServiceException("数据库存在重复出口发票号");
            }
        }


        List<IeInvoicempendingBo> ieInvoicempendingbos = BeanUtil.copyToList(param.getJSONObject("IeInvoicem").getJSONArray("insertRecords"), IeInvoicempendingBo.class);
        HashMap<String, Object> mtotal = MapUtil.newHashMap();
        if (CollUtil.isNotEmpty(ieInvoicempendingbos)) {
            mtotal = ieInvoicempendingService.computeTotal(ieInvoicempendingbos, Convert.toDouble(ieInvoicespendingBo.getExchRate()));
        }



        IeInvcontactinfopendingBo kehu = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("C"), IeInvcontactinfopendingBo.class);
        kehu.setControla("C");

        String sqlserverusertype = loginUser.getSqlserverusertype();

        VEmp vempone = vEmpService.getOne(new LambdaQueryWrapper<VEmp>().eq(VEmp::getEmployeeid, loginUser.getEmployeeid()), false);

        if (ObjectUtil.equals("outer", sqlserverusertype)) {
            if (ObjectUtil.isEmpty(ieInvoicespendingBo.getInvoiceNo())) {
                String s1 = IdUtil.simpleUUID();
                String sub = StrUtil.sub(StrUtil.format("{}{}", loginUser.getUsername(), s1), 0, 19);
                ieInvoicespendingBo.setInvoiceNo(sub);
            }

            //循环ieInvoicempendingbos
            for (IeInvoicempendingBo ieInvoicempendingBo : ieInvoicempendingbos) {
                ieInvoicempendingBo.setInvoiceno(ieInvoicespendingBo.getInvoiceNo());
            }
        } else if (ObjectUtil.equals("inner", sqlserverusertype)) {

        }



        ieInvoicespending1Bo.setInvoiceNo(ieInvoicespendingBo.getInvoiceNo());


        kehu.setInvoiceNo(ieInvoicespendingBo.getInvoiceNo());

        //添加单证主表默认信息
        VEmp emplogin = vEmpService.getOne(new LambdaQueryWrapper<VEmp>().eq(VEmp::getEmployeeid, loginUser.getEmployeeid()));
        ieInvoicespendingBo.setAdminId(loginUser.getEmployeeid());
        ieInvoicespendingBo.setAdminName(emplogin.getEmployeeno());
        ieInvoicespendingBo.setAdminNickname(emplogin.getEmployeename());
        ieInvoicespendingBo.setTotalPrice(Convert.toBigDecimal(mtotal.get("total")));
        ieInvoicespendingBo.setTotalPriceA(Convert.toBigDecimal(mtotal.get("totala")));
        ieInvoicespendingBo.setDeptId(Convert.toLong(vempone.getDeptid()));

        //设置合作方级别
        if (ObjectUtil.isNotEmpty(ieInvoicespendingBo.getEmployeeId())) {
            VEmp hezuofang = vEmpService.getOne(new LambdaQueryWrapper<VEmp>().eq(VEmp::getEmployeeid, ieInvoicespendingBo.getEmployeeId()).select(VEmp::getEmpLevel), false);
            ieInvoicespendingBo.setCustomerID(hezuofang.getEmpLevel());
        }


        this.insertByBo(ieInvoicespendingBo);

        Long intInvsid = Convert.toLong(ieInvoicespendingBo.getInvsid());
        kehu.setUniqueid(intInvsid);
//        kehu.setContInfoId(Convert.toInt(continfoid));




        CollUtil.map(ieInvoicempendingbos, obj -> {
            obj.setUniqueid(intInvsid);
            return obj;
        }, false);


        //添加联系方式
        ArrayList<IeInvcontactinfopendingBo> ieInvcontactinfopendingBos = CollUtil.newArrayList();
        ieInvcontactinfopendingBos.add(kehu);
        ieInvcontactinfopendingService.insertBatch(ieInvcontactinfopendingBos);

        //添加扩展数据
        BigDecimal insuramount = NumberUtil.mul(ieInvoicespendingBo.getTotalPrice(), NumberUtil.add(1.00, NumberUtil.div(ieInvoicespending1Bo.getInsurPlus(), 100.00)));
        ieInvoicespending1Bo.setInsurAmount(insuramount);
        ieInvoicespending1Bo.setUniqueid(intInvsid);
        ieInvoices1pendingService.insertByBo(ieInvoicespending1Bo);


        //添加打印单据信息
//        if (CollUtil.isNotEmpty(ieInvoiceAttach1pendingbos)) {
//            ieInvoiceAttach1pendingService.insertBatch(ieInvoiceAttach1pendingbos);
//        }


        //添加商品明细
        if (CollUtil.isNotEmpty(ieInvoicempendingbos)) {
            ieInvoicempendingService.insertBatch(ieInvoicempendingbos);
        }

        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(ieInvoicespendingBo.getInvsid());
                obj.setObjno(ieInvoicespendingBo.getInvoiceNo());
//                obj.setObjectno("tmppend");
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        return ieInvoicespendingBo;
    }

    /**
     * 统一跟新商品的美元价格
     *
     * @param param
     * @return
     */
    @Override
    public int updateInvoiceMPrice(JSONObject param) {
        return ieInvoicempendingService.updateInvoiceMPrice(param);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int edit(JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        IeInvoicespendingBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicespendingBo.class);

        ieInvoicesBo.setLiushuihao(null);


        //验证审批状态是否可以进行编辑 分为当前单据状态和对应结算单的状态
        IeInvoicespending oldieInvoices = baseMapper.selectOne(new LambdaQueryWrapper<>(IeInvoicespending.class).eq(IeInvoicespending::getInvsid, ieInvoicesBo.getInvsid()));
        CommTools.clearStrBlankone(oldieInvoices);


        String sqlserverusertype = loginUser.getSqlserverusertype();
        if (ObjectUtil.equals("outer", sqlserverusertype)) {
            //.受理状态=受理完成或不予受理：不允许修改、删除
            String[] shouliStatus = {"E", "D"};
            String[] shouliStatus2 = {"B"};
            if (ArrayUtil.contains(shouliStatus, oldieInvoices.getShouliStatus())) {
                throw new ServiceException("单据状态锁定中");
            } else if (ArrayUtil.contains(shouliStatus2, oldieInvoices.getShouliStatus())) {
                ieInvoicesBo.setShouliStatus("N");
                ieInvoicesBo.setTijiaoStatus("N");
            }

        }


        //报关资料更新
        IeInvoices1pendingBo ieInvoices1bo = BeanUtil.toBean(param.get("IeInvoices1"), IeInvoices1pendingBo.class);
        IeInvoices1pendingVo oldieInvoices1Vo = ieInvoices1pendingService.queryByUniqueid(Convert.toInt(oldieInvoices.getInvsid()));
        CommTools.clearStrBlankone(oldieInvoices1Vo);


        ieInvoices1bo.setUniqueid(ieInvoicesBo.getInvsid());
        IeInvoices1pending bean1 = BeanUtil.toBean(ieInvoices1bo, IeInvoices1pending.class);
        ieInvoices1pendingService.update(bean1);

        //更新联系信息
        IeInvcontactinfopendingBo kehu = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("C"), IeInvcontactinfopendingBo.class);
//        IeInvcontactinfopendingBo gongsi = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("B"), IeInvcontactinfopendingBo.class);

//        ArrayList<IeInvcontactinfopending> ieInvcontactinfos = CollUtil.newArrayList(BeanUtil.toBean(kehu, IeInvcontactinfopending.class), BeanUtil.toBean(gongsi, IeInvcontactinfopending.class));
        ArrayList<IeInvcontactinfopending> ieInvcontactinfos = CollUtil.newArrayList(BeanUtil.toBean(kehu, IeInvcontactinfopending.class));

        ieInvcontactinfopendingService.updateList(ieInvcontactinfos);
        ieInvoiceAttach1pendingService.edit(param, ieInvoicesBo);
        ieInvoicempendingService.edit(param, ieInvoicesBo, oldieInvoices);
        //附件
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(ieInvoicesBo.getInvsid());
                obj.setObjno(ieInvoicesBo.getInvoiceNo());
                obj.setObjectno("tmppend");
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }



        IeInvoicespending ieInvoices = BeanUtil.toBean(ieInvoicesBo, IeInvoicespending.class);
        int update = this.update(ieInvoices);



        return 1;
    }

    @Override
    public int update(IeInvoicespending bo) {
        UpdateWrapper<IeInvoicespending> qw = new UpdateWrapper<>();
        qw.eq("invsid", bo.getInvsid());
        IeInvoicespending clone = ObjectUtil.clone(bo);
        clone.setInvsid(null);
        Double totalProce = Convert.toDouble(clone.getTotalPrice(), 0.0);
        //金额大写
        String codebizhong = "U.S. DOLLARS";
        if (clone.getCurrencyCode() != null) {
            AcctCurrencycodeVo acctCurrencycodeVo = acctCurrencycodeService.queryById(clone.getCurrencyCode());
            codebizhong = acctCurrencycodeVo.getCurrencynameE();
        }
        if (ObjectUtil.isNotEmpty(totalProce) && totalProce > 0) {
            String aw = StrUtil.format("SAY {} {} ONLY", NumberToWordsConverter.convert(Convert.toDouble(clone.getTotalPrice())), codebizhong);
            clone.setTotalAmountW(aw);
        }
        return baseMapper.update(clone, qw);
    }


    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
//    @DSTransactional
    public int remove(String[] invoiceNos, Long userId) {

        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<IeInvoicespending> lqw = Wrappers.lambdaQuery(IeInvoicespending.class);
        lqw.in(IeInvoicespending::getInvsid, invoiceNos);
        List<IeInvoicespending> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                IeInvoicespending ieInvoices = list.get(i);
                CommTools.clearStrBlankone(ieInvoices);
                if (ObjectUtil.notEqual(ieInvoices.getEMPID(), userId)) {
                    throw new ServiceException("不能删除他人的单据");
                }
                if (ObjectUtil.notEqual(ieInvoices.getAUDITSTATU(), "D")) {
                    throw new ServiceException(ieInvoices.getInvoiceNo() + "该出口单证不可删除");
                }
            }


        } else {
            throw new ServiceException("没有找到对应的单据");
        }


        ieInvoices1pendingService.removeallByinvoiceNos(invoiceNos);
        ieInvoicempendingService.removeallByinvoiceNos(invoiceNos);
        ieInvcontactinfopendingService.removeallByinvoiceNos(invoiceNos);
        ieInvoiceAttach1pendingService.removeallByinvoiceNos(invoiceNos);

        ieFilesuploadService.removeallByinvoiceNos(invoiceNos);

        List<Integer> list1 = Convert.toList(Integer.class, invoiceNos);
        return this.removeBatchByIds(list1) ? 1 : 0;
    }

    @Override
    public int removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoicespending> qw = new QueryWrapper<>();
        qw.in("InvoiceNo", Convert.toList(invoiceNos));
        return baseMapper.delete(qw);
    }


    /**
     * 检查当前用户是否可以获取信息
     *
     * @param map
     * @return
     */
    @Override
    public boolean checkUser(Map<String, String> map) {


        String invoiceNo = Convert.toStr(map.get("InvoiceNo"));
        if (ObjectUtil.isNull(invoiceNo)) {
            throw new ServiceException("请输入正确的发票号");
        }

        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        IeInvoicespendingBo bo = new IeInvoicespendingBo();
        bo.setInvoiceNo(invoiceNo);

        TableDataInfo<IeInvoicespendingVo> res = this.queryPageList(bo, pageQuery);

        if (res.getTotal() != 1) {
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }

    /**
     * 提交审核
     *
     * @param param
     */
    @Override
    public void tijiaoshenhe(JSONObject param) {
        Integer invsid = param.getInt("invsid");

        if (ObjectUtil.isEmpty(invsid)) {
            throw new ServiceException("无效编号");
        }
        LambdaQueryWrapper<IeInvoicespending> lqw = Wrappers.lambdaQuery(IeInvoicespending.class);
        lqw.eq(IeInvoicespending::getInvsid, invsid);
        IeInvoicespendingVo ieInvoicespendingVo = baseMapper.selectVoOne(lqw, false);

        if (ObjectUtil.isEmpty(ieInvoicespendingVo)) {
            throw new ServiceException("查询不到对应单据");
        }
        String[] tijiaoStatus = {"Y"};
        if (ArrayUtil.contains(tijiaoStatus, ieInvoicespendingVo.getTijiaoStatus())) {
            throw new ServiceException("单据状态锁定中,不能提交审批");
        }

        LambdaUpdateWrapper<IeInvoicespending> luw = Wrappers.lambdaUpdate(IeInvoicespending.class);
        luw.eq(IeInvoicespending::getInvsid, invsid);
        luw.set(IeInvoicespending::getTijiaoStatus, "Y");
        luw.set(IeInvoicespending::getTijiaoDate, DateUtil.now());

        baseMapper.update(luw);

    }

    @Autowired
    private IIeInvoicesService ieInvoicesService;

    /**
     * 通过审批
     *
     * @param param
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void passshenpi(JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        Integer invsid = param.getInt("invsid");


        if (ObjectUtil.isEmpty(invsid)) {
            throw new ServiceException("无效编号");
        }
        LambdaQueryWrapper<IeInvoicespending> lqw = Wrappers.lambdaQuery(IeInvoicespending.class);
        lqw.eq(IeInvoicespending::getInvsid, invsid);
        IeInvoicespendingVo ieInvoicespendingVo = baseMapper.selectVoOne(lqw, false);

        if (ObjectUtil.equals("E", ieInvoicespendingVo.getShouliStatus())) {
            throw new ServiceException("已受理完成");
        }


        String[] shouliStatus = {"B", "D"};
        if (ArrayUtil.contains(shouliStatus, ieInvoicespendingVo.getShouliStatus())) {
            throw new ServiceException("当前状态不能审批");
        }


        String sqlserverusertype = loginUser.getSqlserverusertype();
        if (ObjectUtil.equals("outer", sqlserverusertype) && !ObjectUtil.equals(ieInvoicespendingVo.getEmployeeId(), loginUser.getEmployeeid())) {
            throw new ServiceException("无法查阅该信息");
        }

        // 以下内容改为弹框的方式用户自行添加

        /** //主表
         IeInvoices ieinvoicesinsert = BeanUtil.toBean(ieInvoicespendingVo, IeInvoices.class);
         ieinvoicesinsert.setCONTRLB("N");
         ieinvoicesinsert.setContrlc("0");
         ieinvoicesinsert.setRefNoTitle2("N");
         ieinvoicesinsert.setCMMSNSIGN1("N");
         ieinvoicesinsert.setCMMSNSIGN2("N");
         ieinvoicesinsert.setIsInvTakeOver("0");
         ieinvoicesinsert.setIsFinTakeOver("0");
         ieinvoicesinsert.setIspending(1);
         //联系信息

         Map<String, IeInvcontactinfopending> invcontactinfos =  ieInvcontactinfopendingService.getContactinfos(ieinvoicesinsert.getInvoiceNo());
         invcontactinfos.get("B").setContactInfoID(null);
         invcontactinfos.get("C").setContactInfoID(null);
         //商品信息
         List<IeInvoicempending> invms = ieInvoicempendingService.getInvomList(ieinvoicesinsert.getInvoiceNo());

         //运输信息  报关等信息 ie_Invoices1
         IeInvoices1pending invoices1Byno = ieInvoices1pendingService.getInvoices1Byno(ieinvoicesinsert.getInvoiceNo());
         IeInvoices1Bo invoices1insert = BeanUtil.toBean(invoices1Byno, IeInvoices1Bo.class);


         //单据打印
         List<IeInvoiceAttach1pending> invoattach1s = ieInvoiceAttach1pendingService.getInvoiceAttach1ByInvoiceNo(ieinvoicesinsert.getInvoiceNo());
         for(IeInvoiceAttach1pending invoattach1:invoattach1s){
         invoattach1.setAttchid(null);
         }




         JSONObject insertparam = new JSONObject();
         insertparam.set("IeInvoices1",invoices1insert);


         JSONArray invomsArr = new JSONArray(invms);
         JSONObject IeInvoicem = new JSONObject();
         IeInvoicem.set("insertRecords",invomsArr);
         insertparam.set("IeInvoicem",IeInvoicem);


         JSONObject IeInvcontactinfo = new JSONObject();
         IeInvcontactinfo.set("B",invcontactinfos.get("B"));
         IeInvcontactinfo.set("C",invcontactinfos.get("C"));
         insertparam.set("IeInvcontactinfo",IeInvcontactinfo);


         JSONArray InvoiceAttach1Insert = new JSONArray(invoattach1s);
         JSONObject InvoiceAttach1 = new JSONObject();
         InvoiceAttach1.set("insertRecords",InvoiceAttach1Insert);
         insertparam.set("IeInvoiceAttach1",InvoiceAttach1);

         //复制附件
         IeFilesuploadBo filesuploadBo = new IeFilesuploadBo();
         filesuploadBo.setDocentry(ieInvoicespendingVo.getInvsid());
         filesuploadBo.setObjectno("tmppend");

         List<IeFilesuploadVo> ieFilesuploadVos = ieFilesuploadService.queryList(filesuploadBo);
         List<IeFilesuploadVo> copyfiles = ieFilesuploadService.copyfile(ieFilesuploadVos);


         JSONArray IeFilesuploadInsert = new JSONArray(copyfiles);
         JSONObject IeFilesupload = new JSONObject();
         IeFilesupload.set("insertRecords",IeFilesuploadInsert);
         insertparam.set("IeFilesupload",IeFilesupload);

         ieinvoicesinsert.setInvsid(null);
         insertparam.set("IeInvoices",ieinvoicesinsert);

         IeInvoicesBo add = ieInvoicesService.add(insertparam, false);
         **/

        //修改受理表信息   这里改为一个接口，在 受理转出口单证制作的时候 回写
        IeInvoicespendingBo tempinvoicesdata = new IeInvoicespendingBo();
        tempinvoicesdata.setShouliStatus("E");
        tempinvoicesdata.setInvsid(ieInvoicespendingVo.getInvsid());
        tempinvoicesdata.setShouliDate(DateUtil.date());
        this.updateByBo(tempinvoicesdata);
    }

    /**
     * 退回和不予受理按钮
     *
     * @param param
     * @return
     */
    @Override
    public String denyinvo(JSONObject param) {
        Integer invsid = param.getInt("invsid");

        if (ObjectUtil.isEmpty(invsid)) {
            throw new ServiceException("无效编号");
        }

        String type = param.getStr("type");
        String denymsg1 = param.getStr("denymsg1");
        String[] denyType = {"B", "D"};
        if (!ArrayUtil.contains(denyType, type)) {
            throw new ServiceException("错误申请类型");
        }


        LambdaUpdateWrapper<IeInvoicespending> luw = Wrappers.lambdaUpdate(IeInvoicespending.class);
        luw.eq(IeInvoicespending::getInvsid, invsid);
        luw.set(IeInvoicespending::getShouliStatus, type);
        luw.set(IeInvoicespending::getDenymsg1, denymsg1);
//        luw.set(IeInvoicespending::getTijiaoStatus, "N");
        baseMapper.update(luw);

        String remsg = "";
        if (ObjectUtil.equals("B", type)) {
            remsg = "退回完成";
        } else if (ObjectUtil.equals("D", type)) {
            remsg = "不予受理完成";
        }


        return remsg;
    }

    /**
     * 生成单证后回写状态
     *
     * @param param
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void afterpass(JSONObject param) {

        JSONObject ieInvoices = param.getJSONObject("IeInvoices");
        String invoiceno = param.getStr("invoiceno");

        String oldliushuihao= ieInvoices.getStr("ReferenceNo");
        String oldinvoiceno = ieInvoices.getStr("InvoiceNo");


        if (ObjectUtil.isEmpty(oldliushuihao)) {
            throw new ServiceException("无效编号");
        }
        //修改主表
        LambdaUpdateWrapper<IeInvoicespending> luw = Wrappers.lambdaUpdate(IeInvoicespending.class);
        luw.eq(IeInvoicespending::getLiushuihao, oldliushuihao);
        luw.set(IeInvoicespending::getShouliStatus, "C");
        luw.set(IeInvoicespending::getInvoiceNo,invoiceno);
        luw.set(IeInvoicespending::getShouliDate, DateUtil.date());
        Db.update(luw);

        //修改子表
        LambdaUpdateWrapper<IeInvoices1pending> luwInvoices1 = Wrappers.lambdaUpdate(IeInvoices1pending.class);
        luwInvoices1.eq(IeInvoices1pending::getInvoiceNo, oldinvoiceno);
        luwInvoices1.set(IeInvoices1pending::getInvoiceNo, invoiceno);
        Db.update(luwInvoices1);

        //修改明细
        LambdaUpdateWrapper<IeInvoicempending> luwInvoicem = Wrappers.lambdaUpdate(IeInvoicempending.class);
        luwInvoicem.eq(IeInvoicempending::getInvoiceno, oldinvoiceno);
        luwInvoicem.set(IeInvoicempending::getInvoiceno, invoiceno);
        Db.update(luwInvoicem);

        //修改联系方式
        LambdaUpdateWrapper<IeInvcontactinfopending> luwInvcontactinfo = Wrappers.lambdaUpdate(IeInvcontactinfopending.class);
        luwInvcontactinfo.eq(IeInvcontactinfopending::getInvoiceNo, oldinvoiceno);
        luwInvcontactinfo.set(IeInvcontactinfopending::getInvoiceNo, invoiceno);
        Db.update(luwInvcontactinfo);

        //修改附件
        ieFilesuploadService.updateInvoiceNo(oldinvoiceno, invoiceno);
    }


}
