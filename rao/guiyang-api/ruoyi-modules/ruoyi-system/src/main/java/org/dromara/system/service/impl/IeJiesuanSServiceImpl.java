package org.dromara.system.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.excelvo.XinwlzExcelVo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.mapper.*;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 出口结算单Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-11
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeJiesuanSServiceImpl extends ServiceImpl<IeJiesuanSMapper, IeJiesuanS> implements IIeJiesuanSService {

    private final IeJiesuanSMapper baseMapper;

    /**
     * 查询出口结算单
     *
     * @param SID 主键
     * @return 出口结算单
     */
    @Override
    public IeJiesuanSVo queryById(Long SID) {

        IeJiesuanSVo ieJiesuanSVo = baseMapper.queryById(SID);
        CommTools.clearStrBlankone(ieJiesuanSVo);
        if(!StpUtil.hasPermission("system:fileprocess:audit")){
            HashMap<String, String> checkMp = MapUtil.newHashMap();
            checkMp.put("SID", Convert.toStr(ieJiesuanSVo.getSID()));
            this.checkUser(checkMp);
        }

        // 判断退税状态和退税金额
        HashMap<String, Object> rets = this.getTuisui(ieJiesuanSVo.getInvoiceno(), ieJiesuanSVo.getBgdh(), ieJiesuanSVo.getTotalamountts());
        ieJiesuanSVo.setOtherdecimal4((Double) rets.get("taxamt"));
        ieJiesuanSVo.setStatus((String) rets.get("status"));

        // 计算换汇成本  	(totalamountkp - totalamountts) / totalpricebg / usdrate
        LambdaQueryWrapper<VIeInvoices> lwq = Wrappers.lambdaQuery(VIeInvoices.class);
        lwq.eq(VIeInvoices::getInvoiceNo, ieJiesuanSVo.getInvoiceno());
        lwq.select(VIeInvoices::getExchRate, VIeInvoices::getCoNameE, VIeInvoices::getCountryNameC, VIeInvoices::getDiscComm);
        VIeInvoices one = Db.getOne(lwq);

        Double huanhuicb = 0.0;
        if (ObjectUtil.isNotEmpty(ieJiesuanSVo.getTotalpricebg()) && Convert.toDouble(ieJiesuanSVo.getTotalpricebg()) != 0.0) {
            huanhuicb = (Convert.toDouble(ieJiesuanSVo.getTotalamountkp()) - Convert.toDouble(ieJiesuanSVo.getTotalamountts())) / (Convert.toDouble(ieJiesuanSVo.getTotalpricebg()) / Convert.toDouble(one.getExchRate()));
            huanhuicb = Convert.toDouble(NumberUtil.round(huanhuicb, 8));
        }

        ieJiesuanSVo.setHuanhuicb(huanhuicb);
        ieJiesuanSVo.setUsdrate(Convert.toDouble(one.getExchRate()));
        //从单证获取贸易国和客户
        ieJiesuanSVo.setCoNameE(one.getCoNameE());
        LambdaQueryWrapper<PubCountryx> pubCountryxLambdaQueryWrapper = Wrappers.lambdaQuery(PubCountryx.class);
        pubCountryxLambdaQueryWrapper.like(PubCountryx::getCountrynameE, one.getDiscComm());
        PubCountryx one1 = Db.getOne(pubCountryxLambdaQueryWrapper);
        CommTools.clearStrBlankone(one1);
        ieJiesuanSVo.setDiscCommC(one1.getCountryName());


        return ieJiesuanSVo;
    }

    /**
     * 获取退税金额和退税状态
     */
    @Override
    public HashMap<String, Object> getTuisui(String invoiceno, String bgdh, BigDecimal totalamountts) {
        HashMap<String, Object> res = MapUtil.newHashMap();

        String status = "0";
        Double sumTaxamt = 0.0;
        if (StrUtil.isNotBlank(invoiceno) && StrUtil.isNotBlank(bgdh)) {
            sumTaxamt = baseMapper.sumTaxamt(bgdh);
            if (sumTaxamt <= 0.0) {
                sumTaxamt = baseMapper.sumTaxamount(invoiceno, bgdh);
            }

            if (sumTaxamt <= 0.0) {
                status = "0";
            } else {
                Double sub = sumTaxamt - Convert.toDouble(totalamountts);

                if (NumberUtil.toDouble(NumberUtil.round(sub, 2)) <= 0.1) {
                    status = "1";

                } else {
                    status = "2";
                }
            }

        }
        res.put("status", status);
        res.put("taxamt", sumTaxamt);
        return res;
    }

    /**
     * 分页查询出口结算单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口结算单分页列表
     */
    @Override
    public TableDataInfo<IeJiesuanSVo> queryPageList(IeJiesuanSBo bo, PageQuery pageQuery) {


        // TODO 加入内外部用户判断 s


        // TODO 加入内外部用户判断 e
        LambdaQueryWrapper<IeJiesuanS> lqw = buildQueryWrapper(bo);
        Page<IeJiesuanSVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeJiesuanSVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口结算单列表
     *
     * @param bo 查询条件
     * @return 出口结算单列表
     */
    @Override
    public List<IeJiesuanSVo> queryList(IeJiesuanSBo bo) {
        LambdaQueryWrapper<IeJiesuanS> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeJiesuanS> buildQueryWrapper(IeJiesuanSBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeJiesuanS> lqw = Wrappers.lambdaQuery();
        lqw.eq(ObjectUtil.isNotEmpty(bo.getSID()), IeJiesuanS::getSID, bo.getSID());
        //结算单号
        lqw.eq(StrUtil.isNotBlank(bo.getJsno()), IeJiesuanS::getJsno, bo.getJsno());
        lqw.in(params.get("AUDITSTATUArr") != null && StringUtils.isNotBlank((String) params.get("AUDITSTATUArr")), IeJiesuanS::getAuditstatus, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        //出口发票号 用 apply
        lqw.apply(StrUtil.isNotBlank(bo.getInvoiceno()), "ie_jiesuan_s.invoiceno  = {0}", bo.getInvoiceno());
        //协议号
        lqw.eq(StrUtil.isNotBlank(bo.getProtocolno()), IeJiesuanS::getProtocolno, bo.getProtocolno());
        //我方简称
        lqw.apply(StrUtil.isNotBlank(bo.getConamejc()), "ie_jiesuan_s.conamejc  = {0}", bo.getConamejc());
        //出口日期
        lqw.between(params.get("beginexportdate") != null && params.get("endexportdate") != null,
            IeJiesuanS::getExportdate, params.get("beginexportdate"), params.get("endexportdate"));
        //部门
        lqw.apply(ObjectUtil.isNotEmpty(bo.getDeptId()), "ie_jiesuan_s.DeptId  = {0}", bo.getDeptId());
        //合作方
        lqw.apply(ObjectUtil.isNotEmpty(bo.getEmployeeId()), "ie_jiesuan_s.EmployeeId  = {0}", bo.getEmployeeId());
        //录入日期
        lqw.between(params.get("beginInputDate") != null && params.get("endInputDate") != null,
            IeJiesuanS::getInputDate, params.get("beginInputDate"), params.get("endInputDate"));
        //退单日期
        lqw.between(params.get("beginotherdatetime2") != null && params.get("endotherdatetime2") != null,
            IeJiesuanS::getOtherdatetime2, params.get("beginotherdatetime2"), params.get("endotherdatetime2"));
        //录入人
        lqw.apply(ObjectUtil.isNotEmpty(bo.getEmpId()), "ie_jiesuan_s.EmpId  = {0}", bo.getEmpId());
        //录入部门
        lqw.eq(ObjectUtil.isNotEmpty(bo.getDeptidIn()), IeJiesuanS::getDeptidIn, bo.getDeptidIn());
        //交接
        if (ObjectUtil.isNotEmpty(bo.getIsTakeOver())){
            if (ObjectUtil.equal("1", bo.getIsTakeOver())){
                lqw.eq(IeJiesuanS::getIsTakeOver, bo.getIsTakeOver());
            }else{
                lqw.eq(IeJiesuanS::getIsTakeOver, bo.getIsTakeOver()).or().isNull(IeJiesuanS::getIsTakeOver);
            }

        }

        //交接人
        lqw.eq(ObjectUtil.isNotEmpty(bo.getTakeOverMan()), IeJiesuanS::getTakeOverMan, bo.getTakeOverMan());
        //交接日期用 between
        lqw.between(params.get("beginTakeOverDate") != null && params.get("endTakeOverDate") != null,
            IeJiesuanS::getTakeOverDate, params.get("beginTakeOverDate"), params.get("endTakeOverDate"));
        //结汇日期 between
        if (ObjectUtil.isNotEmpty(params.get("beginsettlementdate")) && ObjectUtil.isNotEmpty(params.get("endsettlementdate"))) {
            lqw.exists(StrUtil.format("SELECT 1 FROM ie_jesuan_set WHERE ie_jesuan_set.SID = ie_jiesuan_s.SID  AND to_char(settlementdate,'YYYYMM') >= '{}' AND to_char(settlementdate,'YYYYMM') <= '{}' ", params.get("beginsettlementdate"), params.get("endsettlementdate")));
        }
        //特殊情况需要计算退税 othervarchar1
        lqw.eq(ObjectUtil.isNotEmpty(bo.getOthervarchar1()), IeJiesuanS::getOthervarchar1, bo.getOthervarchar1());
        //预结算
        lqw.eq(ObjectUtil.isNotEmpty(bo.getOthervarchar2()), IeJiesuanS::getOthervarchar2, bo.getOthervarchar2());
        //报关单号
        lqw.eq(StrUtil.isNotBlank(bo.getBgdh()), IeJiesuanS::getBgdh, bo.getBgdh());
        //单证员
        lqw.eq(ObjectUtil.isNotEmpty(bo.getDzempid()), IeJiesuanS::getDzempid, bo.getDzempid());
        //所属团队
//        lqw.eq(ObjectUtil.isNotEmpty(bo.getTeamid()), IeJiesuanS::getTeamid, bo.getTeamid());
        lqw.apply(ObjectUtil.isNotEmpty(bo.getTeamid()), "ie_jiesuan_s.teamid = {0}", bo.getTeamid());
//        lqw.like(StringUtils.isNotBlank(bo.getTeamtitle()), IeJiesuanS::getTeamtitle, bo.getTeamtitle());
        //退税标识
        lqw.apply(ObjectUtil.isNotEmpty(bo.getStatus()), "ie_jiesuan_s.Status = {0}", bo.getStatus());
        //备注
        lqw.like(StringUtils.isNotBlank(bo.getNote()), IeJiesuanS::getNote, bo.getNote());
        //坏账
        lqw.eq(ObjectUtil.isNotEmpty(bo.getIsbad()), IeJiesuanS::getIsbad, bo.getIsbad());
        //委托方级别
        lqw.eq(ObjectUtil.isNotEmpty(bo.getClientlevel()), IeJiesuanS::getClientlevel, bo.getClientlevel());
        //新上行
        lqw.exists(ObjectUtil.isNotEmpty(params.get("CMMSNSIGN2")), StrUtil.format("select 1 from ie_invoices where ie_invoices.invoiceno = ie_jiesuan_s.invoiceno and COALESCE(ie_invoices.cmmsnsign2,'') = '{}'", params.get("CMMSNSIGN2")));
        //贸易国 DiscComm 用exists
        lqw.exists(ObjectUtil.isNotEmpty(params.get("DiscComm")), StrUtil.format("select 1 from ie_invoices  left outer join Pub_CountryX on ie_invoices.disccomm = Pub_CountryX.countryname_e where ie_jiesuan_s.invoiceno = ie_invoices.invoiceno and ie_invoices.disccomm='{}'", params.get("DiscComm")));
        //客户 conamee 用exists
        lqw.exists(ObjectUtil.isNotEmpty(params.get("conamee")), StrUtil.format("select 1 from ie_invoices where ie_jiesuan_s.invoiceno = ie_invoices.invoiceno and ie_invoices.conamee like '{}%'", params.get("conamee")));


        return lqw;
    }


    /**
     * 新增出口结算单
     *
     * @param bo 出口结算单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeJiesuanSBo bo) {
        IeJiesuanS add = MapstructUtils.convert(bo, IeJiesuanS.class);
        validEntityBeforeSave(add);
//        if (ObjectUtil.isEmpty(bo.getOthervarchar1())) {
//            bo.setOthervarchar1("N");
//        }

        Double ts_amount = 0.00;
        if (ObjectUtil.isNotEmpty(bo.getBgdh())) {
            ts_amount = baseMapper.getTsAmount(bo.getBgdh());
        }



        boolean flag = baseMapper.insert(add) > 0;
//        if (flag) {
//            bo.setSID(add.getSID());
//        }
        return flag;
    }

    /**
     * 修改出口结算单
     *
     * @param bo 出口结算单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeJiesuanSBo bo) {
        IeJiesuanS update = MapstructUtils.convert(bo, IeJiesuanS.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeJiesuanS entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口结算单信息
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


//        ieJesuanPoinvoiceService.deleteWithValidBySId(iejiesuanSBo.getSID());
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeJiesuanSBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeJiesuanSBo> IeJiesuanSBos) {
        List<IeJiesuanS> IeJiesuanSs = BeanUtil.copyToList(IeJiesuanSBos, IeJiesuanS.class);
        return baseMapper.saveBatchCom(IeJiesuanSs);
    }

    @Override
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvoices> lqw = Wrappers.lambdaQuery();
        lqw.eq(StrUtil.isNotBlank(bo.getInvoiceNo()), IeInvoices::getInvoiceNo, bo.getInvoiceNo());
        lqw.eq(StrUtil.isNotBlank(bo.getCoNameE()), IeInvoices::getCoNameE, bo.getCoNameE());
        lqw.ge(bo.getInvoiceDate() != null, IeInvoices::getInvoiceDate, bo.getInvoiceDate());
        lqw.eq(bo.getEmployeeId() != null, IeInvoices::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getAUDITSTATU() != null, IeInvoices::getAUDITSTATU, bo.getAUDITSTATU());
        lqw.eq(bo.getSTATUS() != null, IeInvoices::getSTATUS, bo.getSTATUS());
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), IeInvoices::getAUDITSTATU, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        if (LoginHelper.isSuperAdmin() || userId == null) {
            userId = 1988L;
        }

        //单独加上租户
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isNotBlank(tenantId)){
            lqw.apply("v_ie_invoices.tenant_id = {0}", tenantId);
        }else{
            throw new ServiceException("无法获取租户信息");
        }

        Page<VIeInvoicesVo> invoList = baseMapper.getInvoList(lqw, pageQuery.build(), userId);
        CommTools.clearStrBlank(invoList.getRecords());
        return TableDataInfo.build(invoList);
    }

    @Autowired
    private CommFuncServiceImpl commFuncServicebean;

    @Override
    public TableDataInfo<IeJiesuanSVo> getlist(Integer userid, IeJiesuanSBo bo, PageQuery pageQuery) {



        String objectno = "JS20";
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, Convert.toInt(userid), "ie_jiesuan_s.EmployeeId", "ie_jiesuan_s.EmpId");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);
        String field = "ie_jiesuan_s.*";
        LambdaQueryWrapper<IeJiesuanS> jiesuanSLambdaQueryWrapper = buildQueryWrapper(bo);
        // TODO 判断内外部用户 s

        LoginUser loginUser = LoginHelper.getLoginUser();
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
            sd01 = StrUtil.format("(ie_jiesuan_s.EmployeeId = {} or ie_jiesuan_s.EmpId = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());

        }

        String whereOr = "";
        if (StrUtil.isNotBlank(jiesuanSLambdaQueryWrapper.getSqlSegment())) {
//            如果有查询条件
            whereOr = sd01;
        } else {
            //没有查询条件  一般情况下
            whereOr = StrUtil.format("{} AND {}", StrUtil.trim(IniQuerySyntax1), sd01);
        }


        Page<IeJiesuanS> page = pageQuery.build();

        Page<IeJiesuanSVo> jiesuanList = baseMapper.getJiesuanList(field, whereOr, page, jiesuanSLambdaQueryWrapper);
        CommTools.clearStrBlank(jiesuanList.getRecords());

//        IPage<IeJiesuanSVo> voPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        if (CollUtil.isEmpty(jiesuanList.getRecords())) {
            return TableDataInfo.build();
        }


        return TableDataInfo.build(jiesuanList);
        // TODO 判断内外部用户 e
    }
    //===============================================用到的内部查询功能============================================

    /**
     * 获取出口结算单开票信息列表
     *
     * @param map
     * @param pageQuery
     * @return
     */
    @Override
    public HashMap<String, Object> kaipiaolist(Map<String, Object> map, PageQuery pageQuery) {
        String InvoiceNo = (String) map.get("InvoiceNo");
        if (StrUtil.isEmpty(InvoiceNo)) {
            throw new ServiceException("票据号不能为空");
        }
        List<LinkedHashMap<String, Object>> kaipiaolist = baseMapper.kaipiaolist(InvoiceNo);
        //计算金额
        //开票金额合计
        final Double[] kpje = {0.00};
        //退税金额合计
        final Double[] tsje = {0.00};
        // 开票金额 / 买断价 合计
        final Double[] kpjedivbuy = {0.00};
        CommTools.clearStrBlank(kaipiaolist);

        CollUtil.map(kaipiaolist, (obj) -> {
            Double noteamount = Convert.toDouble(obj.get("noteamount"), 0.00);
            kpje[0] = NumberUtil.add(kpje[0], noteamount);
            BigDecimal round = NumberUtil.round(NumberUtil.mul(NumberUtil.div(noteamount, NumberUtil.add(100.00 + Convert.toDouble(obj.get("atr")))), Convert.toDouble(obj.get("dtra"))), 2);
            obj.put("tsje", round);
            tsje[0] = NumberUtil.add(tsje[0], Convert.toDouble(round));
            if (ObjectUtil.isNotEmpty(obj.get("otherrate")) && Convert.toDouble(obj.get("otherrate")) != 0.0) {
                kpjedivbuy[0] += NumberUtil.div(noteamount, Convert.toDouble(obj.get("otherrate")));
            }

            return obj;
        }, true);
        //返回的数据
        HashMap<String, Object> rel = MapUtil.newHashMap();
        rel.put("kpje", kpje[0]);
        rel.put("tsje", tsje[0]);
        rel.put("kpjedivbuy", kpjedivbuy[0]);

        rel.put("kaipiaolist", kaipiaolist);

        return rel;
    }

    @Autowired
    private IeInvoicesMapper ieInvoicesMapper;
    @Autowired
    private IIeInvcontactinfoService ieInvcontactinfoService;

    /**
     * 添加付款信息的选择列表
     *
     * @param map
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<HashMap<String, Object>> fkxxlistforadd(Map<String, Object> map, PageQuery pageQuery) {

        if (ObjectUtil.isEmpty(map.get("InvoiceNo"))) {
            throw new ServiceException("单证票据号不能为空");
        }


        String InvoiceNo = Convert.toStr(map.get("InvoiceNo"));

        QueryWrapper<IeInvoices> invowq = new QueryWrapper<>();
        invowq.eq("InvoiceNo", InvoiceNo);
        invowq.select("EmployeeId,conamejc");
        IeInvoices ieInvoices = ieInvoicesMapper.selectOne(invowq);

        if (ieInvoices == null) {
            throw new ServiceException("单证查询无记录");
        }


        //组合查询条件
        QueryWrapper<Object> qw = new QueryWrapper();
        String ysh = (String) map.get("ysh");
        if (StrUtil.isNotBlank(ysh)) {
            List<String> yshsplit = StrUtil.split(ysh, ",");
            qw.notIn("ps.PayNo", yshsplit);

        }


        //查询IE_PoinvoiceM1付款公司   选择付款信息的时候只出现付过款的公司
//        List<LinkedHashMap<String, Object>> gongsi = baseMapper.getGongsi(InvoiceNo);
//        if (ArrayUtil.isNotEmpty(gongsi)) {
//            List<String> coNameEarr = BeanUtil.copyToList(CollUtil.distinct(CollUtil.getFieldValues(gongsi, "CoNameE")), String.class);
//            if (CollUtil.isNotEmpty(coNameEarr)) {
//                qw.in("IE_PaymentS.RcvCoName", coNameEarr);
//            }
//        }

//        IeCmpytinfotVo defContactInfo = ieInvcontactinfoService.getDefContactInfo();
        //查询开票信息列表，获取供应商编码
        List<LinkedHashMap<String, Object>> kaipiaolist = baseMapper.kaipiaolist(InvoiceNo);

        if (ArrayUtil.isNotEmpty(kaipiaolist)) {
            List<Object> vendorno = CollUtil.getFieldValues(kaipiaolist, "vendorno");
            CommTools.clearStrBlank(vendorno);
            //合并vendorno内相同的元素
            vendorno = CollUtil.distinct(vendorno);
            if (CollUtil.isNotEmpty(vendorno)) {
                qw.in("ps.companyno", vendorno);
            }
        }



        Page<HashMap<String, Object>> fkxxPage = baseMapper.fkxxlistforadd(ieInvoices, pageQuery.build(), qw);
        CommTools.clearStrBlank(fkxxPage.getRecords());
        List<HashMap<String, Object>> items = fkxxPage.getRecords();


        // 按供应商分组
//        Map<String, List<HashMap<String, Object>>> groupedItems = new HashMap<>();
//        for (HashMap<String, Object> item : items) {
//            String companyNo = Convert.toStr(item.get("companyno")); // 付款信息中的供应商编号
//            groupedItems.computeIfAbsent(companyNo, k -> new ArrayList<>()).add(item);
//        }
//
//        // 过滤并调整DueSum
//        List<HashMap<String, Object>> filteredItems = new ArrayList<>();
//        for (Map.Entry<String, List<HashMap<String, Object>>> entry : groupedItems.entrySet()) {
//            String companyNo = entry.getKey();
//            List<HashMap<String, Object>> companyItems = entry.getValue();
//            Double remaining = vendorInvoiceAmounts.getOrDefault(companyNo, 0.0); // 剩余开票金额
//
//            for (HashMap<String, Object> item : companyItems) {
//                Double currentDueSum = Convert.toDouble(item.get("DueSum"), 0.0); // 当前DueSum
//
//                if (remaining <= 0) {
//                    // 剩余金额不足，跳过
//                    continue;
//                }
//
//                if (currentDueSum < remaining) {
//                    // DueSum保持不变，剩余金额减少
//                    remaining -= currentDueSum;
//                    filteredItems.add(item); // 保留原值
//                } else {
//                    // DueSum设为剩余金额，剩余设为0
//                    item.put("DueSum", remaining); // 调整DueSum
//                    remaining = 0.0;
//                    filteredItems.add(item);
//                }
//            }
//        }
//        fkxxPage.setRecords(filteredItems);

        //分组计算 结束
        List<HashMap<String, Object>> map1 = CollUtil.map(fkxxPage.getRecords(), (obj) -> {

            String exchRate = NumberUtil.decimalFormat("#.0000", obj.get("ExchRate"));
            //付款金额RMB
            Double dueamount = Convert.toDouble(obj.get("dueamount"));
            //可结算金额(RMB)
            Double syje = NumberUtil.sub(dueamount, Convert.toDouble(obj.get("yjsamount")));


            obj.put("dueamount", NumberUtil.round(dueamount, 2));
            obj.put("syje", NumberUtil.round(syje, 2));
            obj.put("ExchRate", exchRate);
            if (!Objects.equals(Convert.toDouble(obj.get("DueSum")), Convert.toDouble(obj.get("dueamount")))) {
                String remark = StrUtil.format("{} {}", obj.get("CurrencyCode"), NumberUtil.decimalFormat("###,###.00", Convert.toDouble(obj.get("dueamount"))));
                obj.put("remark", remark);
            }

            return obj;
        }, true);


        return TableDataInfo.build(map1);
    }

    @Autowired
    private IeJesuanPayMapper ieJesuanPayMapper;

    @Override
    public TableDataInfo<LinkedHashMap<String, Object>> fukuanxinxi(IeJesuanPayBo bo, PageQuery pageQuery) {

        if (bo.getSID() == null) {
            throw new ServiceException("主表主键SID不能为空");
        }
        Map<String, Object> params = bo.getParams();
        int isAudit = Convert.toInt(params.get("isAudit"),0);

        LambdaQueryWrapper<IeJesuanPay> Wrapper = new LambdaQueryWrapper<>();
        Wrapper.apply("jp.SID = {0}", bo.getSID());

        IPage<IeJesuanPayVo> ieJesuanPayVoIPage = ieJesuanPayMapper.selectVoPageWithCompanyno(pageQuery.build(), Wrapper);

        if (CollUtil.isEmpty(ieJesuanPayVoIPage.getRecords())) {
            ArrayList<LinkedHashMap<String, Object>> emptyarr = CollUtil.newArrayList();
            return TableDataInfo.build(emptyarr);
        }
        List<LinkedHashMap<String, Object>> ieJesuanpayVoList = CollUtil.newArrayList();

        CollUtil.map(ieJesuanPayVoIPage.getRecords(), ieJesuanPayVo -> {
            LinkedHashMap<String, Object> bean = (LinkedHashMap<String, Object>) BeanUtil.toBean(ieJesuanPayVo, LinkedHashMap.class);
            bean.put("settlementdate", DateUtil.format((Date) bean.get("settlementdate"), "yyyy-MM-dd"));
            bean.put("duepaydate", DateUtil.format((Date) bean.get("duepaydate"), "yyyy-MM-dd"));
            Double rzrmb = NumberUtil.mul(Convert.toDouble(bean.get("settlementmoney")), Convert.toDouble(bean.get("exchangerate")));
            bean.put("rzrmb", NumberUtil.round(rzrmb, 2));
            if (bean.get("exchrate") == null) {
                bean.put("exchrate", 1.00);
            } else {

                bean.put("exchrate", NumberUtil.decimalFormat("#.0000", bean.get("exchrate")));
            }
            //record.dueamountrmb = convertToNumber(res[i].dueamount) * (parseFloat(res[i].ExchRate) || 1);
            Double dueamountrmb = Convert.toDouble(bean.get("dueamount")) * Convert.toDouble(bean.get("exchrate"));
            bean.put("dueamountrmb", NumberUtil.decimalFormat("#.00", dueamountrmb));


            bean.put("syje", this.getSyje(ieJesuanPayVo.getPaymentMID(),isAudit));
            ieJesuanpayVoList.add(bean);
            return ieJesuanPayVo;
        }, true);
        CommTools.clearStrBlank(ieJesuanpayVoList);
        return TableDataInfo.build(ieJesuanpayVoList);
    }

    /**
     * 获取可结算金额RMB
     *
     * @param PaymentMID
     * @param isAudit
     * @return
     */
    private Double getSyje(Long PaymentMID, int isAudit){
        //1.获取yjs

        Double yjs = 0.0;
        if (isAudit == 1){
            yjs = ieJesuanPayMapper.getYjsForAudit(PaymentMID);
        }else{
            yjs = ieJesuanPayMapper.getYjs(PaymentMID);
        }

        HashMap<String,Object> pay = ieJesuanPayMapper.getPay(PaymentMID);
        yjs = ObjectUtil.isEmpty(yjs) ? 0.0 : yjs;
        Double DueSum = Convert.toDouble(pay.getOrDefault("DueSum",0.0));
        Double ExchRate = Convert.toDouble(pay.getOrDefault("ExchRate",1.0));
        BigDecimal syje = NumberUtil.round(DueSum * ExchRate - yjs, 2);
        return Convert.toDouble(syje);
    }

    /**
     * 获取费用明细列表
     *
     * @param map
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<LinkedHashMap<String, Object>> feiyong(Map<String, Object> map, PageQuery pageQuery) {
        if (ObjectUtil.isEmpty(map.get("InvoiceNo"))) {
            throw new ServiceException("单证票据号不能为空");
        }
        String InvoiceNo = Convert.toStr(map.get("InvoiceNo"));
        Page<LinkedHashMap<String, Object>> feiyonglist = baseMapper.feiyonglist(InvoiceNo, pageQuery.build());
        CommTools.clearStrBlank(feiyonglist.getRecords());
        CollUtil.map(feiyonglist.getRecords(), obj -> {
            obj.put("DueSum", Convert.toDouble(obj.get("DueSum")));
            return obj;
        }, true);
        return TableDataInfo.build(feiyonglist);
    }

    @Override
    public LinkedHashMap<String, Object> qitafeiyong(Map<String, Object> map) {
        if (ObjectUtil.isEmpty(map.get("InvoiceNo"))) {
            throw new ServiceException("单证票据号不能为空");
        }
        String InvoiceNo = Convert.toStr(map.get("InvoiceNo"));
        List<LinkedHashMap<String, Object>> feiyonglist = baseMapper.qitafeiyong(InvoiceNo);
        CommTools.clearStrBlank(feiyonglist);
        Map<String, Double> zip = ArrayUtil.zip(Convert.toStrArray(CollUtil.getFieldValues(feiyonglist, "payitem")), Convert.toDoubleArray(CollUtil.getFieldValues(feiyonglist, "payitemsum")));


        return (LinkedHashMap<String, Object>) BeanUtil.toBean(zip, LinkedHashMap.class);
    }

    @Autowired
    private CommFuncServiceImpl commFuncService;

    @Autowired
    private IeJesuanSetServiceImpl ieJesuanSetService;

    @Autowired
    private IeJesuanPayServiceImpl ieJesuanPayService;

    @Autowired
    private IeJesuanPoinvoiceServiceImpl ieJesuanPoinvoiceService;

    /**
     * 更新退税状态
     */
    @Override
    public void updatetsstatus(Long SID) {
        IeJiesuanSVo ieJiesuanSVo = baseMapper.queryById(SID);
        HashMap<String, Object> rets = this.getTuisui(ieJiesuanSVo.getInvoiceno(), ieJiesuanSVo.getBgdh(), ieJiesuanSVo.getTotalamountts());
        ieJiesuanSVo.setOtherdecimal4((Double) rets.get("taxamt"));
        ieJiesuanSVo.setStatus((String) rets.get("Status"));
        IeJiesuanS ieJiesuanS = new IeJiesuanS();
        ieJiesuanS.setSID(SID);
        ieJiesuanS.setOtherdecimal4(ieJiesuanSVo.getOtherdecimal4());
        ieJiesuanS.setStatus(ieJiesuanSVo.getStatus());

        baseMapper.updateById(ieJiesuanS);
    }

    @Override
    public void updatetsstatusByBo(IeJiesuanSBo iejiesuanSBo) {
        HashMap<String, Object> rets = this.getTuisui(iejiesuanSBo.getInvoiceno(), iejiesuanSBo.getBgdh(), iejiesuanSBo.getTotalamountts());
        iejiesuanSBo.setOtherdecimal4((Double) rets.get("taxamt"));
        iejiesuanSBo.setStatus((String) rets.get("status"));

    }

    /**
     * 新增出口结算单
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public R<HashMap<String, Object>> add(JSONObject param) {
        JSONObject ieJiesuanS = param.getJSONObject("IeJiesuanS");
        if (ObjectUtil.isEmpty(ieJiesuanS)) {
//            return R.fail("不能提交空的结算单");
            throw new ServiceException("不能提交空的结算单");
        }


        //检查invoiceno是否重复
        IeJiesuanS ieJiesuanScount = new IeJiesuanS();
        ieJiesuanScount.setInvoiceno(ieJiesuanS.getStr("invoiceno"));
        if (Db.count(ieJiesuanScount) > 0) {
//            return R.fail("出口发票号不能重复");
            throw new ServiceException("出口发票号不能重复");
        }
        String invoiceno = ieJiesuanS.getStr("invoiceno");



        IeJiesuanSBo iejiesuanSBo = BeanUtil.toBean(ieJiesuanS, IeJiesuanSBo.class);
        String deptidIn = commFuncService.getempinfo(ieJiesuanS.getInt("EmpId"), "deptid");
        String DeptId = commFuncService.getempinfo(ieJiesuanS.getInt("EmployeeId"), "deptid");
        Long SID = Convert.toLong(commFuncService.getNextObjid("ie_jiesuan_SID"));
        LoginUser loginUser = LoginHelper.getLoginUser();

        iejiesuanSBo.setSID(SID);
        iejiesuanSBo.setDeptId(Convert.toLong(DeptId));
        iejiesuanSBo.setDeptidIn(Convert.toLong(deptidIn));
        iejiesuanSBo.setEmpId(loginUser.getEmployeeid());


        //转化坏账类型
        if (ObjectUtil.isNotEmpty(iejiesuanSBo.getBadtype())) {
            JSONArray objects = JSONUtil.parseArray(iejiesuanSBo.getBadtype());
            String join = CollUtil.join(JSONUtil.toList(objects, String.class), ",");
            iejiesuanSBo.setBadtype(join);
        }

        //统一设置主表计算值
        this.setdefvalue(iejiesuanSBo,param);

        //添加主表数据
        this.insertByBo(iejiesuanSBo);


        //添加收汇信息
        ieJesuanSetService.add(param, iejiesuanSBo);


        //添加付款信息
        ieJesuanPayService.add(param, iejiesuanSBo);

        //添加开票信息
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(999);
        pageQuery.setPageNum(1);

        List<LinkedHashMap<String, Object>> kaipiaolist = baseMapper.kaipiaolist(ieJiesuanS.getStr("invoiceno"));
        this.insertJesuanPoinvoice(kaipiaolist, SID);
        HashMap<String, Object> resmap = new HashMap<String, Object>();
        resmap.put("SID", SID);
        resmap.put("invoiceno", ieJiesuanS.getStr("invoiceno"));

//        this.updatetsstatus(SID);
        return R.ok("添加成功", resmap);
    }

    /**
     * 修改一些不需要显示的计算值
      * @param iejiesuanSBo
     */
    private IeJiesuanSBo setdefvalue(IeJiesuanSBo iejiesuanSBo,JSONObject param) {
        Double exchrate = NumberUtil.isValidNumber(iejiesuanSBo.getExchrate()) ? Convert.toDouble(iejiesuanSBo.getExchrate()) : 1;
        //这里的totalpricea是出口单证里面的totalpricea
        LambdaQueryWrapper<IeInvoices> ieInvoicesMapperlqw = Wrappers.lambdaQuery();
        ieInvoicesMapperlqw.eq(IeInvoices::getInvoiceNo, iejiesuanSBo.getInvoiceno());
        IeInvoices ieInvoices = ieInvoicesMapper.selectOne(ieInvoicesMapperlqw);
        Double totalpricea = Convert.toDouble(ieInvoices.getTotalPriceA(),0.0);

        JSONObject ieJiesuanS = param.getJSONObject("IeJiesuanS");

        //查询 ie_Invoices1
        LambdaQueryWrapper<IeInvoices1> law1 = Wrappers.lambdaQuery(IeInvoices1.class);
        law1.eq(IeInvoices1::getInvoiceNo, ieJiesuanS.getStr("invoiceno"));
        IeInvoices1 ieinvoices1 = Db.getOne(law1);
        CommTools.clearStrBlankone(ieinvoices1);

        Map<String, Object> baoyyunfee = this.getBaoyyunfee(ieinvoices1);

        //totalprice = totalpricea * exchrate
        iejiesuanSBo.setTotalprice(NumberUtil.round(totalpricea + Convert.toDouble(baoyyunfee.get("shippFee"),0.0) + Convert.toDouble(baoyyunfee.get("EstimInsurFee"),0.0),2));
        //totalpricebga = totalpricebg

        iejiesuanSBo.setTotalpricebga(iejiesuanSBo.getTotalpricebg());

        //更新退税信息
        this.updatetsstatusByBo(iejiesuanSBo);

        //逾期检查
        if(this.checkyuqi(param,null) && !ObjectUtil.equals(iejiesuanSBo.getOthervarchar1(),"Y")){
            iejiesuanSBo.setTotalamountts(Convert.toBigDecimal(0.0));
        }
        //如果othervarchar2是空值时，设置默认值为N
        if (ObjectUtil.isEmpty(iejiesuanSBo.getOthervarchar2())) {
            iejiesuanSBo.setOthervarchar2("N");
        }

        //otherdecimal2和otherdecimal3 如果是空，设置为0
        if (ObjectUtil.isEmpty(iejiesuanSBo.getOtherdecimal2())) {
            iejiesuanSBo.setOtherdecimal2(BigDecimal.valueOf(0.0));
        }
        if (ObjectUtil.isEmpty(iejiesuanSBo.getOtherdecimal3())) {
            iejiesuanSBo.setOtherdecimal3(0.0);
        }
        //commamount如果是空，默认为0
        if (ObjectUtil.isEmpty(iejiesuanSBo.getCommamount())) {
            iejiesuanSBo.setCommamount(BigDecimal.valueOf(0.0));
        }


        return iejiesuanSBo;
    }

    @Override
    public boolean insertJesuanPoinvoice(List<LinkedHashMap<String, Object>> kaipiaolist, Long SID) {
        if (CollUtil.isNotEmpty(kaipiaolist)) {
            List<IeJesuanPoinvoiceBo> IeJesuanPoinvoices = CollUtil.newArrayList();
            for (LinkedHashMap<String, Object> kaipiaolistobj : kaipiaolist) {
                JSONObject parseObj = JSONUtil.parseObj(kaipiaolistobj);
                IeJesuanPoinvoiceBo ieJesuanPoinvoiceBo = BeanUtil.toBean(kaipiaolistobj, IeJesuanPoinvoiceBo.class);
                ieJesuanPoinvoiceBo.setSID(SID);
                ieJesuanPoinvoiceBo.setPoinvoiceno(parseObj.getStr("POInvoiceNo"));
                ieJesuanPoinvoiceBo.setInvoicedate(parseObj.getDate("InvoiceDate"));
                ieJesuanPoinvoiceBo.setConamee(parseObj.getStr("CoNameE"));
                IeJesuanPoinvoices.add(ieJesuanPoinvoiceBo);
            }

            return ieJesuanPoinvoiceService.insertBatch(IeJesuanPoinvoices);
        }
        return false;
    }


    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public R<HashMap<String, Object>> edit(JSONObject param) {
        JSONObject ieJiesuanS = param.getJSONObject("IeJiesuanS");
        if (ObjectUtil.isEmpty(ieJiesuanS)) {
            throw new ServiceException("不能提交空的结算单");
        }
        IeJiesuanSBo iejiesuanSBo = BeanUtil.toBean(ieJiesuanS, IeJiesuanSBo.class);

        /** 判断审批状态**/
        IeJiesuanS oldIeJiesuanS = baseMapper.selectOne(new LambdaQueryWrapper<>(IeJiesuanS.class).eq(IeJiesuanS::getInvoiceno, iejiesuanSBo.getInvoiceno()));
        CommTools.clearStrBlankone(oldIeJiesuanS);
        commFuncService.checkEditByAuditstatus(oldIeJiesuanS.getAuditstatus());


        //检查invoiceno是否重复
        IeJiesuanS ieJiesuanScount = new IeJiesuanS();
        ieJiesuanScount.setInvoiceno(ieJiesuanS.getStr("invoiceno"));
        if (Db.count(ieJiesuanScount) > 1) {
            throw new ServiceException("出口发票号不能重复");
        }



        //转化坏账类型
        if (ObjectUtil.isNotEmpty(iejiesuanSBo.getBadtype())) {
            JSONArray objects = JSONUtil.parseArray(iejiesuanSBo.getBadtype());
            String join = CollUtil.join(JSONUtil.toList(objects, String.class), ",");
            iejiesuanSBo.setBadtype(join);
        }


        //统一设置主表计算值
        this.setdefvalue(iejiesuanSBo,param);

        this.updateByBo(iejiesuanSBo);


        //编辑收汇信息
        ieJesuanSetService.edit(param, iejiesuanSBo);


        //编辑付款信息
        ieJesuanPayService.edit(param, iejiesuanSBo);

        //编辑开票信息
        //先删除
        ieJesuanPoinvoiceService.deleteWithValidBySId(iejiesuanSBo.getSID());
        //再添加
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(999);
        pageQuery.setPageNum(1);
        List<LinkedHashMap<String, Object>> kaipiaolist = baseMapper.kaipiaolist(ieJiesuanS.getStr("invoiceno"));
        this.insertJesuanPoinvoice(kaipiaolist, iejiesuanSBo.getSID());


        HashMap<String, Object> resmap = new HashMap<String, Object>();
        resmap.put("SID", iejiesuanSBo.getSID());
        resmap.put("invoiceno", iejiesuanSBo.getInvoiceno());

        return R.ok("编辑成功", resmap);
    }

    @Autowired
    private IeInvoicemMapper ieInvoicemMapper;

    @Autowired
    private CommFuncMapper commFuncMapper;

    /**
     * 计算FOB报关金额
     *
     * @param invo
     * @return
     */
    @Override
    public BigDecimal getTotalpricebg(VIeInvoices invo, IeInvoices1 ieinvoices1) {

        //totalpricebg  FOB报关金额 开票金额-运保费
        LambdaQueryWrapper<IeInvoicem> lqwDtra0 = Wrappers.lambdaQuery(IeInvoicem.class)
            .eq(IeInvoicem::getInvoiceno, invo.getInvoiceNo())
            .eq(IeInvoicem::getObjectNo, "ED11").select(IeInvoicem::getSubPrice);
        List<IeInvoicemVo> ieInvoicemVos = ieInvoicemMapper.selectVoList(lqwDtra0);
        // 获取所有 subprice 的值
        List<BigDecimal> subPriceList = CollUtil.getFieldValues(ieInvoicemVos, "SubPrice", BigDecimal.class);
        // 计算 subprice 的总和
        BigDecimal totalED11SubPrice = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(subPriceList)) {
            totalED11SubPrice = subPriceList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        }

        Map<String, Object> baoyyunfee = this.getBaoyyunfee(ieinvoices1);
        //计算运费
        BigDecimal shippFee = (BigDecimal) baoyyunfee.get("shippFee");
        shippFee = ObjectUtil.isNotEmpty(shippFee) ? shippFee : new BigDecimal(0);
        //计算保费
        BigDecimal EstimInsurFee = (BigDecimal) baoyyunfee.get("EstimInsurFee");
        EstimInsurFee = ObjectUtil.isNotEmpty(EstimInsurFee) ? EstimInsurFee : new BigDecimal(0);

        Double v = Convert.toDouble(totalED11SubPrice) - Convert.toDouble(shippFee) - Convert.toDouble(EstimInsurFee);
        return Convert.toBigDecimal(v);
    }

    /**
     * 计算保费运费
     *
     * @param ieinvoices1
     * @return
     */
    private Map<String, Object> getBaoyyunfee(IeInvoices1 ieinvoices1) {

        //计算运费
        BigDecimal shippFee = ObjectUtil.isNotEmpty(ieinvoices1.getShippFee1()) && ieinvoices1.getShippFee1().compareTo(BigDecimal.ZERO) != 0 ? ieinvoices1.getShippFee1() : ieinvoices1.getShippFee();
        //计算保费
        BigDecimal EstimInsurFee = ObjectUtil.isNotEmpty(ieinvoices1.getInsuranceFee()) && ieinvoices1.getInsuranceFee().compareTo(BigDecimal.ZERO) != 0 ? ieinvoices1.getInsuranceFee() : ieinvoices1.getEstimInsurFee();

        HashMap<String, Object> res = MapUtil.newHashMap();
        res.put("shippFee", shippFee);
        res.put("EstimInsurFee", EstimInsurFee);
        return res;
    }

    @Override
    public Map<String, Object> getFpinfo(String invoiceNo) {
        HashMap<String, Object> ret = MapUtil.newHashMap();

        //用InvoiceNo查询发票号
        LambdaQueryWrapper<VIeInvoices> law = Wrappers.lambdaQuery(VIeInvoices.class);
        law.eq(VIeInvoices::getInvoiceNo, invoiceNo);
        VIeInvoices invo = Db.getOne(law);
        CommTools.clearStrBlankone(invo);
        //计算换汇成本的汇率
        Double usdrate = Convert.toDouble(invo.getExchRate());
        //用出口单证的合作方employeeid查询对应的单证员id和结算员id
        LambdaQueryWrapper<VEmp> lawEmp = Wrappers.lambdaQuery(VEmp.class);
        lawEmp.eq(VEmp::getEmployeeid, invo.getEmployeeId());
        VEmp Employee = Db.getOne(lawEmp);
        CommTools.clearStrBlankone(Employee);


        //查询 ie_Invoices1
        LambdaQueryWrapper<IeInvoices1> law1 = Wrappers.lambdaQuery(IeInvoices1.class);
        law1.eq(IeInvoices1::getInvoiceNo, invoiceNo);
        IeInvoices1 ieinvoices1 = Db.getOne(law1);
        CommTools.clearStrBlankone(ieinvoices1);

        //查询 IE_protocolLoc
        LambdaQueryWrapper<IeProtocolloc> lawIeProtocolloc = Wrappers.lambdaQuery(IeProtocolloc.class);
        lawIeProtocolloc.eq(IeProtocolloc::getConamejc, invo.getConamejc())
            .eq(IeProtocolloc::getEmployeeID, invo.getEmployeeId())
            .le(IeProtocolloc::getBegindate, ieinvoices1.getExportDate())
            .ge(IeProtocolloc::getEnddate, ieinvoices1.getExportDate());
        IeProtocolloc ieProtocollocone = Db.getOne(lawIeProtocolloc);
        if (ObjectUtil.isEmpty(ieProtocollocone)) {
            ieProtocollocone = new IeProtocolloc();
        } else {
            CommTools.clearStrBlankone(ieProtocollocone);
        }


        // 获取FOB报关金额
        BigDecimal totalpricebg = this.getTotalpricebg(invo, ieinvoices1);

        //获取贸易国中文
        LambdaQueryWrapper<PubCountryx> pubCountryxLambdaQueryWrapper = Wrappers.lambdaQuery(PubCountryx.class);
        pubCountryxLambdaQueryWrapper.eq(PubCountryx::getCountrynameE, invo.getDiscComm());
        PubCountryx pubCountryx = Db.getOne(pubCountryxLambdaQueryWrapper);
        CommTools.clearStrBlankone(pubCountryx);
        String disccommc = pubCountryx.getCountryName();

//        invo.setTotalPriceA(Convert.toDouble(totalpricebg));
        //获取汇率
        HashMap<String, Object> huilv = commFuncMapper.getExchangeRate("USD", invo.getCurrencyCode(), DateUtil.format(ieinvoices1.getExportDate(), "yyyy-MM-dd"), 0);
        if (ObjectUtil.isEmpty(huilv) || ObjectUtil.isEmpty(huilv.get("exchrate"))){
            throw new ServiceException("获取汇率失败");
        }
        invo.setInvoiceDate(ieinvoices1.getExportDate());
        invo.setExchRate(Convert.toBigDecimal(huilv.get("exchrate")).stripTrailingZeros());
        //开票金额
        HashMap<String, Object> HashMap = MapUtil.newHashMap();
        HashMap.put("InvoiceNo", invoiceNo);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(999);
        pageQuery.setPageNum(1);
        HashMap<String, Object> kaipiaolist = this.kaipiaolist(HashMap, pageQuery);

        TableDataInfo<LinkedHashMap<String, Object>> feiyong = this.feiyong(HashMap, pageQuery);
        List<LinkedHashMap<String, Object>> feiyonrows = feiyong.getRows();
        //付款金额合计
        final Double[] fkhj = {0.00};
        CollUtil.map(feiyonrows, feiyongrow -> {
            fkhj[0] += Convert.toDouble(feiyongrow.get("DueSum"));
            return feiyongrow;
        }, false);


//        其他费用
        HashMap<String, Object> qitafeiyongDetails = this.getQitafeiyongDetails(invoiceNo);
        //将qitafeiyongDetails 合并到ret中
        ret.putAll(qitafeiyongDetails);

        //获取退税状态和已退税金额
        HashMap<String, Object> tuishui = this.getTuisui(invo.getInvoiceNo(),ieinvoices1.getRefranceNo(),Convert.toBigDecimal(kaipiaolist.get("tsje")));

//        ret.put("feiyong19", 0.00);
//        Double tsje = Convert.toDouble(kaipiaolist.get("tsje"));
//        Double feiyong12 = NumberUtil.mul(tsje,Double.valueOf(3 * 5.36 / 1000));
        ret.put("feiyong12", 0.00);
        ret.put("feiyong13", 0.00);
        ret.put("feiyong15", 0.00);
        ret.put("feiyong17", 0.00);
        ret.put("feiyong19", 0.00);


        //我方收入
//        Double[] feiyong20arr = {fkhj[0]};
//        MapUtil.map(ret, (key, value) -> {
//            feiyong20arr[0] = NumberUtil.sub(feiyong20arr[0], Convert.toDouble(value));
//            return value;
//        });

        ret.put("fkhj", fkhj[0]);

//        ret.put("feiyong20",feiyong20arr[0]);

        ret.put("kpje", kaipiaolist.get("kpje"));
        ret.put("tsje", kaipiaolist.get("tsje"));
        ret.put("tuishui", tuishui);
        ret.put("usdrate", usdrate);

        ret.put("invo", invo);
        ret.put("disccommc", disccommc);

        ret.put("Employee", Employee);
        ret.put("ieinvoices1", ieinvoices1);
        ret.put("ieProtocollocone", ieProtocollocone);
//        ret.put("qitafeiyonghj", qitafeiyonghj[0]);
        ret.put("totalpricebg", totalpricebg.stripTrailingZeros());


        Map<String, Object> baoyyunfee = this.getBaoyyunfee(ieinvoices1);
        ret.put("shippFee", baoyyunfee.get("shippFee"));
        ret.put("EstimInsurFee", baoyyunfee.get("EstimInsurFee"));

        return ret;
    }


    /**
     * 获取其他费用
     */
    public HashMap<String, Object> getQitafeiyongDetails(String invoiceNo) {
        HashMap<String, Object> ret = MapUtil.newHashMap();
        List<LinkedHashMap<String, Object>> qitafeiyong = baseMapper.qitafeiyong(invoiceNo);
        CommTools.clearStrBlank(qitafeiyong);
        // 发票项下所有费用
        Double[] qitafeiyonghj = {0.00};
        CollUtil.map(qitafeiyong, qitafeiyongrow -> {
            qitafeiyonghj[0] = NumberUtil.add(qitafeiyonghj[0], Convert.toDouble(qitafeiyongrow.get("payitemsum")));
            String payitem = Convert.toStr(qitafeiyongrow.get("payitem"));
            switch (payitem) {
                case "海运费":
                    ret.put("feiyong1", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    ret.put("otherdecimal2", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsumNoex")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsumNoex")), 2));
                    break;
                case "内陆运费":
                    ret.put("feiyong2", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "保险费":
                    ret.put("feiyong3", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "银行费":
                    ret.put("feiyong4", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "邮寄费":
                    ret.put("feiyong5", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "L/C通知费":
                    ret.put("feiyong6", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "FORM A OR C.O.":
                    ret.put("feiyong7", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "商检费":
                    ret.put("feiyong8", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;

                case "现金交入":
                    ret.put("feiyong9", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "现金取出":
                    ret.put("feiyong10", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "费用":
                    ret.put("feiyong11", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "邮电费":
                    ret.put("feiyong14", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "客户佣金":
                    ret.put("feiyong16", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
                case "包干费":
                    ret.put("feiyong18", ObjectUtil.isEmpty(qitafeiyongrow.get("payitemsum")) ? 0 : NumberUtil.round(Convert.toDouble(qitafeiyongrow.get("payitemsum")), 2));
                    break;
            }
            return qitafeiyongrow;
        }, false);

        ret.put("qitafeiyonghj", qitafeiyonghj[0]);
        return ret;

    }

    @Autowired
    private IeJiesuanSCacheMapper ieJiesuanSCacheMapper;

    /**
     * 检查当前租户下用户ID是否存在
     * @param EmployeeId
     */
    private void checkTenantVemp(Integer EmployeeId){
        //检查当前租户下用户ID是否存在
        VEmpService vEmpService = SpringUtils.getBean(VEmpService.class);
        Boolean checkTenantVemp = vEmpService.checkTenantVemp(EmployeeId);
        if(!checkTenantVemp){
            throw new ServiceException("用户ID不存在");
        }
    }

    /**
     * 获取新往来账列表
     *
     * @param EmployeeId
     * @param pageQuery
     * @param isall
     * @return
     */
    @Override
    public TableDataInfo<HashMap<String, Object>> getxinwlz(Integer EmployeeId, PageQuery pageQuery, Integer isall) {

//        List<jsSlzNewVo> resv = ieJiesuanSCacheMapper.spIeWtfWlzNew(EmployeeId);
        this.checkTenantVemp(EmployeeId);

        pageQuery.setOrderByColumn("wldate,wlno,wlname,invoiceno");
        pageQuery.setIsAsc("asc");
        Page<HashMap<String, Object>> resv = new Page<>();
        //如果前端页码传入-1，则返回最后一页数据
        if (pageQuery.getPageNum() == -1) {
            int total = 0;
            //判断总记录
            if(isall == 1){
                total = ieJiesuanSCacheMapper.getxinwlzAllTotal(EmployeeId);
            }else{
                total = ieJiesuanSCacheMapper.getxinwlzTotal(EmployeeId);
            }

            //计算最后一页的页码
            int lastPage = total % pageQuery.getPageSize() == 0 ? total / pageQuery.getPageSize() : total / pageQuery.getPageSize() + 1;
            pageQuery.setPageNum(lastPage);
        }


        if(isall == 1){
            resv = ieJiesuanSCacheMapper.getxinwlzAll(EmployeeId,pageQuery.build());
        }else{
            resv = ieJiesuanSCacheMapper.getxinwlz(EmployeeId,pageQuery.build());
        }
        if (ObjectUtil.isEmpty(resv) || ObjectUtil.isEmpty(resv.getRecords())){
            return TableDataInfo.build();
        }
        CommTools.clearStrBlank(resv.getRecords());

        HashMap<String, Object> sumData = this.getxinwlzTotalData(EmployeeId,isall);

        IeConsignJzdetail ieConsignJzdetailone =(IeConsignJzdetail) sumData.get("ieConsignJzdetailone");
        String wldate = Convert.toStr(resv.getRecords().get(0).get("wldate"));
        PageQuery pageQuery1 = new PageQuery();
        pageQuery1.setPageNum(1);
        Integer page1Num = pageQuery.getPageNum() < 2 ? 0 : pageQuery.getPageNum() - 1;
        pageQuery1.setPageSize(page1Num * pageQuery.getPageSize());
        pageQuery1.setOrderByColumn("wldate,wlno,wlname,invoiceno");
        pageQuery1.setIsAsc("asc");
        List<HashMap<String, Object>> xinwlzSum = new ArrayList<>();
        //统计xinwlzSum中sramountrmb字段的累计值
        Double sramountrmbSum = 0.0;
        Double zcamountrmbSum = 0.0;
        if (page1Num >= 1){
//            大于第一页的需要将前面的值累加，作为后面的计算初始值
            //1.获取累计值
            if(isall == 1){
                xinwlzSum = ieJiesuanSCacheMapper.getxinwlzSumAll(EmployeeId,pageQuery1.build());
            }else{
                xinwlzSum = ieJiesuanSCacheMapper.getxinwlzSum(EmployeeId,pageQuery1.build());
            }

            for (int i = 0; i < xinwlzSum.size(); i++) {
                sramountrmbSum += Convert.toDouble(xinwlzSum.get(i).get("sramountrmb"),0.0);
                zcamountrmbSum += Convert.toDouble(xinwlzSum.get(i).get("zcamountrmb"),0.0);
            }

        }


//        2. 获取全局变量：
        Double oriamount = 0.0;
        if (ObjectUtil.isNotEmpty(xinwlzSum)){
            oriamount = JSONUtil.parseObj(xinwlzSum.get(0)).getDouble("oriamount",0.0); // 来自第一条记录的oriamount字段
        }else{
            oriamount = JSONUtil.parseObj(resv.getRecords().get(0)).getDouble("oriamount",0.0); // 来自第一条记录的oriamount字段
        }

        Double c_zyejz = Convert.toDouble(sumData.get("ldc_zyeamount"),0.0); // 来自getxinwlzTotal方法计算的c_zyejz
        Integer sum_flagjz = Convert.toInt(sumData.get("sum_flagjz"),0); // 来自getxinwlzTotal方法计算的sum_flagjz

        if(ObjectUtil.isNotEmpty(ieConsignJzdetailone)){
            sum_flagjz = 1;
        }

// 遍历结果集处理每一行
        for (HashMap<String, Object> row : resv.getRecords()) {
            // 计算累计值（包含当前行）
            sramountrmbSum += Convert.toDouble(row.get("sramountrmb"),0.0);
            zcamountrmbSum += Convert.toDouble(row.get("zcamountrmb"),0.0);

            // 计算当前行余额
            double currentBalance;
            if (sum_flagjz == 0) {
                currentBalance = oriamount + sramountrmbSum - zcamountrmbSum;
            } else {
                currentBalance = c_zyejz + oriamount + sramountrmbSum - zcamountrmbSum;
            }

            // 将计算结果保留两位小数
            row.put("yue", NumberUtil.round(currentBalance, 2));
            row.put("sramountrmbSum", NumberUtil.round(sramountrmbSum, 2));
            row.put("zcamountrmbSum", NumberUtil.round(zcamountrmbSum, 2));


        }


        return TableDataInfo.build(resv);
    }


    /**
     * 新往来账初始化接口， 打开页面的时候需要请求一次这个接口
     * @param employeeId
     * @return
     */
    @Override
    public Boolean initxinwlz(Integer employeeId,String type) {
        baseMapper.initxinwlz(employeeId,type);
        return true;
    }

    @Autowired
    private XinwlzJiesuanMapper xinwlzJiesuanMapper;

    /**
     * 获取统计数据
     *
     * @param employeeId
     * @param isall
     * @return
     */
    private HashMap<String, Object> getxinwlzTotalData(Integer employeeId, Integer isall) {
        HashMap<String, Object> res = MapUtil.newHashMap();

        String filed = " SUM(COALESCE(jzzyeamount, 0)) AS c_zyejz,SUM(COALESCE(jzhkyeamount, 0)) AS c_hkjz," +
            "SUM(COALESCE(jzlramount,0)) AS c_lrjz,SUM(COALESCE(sramountrmb,0)) AS sum_sr," +
            "SUM(COALESCE(zcamountrmb,0)) AS sum_zc,SUM(COALESCE(lryeamount,0)) AS sum_lrye,SUM(COALESCE(flagjz,0)) as sum_flagjz";
        LambdaQueryWrapper<XinwlzJiesuan> xlqw = Wrappers.lambdaQuery(XinwlzJiesuan.class);
        xlqw.eq(XinwlzJiesuan::getEmployeeid,employeeId);
        HashMap<String, Double> sumData = MapUtil.newHashMap();
        if(isall == 1){
            sumData = baseMapper.getSumDataAll(filed,xlqw);
        }else{
            sumData = baseMapper.getSumData(filed,xlqw);
        }
        if (ObjectUtil.isNotEmpty(sumData)){
            filed = "SUM(COALESCE(zcamountrmb, 0)) AS c_lrzc";
            xlqw.ne(XinwlzJiesuan::getWlconame,"货款").eq(XinwlzJiesuan::getPaytype,"0");
            HashMap<String, Double> sumData2 = MapUtil.newHashMap();
            if(isall == 1){
                sumData2 = baseMapper.getSumDataAll(filed,xlqw);
            }else{
                sumData2 = baseMapper.getSumData(filed,xlqw);
            }
            baseMapper.getSumData(filed,xlqw);
            //合并两个Map
            if(ObjectUtil.isNotEmpty(sumData2)){
                sumData.putAll(sumData2);
            }
            res.putAll(sumData);
        }





        //查询IE_protocolLoc获取 yeamount数据
        /**
         * Select yeamount into :ld_yeamount
         * From IE_protocolLoc
         * Where employeeid = :ll_employeeid
         * And begindate = (select min(begindate)
         *     From IE_protocolLoc
         *     Where employeeid = :ll_employeeid);
         */

        LambdaQueryWrapper<IeProtocolloc> law1 = Wrappers.lambdaQuery(IeProtocolloc.class);
        law1.eq(IeProtocolloc::getEmployeeID, employeeId);
        law1.apply("begindate = (select min(begindate) From IE_protocolLoc Where employeeid = {0})",employeeId);
        IeProtocolloc ieProtocollocone = Db.getOne(law1,false);
        Double ld_yeamount = ObjectUtil.isEmpty(ieProtocollocone) ? 0.0 : Convert.toDouble(ieProtocollocone.getYeamount(),0.0);


        /**
         * 从结转表中获取数据
         * Select totalyeamount,lryeamount,payyeamount
         * Into :ldc_zyeamount,:ldc_lryeamount,:ldc_hkyeamount
         * From ie_consign_jzdetail
         * where employeeid = :ll_employeeid
         * And sid = (Select max(sid) From ie_consign_jzdetail Where employeeid = :ll_employeeid);
         */
        IeConsignJzdetail ieConsignJzdetailone = null;
        if(isall == 0){
            LambdaQueryWrapper<IeConsignJzdetail> law2 = Wrappers.lambdaQuery(IeConsignJzdetail.class);
            law2.eq(IeConsignJzdetail::getEmployeeid, employeeId);
            law2.apply("sid = (Select max(sid) From ie_consign_jzdetail Where employeeid = {0})",employeeId);
            ieConsignJzdetailone = Db.getOne(law2,false);
        }

        //结转总余额
        Double ldc_zyeamount = ObjectUtil.isEmpty(ieConsignJzdetailone) ? 0.0 : Convert.toDouble(ieConsignJzdetailone.getTotalyeamount(),0.0);
        //结转利润余额
        Double ldc_lryeamount = ObjectUtil.isEmpty(ieConsignJzdetailone) ? 0.0 : Convert.toDouble(ieConsignJzdetailone.getLryeamount(),0.0);
        //结转货款余额
        Double ldc_hkyeamount = ObjectUtil.isEmpty(ieConsignJzdetailone) ? 0.0 : Convert.toDouble(ieConsignJzdetailone.getPayyeamount(),0.0);

        if (ObjectUtil.isNotEmpty(ieConsignJzdetailone)){
            ldc_zyeamount -= ld_yeamount;
            ldc_lryeamount -= ld_yeamount;
        }


        res.put("ld_yeamount", ld_yeamount);
        res.put("ldc_zyeamount", ldc_zyeamount);
        res.put("ldc_lryeamount", ldc_lryeamount);
        res.put("ldc_hkyeamount", ldc_hkyeamount);
        res.put("ieConsignJzdetailone", ieConsignJzdetailone);



        return res;
    }

    /**
     * 获取统计信息
     *
     * @param employeeId
     * @param isall
     * @return
     */
    @Override
    public HashMap<String, Object> getxinwlzTotal(Integer employeeId, Integer isall) {

        this.checkTenantVemp(employeeId);

        /**
         * c_zyejz                        sum( if(COALESCE(  jzzyeamount ),0, jzzyeamount ) for all)
         * c_hkjz                        sum( if(COALESCE(   jzhkyeamount ),0,   jzhkyeamount ) for all)
         * c_lrjz                        sum( if(COALESCE(   jzlramount ),0,  jzlramount ) for all)
         * sum_sr            收入合计    sum(sramountrmb for all)
         * sum_zc            支出合计    sum(zcamountrmb for all)
         */
        HashMap<String, Object> sumData = this.getxinwlzTotalData(employeeId, isall);
        IeConsignJzdetail ieConsignJzdetailone =(IeConsignJzdetail) sumData.get("ieConsignJzdetailone");

        Double c_zyejz = Convert.toDouble(sumData.get("c_zyejz"),0.0); //jzzyeamount合计
        Double c_hkjz = Convert.toDouble(sumData.get("c_hkjz"),0.0);  //jzhkyeamount合计
        Double c_lrjz = Convert.toDouble(sumData.get("c_lrjz"),0.0);  //jzlramount合计
        Double sum_sr = Convert.toDouble(sumData.get("sum_sr"),0.0); // 收入合计
        Double sum_zc = Convert.toDouble(sumData.get("sum_zc"),0.0); //支出合计
        Double sum_lrye = Convert.toDouble(sumData.get("sum_lrye"),0.0); // 结转总余额
        Double c_lrzc = Convert.toDouble(sumData.get("c_lrzc"),0.0);  // 利润支出合计
        Integer sum_flagjz = Convert.toInt(sumData.get("sum_flagjz"),0); //结转总余额的判断条件

        Double ldc_lryeamount = Convert.toDouble(sumData.get("ldc_lryeamount")); //结转的利润余额
        Double ldc_hkyeamount = Convert.toDouble(sumData.get("ldc_hkyeamount")); //结转的货款余额

        if (ObjectUtil.isNotEmpty(ieConsignJzdetailone)){
            sum_flagjz = 1;
            c_zyejz = Convert.toDouble(sumData.get("ldc_zyeamount"));
        }


        QueryWrapper<XinwlzJiesuan> xlqwtop1 = Wrappers.query(XinwlzJiesuan.class);
        xlqwtop1.eq("employeeid", employeeId);
        xlqwtop1.select("TOP 1 *");
        //获取第一条数据
        XinwlzJiesuan xinwlzJiesuan = xinwlzJiesuanMapper.selectOne(xlqwtop1);
        CommTools.clearStrBlankone(xinwlzJiesuan);
        //期初余额 等于查询出来的第一条数据
        Double oriamount  = ObjectUtil.isEmpty(xinwlzJiesuan) || ObjectUtil.isEmpty(xinwlzJiesuan.getOriamount()) ? 0.0: Convert.toDouble(xinwlzJiesuan.getOriamount());


        QueryWrapper<IeFinancManagements> query1 = Wrappers.query(IeFinancManagements.class);
        query1.eq("employeeid", employeeId);
        query1.in("auditstatus", CollUtil.newArrayList("Y","Y1","Y2"));
        query1.apply("COALESCE(paystatus,'') <> '2' AND COALESCE(enddate::date - CURRENT_DATE, 0) <= 5");
        query1.select("sum(COALESCE(amount1,0) - COALESCE(payamount,0)) as sumval");
        Map<String, Object> map = Db.getMap(query1);
        //到期金额
        Double daoqiamount = ObjectUtil.isNotEmpty(map) ? Convert.toDouble(map.get("sumval"),0.0) : 0.0;


//        QueryWrapper<IeFinancManagements> query2 = Wrappers.query(IeFinancManagements.class);
//        query2.eq("employeeid", employeeId);
//        query2.in("auditstatus", CollUtil.newArrayList("Y","Y1","Y2"));
//        query2.select("sum(COALESCE(amount1,0) - COALESCE(payamount,0)) as sumval");
//        Map<String, Object> map2 = Db.getMap(query2);
        //融资金额
        Double rongziamount = ObjectUtil.isNotEmpty(map) ? Convert.toDouble(map.get("sumval"),0.0) : 0.0;
        //总金额    = if(isnull( oriamount ),0, oriamount )+if(isnull( c_zyejz ),0, c_zyejz )+ if(isnull( sum_sr ),0, sum_sr )- if(isnull( sum_zc ),0, sum_zc )
        BigDecimal c_zye = NumberUtil.round(oriamount + c_zyejz + sum_sr - sum_zc, 2);
        //利润余额 = sum(if(isnull( lryeamount ),0, lryeamount ) for all)+if(isnull( oriamount ),0, oriamount )+ if(isnull( c_lrjz ),0, c_lrjz )- if(isnull(c_lrzc),0,c_lrzc)
        BigDecimal c_lrye = NumberUtil.round( (sum_flagjz == 1? ldc_lryeamount : 0) + sum_lrye + oriamount + c_lrjz - c_lrzc, 2);
        //货款余额 =  round(if(isnull(  c_zye ),0,  c_zye ) - if(isnull( c_lrye ),0, c_lrye ),2)
        BigDecimal c_hkye = NumberUtil.round(c_zye.subtract(c_lrye), 2);


        //结转总余额 = if(sum(flagjz for all) = 1, if(isnull( oriamount ),0, oriamount )+if(isnull( c_zyejz ),0, c_zyejz ) ,0)
        BigDecimal compute_5 = NumberUtil.round(sum_flagjz == 1 ? oriamount + c_zyejz : 0, 2);
        //将上面的Double 和 BigDecimal 类型的变量都保存到一个HashMap<String, Object>对象中


        HashMap<String, Object> result = new HashMap<>();

        // 将Double类型的变量添加到HashMap中
        result.put("c_zyejz", c_zyejz);//jzzyeamount合计
        result.put("c_hkjz", c_hkjz);//jzhkyeamount合计
        result.put("c_lrjz", c_lrjz);//jzlramount合计
        result.put("sum_sr", sum_sr);// 收入合计
        result.put("sum_zc", sum_zc);//支出合计
        result.put("sum_lrye", sum_lrye);// 结转总余额
        result.put("c_lrzc", c_lrzc);// 利润支出合计
        result.put("sum_flagjz", sum_flagjz); //结转总余额的判断条件
        result.put("oriamount", oriamount); //期初余额
        result.put("daoqiamount", daoqiamount); //到期金额
        result.put("rongziamount", rongziamount); //融资金额

        // 将BigDecimal类型的变量添加到HashMap中
        result.put("c_zye", Convert.toDouble(c_zye,0.0)); //总金额
        result.put("c_lrye", Convert.toDouble(c_lrye)); //利润余额
        result.put("c_hkye", Convert.toDouble(c_hkye)); //货款余额
        result.put("compute_5", Convert.toDouble(compute_5)); //结转总余额
        result.put("ld_yeamount", Convert.toDouble(sumData.get("ld_yeamount")));
        result.put("ieConsignJzdetailLast", ieConsignJzdetailone);

        return result;
    }

    @Override
    public HashMap<String, Object> xinwlzexport(Integer employeeId, Integer isall) {


        this.checkTenantVemp(employeeId);

        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(9999999);
        TableDataInfo<HashMap<String, Object>> getxinwlz = this.getxinwlz(employeeId, pageQuery, isall);
        if  (getxinwlz.getRows().isEmpty()) {
            throw new ServiceException("导出内容为空");
        }
        List<XinwlzExcelVo> xinwlzExcelVos = BeanUtil.copyToList(getxinwlz.getRows(), XinwlzExcelVo.class);

        HashMap<String, Object> sumData = this.getxinwlzTotal(employeeId, isall);


        //查询employee相关信息
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, employeeId);
        VEmp emp = Db.getOne(vEmpLambdaQueryWrapper);

        //表头数据
        LinkedHashMap<String, String> header1 = new LinkedHashMap<>();
        header1.put("a1", "");
        header1.put("Employeeno", emp.getEmployeeno());
        header1.put("Employeename", emp.getEmployeename());
        header1.put("zyetitle", "总余额");
        header1.put("zye", NumberUtil.decimalFormat("#,###.00",sumData.get("c_zye")));

        LinkedHashMap<String, String> header2 = new LinkedHashMap<>();
        header2.put("a1", "");

        LinkedHashMap<String, String> header3 = new LinkedHashMap<>();
        header3.put("a1", "");
        header3.put("oriamounttitle", "期初额");
        String oriamount = Convert.toDouble(sumData.get("oriamount"),0.0) == 0.0 ? "0" : NumberUtil.decimalFormat("#,###.00",sumData.get("oriamount"));
        header3.put("oriamount", oriamount);
        header3.put("c_lryetitle", "利润余额");
        header3.put("c_lrye", NumberUtil.decimalFormat("#,###.00",sumData.get("c_lrye")));
        header3.put("c_hkyetitle", "货款余额");
        header3.put("c_hkye", NumberUtil.decimalFormat("#,###.00",sumData.get("c_hkye")));

        LinkedHashMap<String, String> header4 = new LinkedHashMap<>();
        if (isall != 1){
            header4.put("a1", "");
            header4.put("compute_5title", "结转总余额");
            header4.put("compute_5", NumberUtil.decimalFormat("#,###.00",sumData.get("compute_5")));
        }


        ArrayList<LinkedHashMap<String, String>> headerList = CollUtil.newArrayList(header1,header2,header3,header4);


        //表尾统计
        XinwlzExcelVo footer = new XinwlzExcelVo();
        footer.setWlconame(StrUtil.format("共{}条记录",getxinwlz.getTotal()));
        footer.setInvoiceno(NumberUtil.decimalFormat("#,###.00",sumData.get("sum_lrye")));
        footer.setSrcurrencycode("利润支出");
        footer.setSramountc(NumberUtil.decimalFormat("#,###.00",sumData.get("c_lrzc")));
        footer.setSrexchangerate("合计");
        footer.setSramountrmbc(NumberUtil.decimalFormat("#,###.00",sumData.get("sum_sr")));
        footer.setZcamountrmbc(NumberUtil.decimalFormat("#,###.00",sumData.get("sum_zc")));
        xinwlzExcelVos.add(footer);

        HashMap<String, Object> res = MapUtil.newHashMap();
        res.put("xinwlzExcelVos", xinwlzExcelVos);
        res.put("header", headerList);

        return res;
    }




    @Override
    public Map<String, Object> getfpwlz(Integer EmployeeId) {
        List<jsFpwlzVo> resv = ieJiesuanSCacheMapper.spIeInvoiceWlz(EmployeeId);
        CommTools.clearStrBlank(resv);

        List<LinkedHashMap<String, Object>> res = resv.stream()
            .map(vo -> {
                // 将 VO 转换为 Map，并指定为 LinkedHashMap
                return new LinkedHashMap<>(BeanUtil.beanToMap(vo));
            })
            .collect(Collectors.toList());


        return this.createWlz(res, EmployeeId);
    }

    /**
     * 保存检查第九点
     * 9.分组合计每个开票单位的开票金额，分组合计每个付款记录的付款金额，如果相同的单位，但是开票金额和付款金额不相等，则提示’
     * 请注意，同一个单位开票金额和付款金额不一致!’，程序可以继续保存
     * @param map
     * @return
     */
    private List<HashMap<String, Object>> bfsavenine(JSONObject map){
        List<HashMap<String, Object>> arr = CollUtil.newArrayList();
        JSONObject ieJiesuanS = map.getJSONObject("IeJiesuanS");
        JSONArray IeJeansPayALL = map.getJSONObject("IeJesuanPay").getJSONArray("allRecords");
        List<LinkedHashMap<String, Object>> kaipiaolist = baseMapper.kaipiaolist(ieJiesuanS.getStr("invoiceno"));
        CommTools.clearStrBlank(kaipiaolist);
        boolean isPayAllEmpty = CollUtil.isEmpty(IeJeansPayALL);
        boolean isKaiPiaoEmpty = CollUtil.isEmpty(kaipiaolist);
        //9.分组合计每个开票单位的开票金额，分组合计每个付款记录的付款金额，如果相同的单位，但是开票金额和付款金额不相等，则提示’ 请注意，同一个单位开票金额和付款金额不一致!’，程序可以继续保存
        if(!isPayAllEmpty && !isKaiPiaoEmpty){
            //根据companyno对IeJeansPayALL中的payybamount分组求和,
            Map<String, Double> groupByCompanyno = IeJeansPayALL.stream()
                .collect(Collectors.groupingBy(item -> JSONUtil.parseObj(item).getStr("companyno"),
                    Collectors.summingDouble(item -> {return Convert.toDouble(NumberUtil.round(JSONUtil.parseObj(item).getDouble("payybamount"),2));})));
            //根据vendorno对kaipiaolist中的noteamount分组求和
            Map<String, Double> groupByKpVendorno = kaipiaolist.stream()
                .collect(Collectors.groupingBy(item -> JSONUtil.parseObj(item).getStr("vendorno"),
                    Collectors.summingDouble(item -> {return Convert.toDouble(NumberUtil.round(JSONUtil.parseObj(item).getDouble("noteamount"),2));} )));
            //对比groupByCompanyno和groupByKpVendorno中相同key中的值是否相等
            // 使用Hutool工具优化对比逻辑
            boolean mismatchFound = false;
            // 获取两个Map的键集合
            Set<String> kpKeys = groupByKpVendorno.keySet();
            Set<String> payKeys = groupByCompanyno.keySet();

            // 检查是否存在不匹配的键值对
            for (Map.Entry<String, Double> entry : groupByKpVendorno.entrySet()) {
                String key = entry.getKey();
                Double kpAmount = entry.getValue();
                Double payAmount = groupByCompanyno.get(key);

                if (payAmount == null) {
                    mismatchFound = true;
                    break;
                }
                // 使用Hutool的NumberUtil比较数值
                if (!NumberUtil.equals(kpAmount, payAmount)) {
                    mismatchFound = true;
                    break;
                }
            }

            // 检查是否存在付款单位独有的键
            if (!mismatchFound) {
                for (String key : payKeys) {
                    if (!kpKeys.contains(key)) {
                        mismatchFound = true;
                        break;
                    }
                }
            }

            if (mismatchFound) {
                HashMap<String, Object> empmsg = MapUtil.newHashMap();
                empmsg.put("title", "开票金额和付款金额");
                empmsg.put("msg", "请注意，同一个单位开票金额和付款金额不一致!");
                arr.add(empmsg);
            }

        }else if((isPayAllEmpty && !isKaiPiaoEmpty) || (!isPayAllEmpty && isKaiPiaoEmpty)){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "开票金额和付款金额");
            empmsg.put("msg", "请注意，同一个单位开票金额和付款金额不一致!");
            arr.add(empmsg);

        }
        return arr;
    }

    /**
     * 保存前的检查
     */
    @Override
    public List<HashMap<String, Object>> checkBfSave(JSONObject map) {
        List<HashMap<String, Object>> arr = CollUtil.newArrayList();
        JSONObject ieJiesuanS = map.getJSONObject("IeJiesuanS");
        //1.校验委托方(业务员)是否资料齐全，通过Select isnull(absencedayacc,0) Into :ll_count From HR_EmployeeX Where employeeid = :ll_employeeid，absencedayacc标志为0，
        // 提示‘所选委托方未完成签约，不可垫付退税，是否生成结算单?’，如果选是，继续保存，否则回退
        Integer EmployeeId = ieJiesuanS.getInt("EmployeeId");
        if (ObjectUtil.isNotEmpty(EmployeeId)) {
            //用Db的方式查询
            LambdaQueryWrapper<HrEmployeex> emplqw = Wrappers.lambdaQuery(HrEmployeex.class);
            emplqw.eq(HrEmployeex::getEmployeeid, EmployeeId);
            HrEmployeex one = Db.getOne(emplqw);
            if (ObjectUtil.isNotEmpty(one) && ObjectUtil.equal(one.getAbsencedayacc(),0)) {
                HashMap<String, Object> empmsg = MapUtil.newHashMap();
                empmsg.put("title", "校验委托方(业务员)是否资料齐全");
                empmsg.put("msg", "所选委托方未完成签约，不可垫付退税");
                arr.add(empmsg);
            }
        }else{
           throw new ServiceException("委托方id不能为空");
        }
        //3.If jstype=R(手续费率(报关RMB))时，提示’ 本单结算方式为手续费率(RMB),请注意结算金额是否输入的是RMB’，只是提示，程序可以继续保存
        if (ObjectUtil.equal(ieJiesuanS.getStr("jstype"), "R")) {
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "结算方式");
            empmsg.put("msg", "本单结算方式为手续费率(RMB),请注意结算金额是否输入的是RMB");
            arr.add(empmsg);
        }
        //5.If 换汇成本(hhrate) < 5.0 或者>7.1,提示’ 出口结算单换汇成本异常，请注意’，程序可以继续保存
        if (ObjectUtil.isNotEmpty(ieJiesuanS.getDouble("huanhuicb"))) {
            Double huanhuicb = ieJiesuanS.getDouble("huanhuicb");
            if (huanhuicb < 5.0 || huanhuicb > 7.1) {
                HashMap<String, Object> empmsg = MapUtil.newHashMap();
                empmsg.put("title", "换汇成本");
                empmsg.put("msg", "出口结算单换汇成本异常，请注意");
                arr.add(empmsg);
            }
        }

        List<LinkedHashMap<String, Object>> kaipiaolist = baseMapper.kaipiaolist(ieJiesuanS.getStr("invoiceno"));
        CommTools.clearStrBlank(kaipiaolist);
        //逾期检查
        if(this.checkyuqi(map,kaipiaolist) && ObjectUtil.equals(ieJiesuanS.getStr("othervarchar1"),"Y")){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "逾期判断");
            empmsg.put("msg", "所选结算单有逾期，而且还需要计算退税！请注意");
            arr.add(empmsg);
        }

        //7.If 开票明细单位(根据poinvoiceno找到ie_poinvoices表中的vendorno字段)，判断字符串是否包含在所有付款明细单位串里(循环拼接所有付款记录的单位编码)，如果没有，则提示’ 请注意，开票单位和付款单位不一致!’，程序可以继续保存
        //循环拼接所有付款记录的单位编码
        List<String> vendornos = CollUtil.getFieldValues(kaipiaolist, "vendorno",String.class);
        CommTools.clearStrBlank(vendornos);
        JSONArray IeJeansPayALL = map.getJSONObject("IeJesuanPay").getJSONArray("allRecords");
        List<String> companynos = CollUtil.getFieldValues(IeJeansPayALL, "companyno",String.class);
        //判断vendornos 和 companynos 两个数组是否相同
        if(!CollUtil.containsAll(vendornos,companynos)){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "付款明细单位检查");
            empmsg.put("msg", "请注意，付款单位和开票单位不一致!");
            arr.add(empmsg);
        }
        if(!CollUtil.containsAll(companynos,vendornos)){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "开票单位检查");
            empmsg.put("msg", "请注意，开票单位和付款单位不一致!");
            arr.add(empmsg);
        }

        // 新逻辑

        //9.分组合计每个开票单位的开票金额，分组合计每个付款记录的付款金额，如果相同的单位，但是开票金额和付款金额不相等，则提示’ 请注意，同一个单位开票金额和付款金额不一致!’，程序可以继续保存
        List<HashMap<String, Object>> bfsavenine = this.bfsavenine(map);
        arr.addAll(bfsavenine);

        //10.If 主表的currencycode不等于‘USD’,并且不等于‘$USD’，则提示’ 所选单据的发票币种是'+ls_currencycode+",请确定结算金额!’，程序可以继续保存
        if (!ObjectUtil.equal(ieJiesuanS.getStr("currencycode"),"USD") && !ObjectUtil.equal(ieJiesuanS.getStr("currencycode"),"$USD")){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "所选单据的发票币种");
            empmsg.put("msg", StrUtil.format("所选单据的发票币种是{},请确定结算金额!",ieJiesuanS.getStr("currencycode")));
            arr.add(empmsg);
        }


        JSONArray shouhuilist = map.getJSONObject("IeJesuanSet").getJSONArray("allRecords");

        //12.循环校验shouhuilist，每一条记录的结算金额(RMB)( setrmbamount)不能大于可结算金额(RMB)( c_kjsamount)，提示’ 收汇信息，结算金额(RMB)大于可结算金额(RMB)，请重新输入。’,程序回退
        for (int i = 0; i < shouhuilist.size(); i++) {
            JSONObject item = shouhuilist.getJSONObject(i);
            Double setrmbamount = item.getDouble("setrmbamount");
            Double c_kjsamount = item.getDouble("kjs");
            if (ObjectUtil.isNotEmpty(setrmbamount) && ObjectUtil.isNotEmpty(c_kjsamount) && setrmbamount > c_kjsamount) {
                throw new ServiceException("收汇信息，结算金额(RMB)大于可结算金额(RMB)，请重新输入。");
            }
        }
        //13.循环校验IeJeansPayALL，每一条记录的结算金额(RMB)( payrmbamount)不能大于可结算金额(RMB)( c_kjsamount)，提示’ 第'+string(i)+'行付款信息，结算金额(RMB)大于可结算金额(RMB)，请处理!’，程序回退
        for (int i = 0; i < IeJeansPayALL.size(); i++) {
            JSONObject item = IeJeansPayALL.getJSONObject(i);
            Double payrmbamount = item.getDouble("payrmbamount");
            Double c_kjsamount = item.getDouble("syje");
            if (ObjectUtil.isNotEmpty(payrmbamount) && ObjectUtil.isNotEmpty(c_kjsamount) && payrmbamount > c_kjsamount) {
                throw new ServiceException(StrUtil.format("第{}行付款信息，结算金额(RMB)大于可结算金额(RMB)，请处理!",i+1));
            }
        }



        ArrayList<HashMap<String, Object>> distinct = CollUtil.distinct(arr);
        return distinct;
    }

    /**
     * 逾期检查
     * @param map
     * @return
     */
    @Override
    public boolean checkyuqi(JSONObject map,List<LinkedHashMap<String, Object>> kaipiaolist) {
        //6.逾期判断规则：收汇日期(收汇记录中settlementdate日期)超过出口日期(主表exportdate日期)180天，，
        // If 未逾期，则othervarchar1 = ‘N’,if 逾期，则othervarchar1=’Y’,并提示’ 所选结算单有逾期，而且还需要计算退税！请注意’,程序可以继续保存，
        //判断map中的收汇日期情况，取出收汇日期，判断是否超过180天，超过则提示，否则继续
        JSONArray shouhuilist = map.getJSONObject("IeJesuanSet").getJSONArray("allRecords");
        JSONObject ieJiesuanS = map.getJSONObject("IeJiesuanS");
        DateTime exportdate = DateUtil.parse(ieJiesuanS.getStr("exportdate"));
        for (int i = 0; i < shouhuilist.size(); i++) {
            JSONObject shouhui = shouhuilist.getJSONObject(i);
            if (ObjectUtil.isNotEmpty(shouhui.getStr("settlementdate"))) {
                DateTime settlementdate = DateUtil.parse(shouhui.getStr("settlementdate"));
                if (DateUtil.between(exportdate,settlementdate , DateUnit.DAY) > 180 && settlementdate.isAfter(exportdate)) {

                    return true;
                }

            }

        }
        if (ObjectUtil.isEmpty(kaipiaolist)) {
            kaipiaolist = baseMapper.kaipiaolist(ieJiesuanS.getStr("invoiceno"));
        }
        DateTime exportdate1 = DateUtil.parse(ieJiesuanS.getStr("exportdate"));
        //采购发票日期(采购发票记录invoicedate日期)超过出口日期(主表exportdate)90天,则逾期
        if (ObjectUtil.isNotEmpty(kaipiaolist)) {
            CommTools.clearStrBlank(kaipiaolist);
            for (int i = 0; i < kaipiaolist.size(); i++) {
                LinkedHashMap<String, Object> linkedHashMap = kaipiaolist.get(i);
                if (ObjectUtil.isNotEmpty(linkedHashMap.get("InvoiceDate"))) {
                    DateTime invoicedate = DateUtil.parse(linkedHashMap.get("InvoiceDate").toString());
                    if (DateUtil.between(invoicedate, exportdate1, DateUnit.DAY) > 90 && invoicedate.isAfter(exportdate1)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    /**
     * 申请审批前检查
     *
     * @param param
     * @return
     */
    @Override
    public List<HashMap<String, Object>> checkBfApproval(JSONObject param) {
        //1.校验是否存在审批不同意的风控单，如果存在，回退程序，判断依据：Select count(*) ,max(docno) Into :ll_count,:ls_docno From ie_windcontrols Where sourcetype = 'JSD' And isnull(auditflag,0) = 0 And isnull(flag1,0) = 1 And invoiceno = :ls_jsno ;如果ll_count > 0 ,则提示’ 结算单'+ls_jsno+'项下,存在风控单号为'+ls_docno+'的审核不同意的记录,请先处理!’，否则继续保存
        JSONObject ieJiesuanS = param.getJSONObject("IeJiesuanS");
        String invoiceno = ieJiesuanS.getStr("invoiceno");
        this.checkfenkongdan(invoiceno);
        //判断不能提交的情况
        this.canNotApproval(param);
        return this.bfApprovalmsg(param);
    }

    /**
     * 执行审批前检查
     */
    @Override
    public List<HashMap<String, Object>> checkBfAudit(JSONObject param) {
        //1.校验是否存在审批不同意的风控单，如果存在，回退程序，判断依据：Select count(*) ,max(docno) Into :ll_count,:ls_docno From ie_windcontrols Where sourcetype = 'JSD' And isnull(auditflag,0) = 0 And isnull(flag1,0) = 1 And invoiceno = :ls_jsno ;如果ll_count > 0 ,则提示’ 结算单'+ls_jsno+'项下,存在风控单号为'+ls_docno+'的审核不同意的记录,请先处理!’，否则继续保存
//        JSONObject ieJiesuanS = param.getJSONObject("IeJiesuanS");
//        String invoiceno = ieJiesuanS.getStr("invoiceno");

        return this.bfAuditmsg(param);
    }

    /**
     * 执行审批前检查信息检查
     * @param map
     * @return
     */
    private List<HashMap<String, Object>> bfAuditmsg(JSONObject map) {
        List<HashMap<String, Object>> arr = CollUtil.newArrayList();
        JSONObject ieJiesuanS = map.getJSONObject("IeJiesuanS");

        List<LinkedHashMap<String, Object>> kaipiaolist = baseMapper.kaipiaolist(ieJiesuanS.getStr("invoiceno"));
        CommTools.clearStrBlank(kaipiaolist);
        //逾期检查
        if(this.checkyuqi(map,kaipiaolist) && ObjectUtil.equals(ieJiesuanS.getStr("othervarchar1"),"Y")){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "逾期判断");
            empmsg.put("msg", "所选结算单有逾期，而且还需要计算退税！请注意");
            arr.add(empmsg);
        }

        List<String> vendornos = CollUtil.getFieldValues(kaipiaolist, "vendorno",String.class);
        CommTools.clearStrBlank(vendornos);
        JSONArray IeJeansPayALL = map.getJSONObject("IeJesuanPay").getJSONArray("allRecords");
        List<String> companynos = CollUtil.getFieldValues(IeJeansPayALL, "companyno",String.class);
        //判断vendornos 和 companynos 两个数组是否相同
        if(!CollUtil.containsAll(vendornos,companynos)){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "付款明细单位检查");
            empmsg.put("msg", "请注意，付款单位和开票单位不一致!");
            arr.add(empmsg);
        }
        if(!CollUtil.containsAll(companynos,vendornos)){
            HashMap<String, Object> empmsg = MapUtil.newHashMap();
            empmsg.put("title", "开票单位检查");
            empmsg.put("msg", "请注意，开票单位和付款单位不一致!");
            arr.add(empmsg);
        }

        List<HashMap<String, Object>> bfApprovalmsg = this.bfApprovalmsg(map);
        arr.addAll(bfApprovalmsg);

        List<HashMap<String, Object>> bfsavenine = this.bfsavenine(map);
        arr.addAll(bfsavenine);
        return arr;
    }


    /**
     * 审批返回提醒
     *
     * @param param
     * @return
     */
    private List<HashMap<String, Object>> bfApprovalmsg(JSONObject param) {
        JSONObject ieJiesuanS = param.getJSONObject("IeJiesuanS");
        String invoiceno = ieJiesuanS.getStr("invoiceno");
        ArrayList<HashMap<String, Object>> res = CollUtil.newArrayList();
        LambdaQueryWrapper<IeInvoices1> lqw = Wrappers.lambdaQuery(IeInvoices1.class);
        lqw.eq(IeInvoices1::getInvoiceNo, invoiceno);
        IeInvoices1 one = Db.getOne(lqw);
        if (ObjectUtil.isNotEmpty(one)) {
            Map<String, Object> baoyyunfee = this.getBaoyyunfee(one);
            //计算运费
            BigDecimal shippFee = (BigDecimal) baoyyunfee.get("shippFee");
            shippFee = ObjectUtil.isNotEmpty(shippFee) ? shippFee : new BigDecimal(0);
            //计算保费
            BigDecimal EstimInsurFee = (BigDecimal) baoyyunfee.get("EstimInsurFee");
            EstimInsurFee = ObjectUtil.isNotEmpty(EstimInsurFee) ? EstimInsurFee : new BigDecimal(0);

            Double sum = ieJiesuanS.getDouble("totalpricebg") + Convert.toDouble(shippFee) + Convert.toDouble(EstimInsurFee);
            JSONArray IeJeansSetALL = param.getJSONObject("IeJesuanSet").getJSONArray("allRecords");

            List<Double> setybamount = CollUtil.getFieldValues(IeJeansSetALL, "setybamount", Double.class);
            //如果sum+shippFee+EstimInsurFee - sumsetybamount > 500 或则 sum+shippFee+EstimInsurFee - sumsetybamount < -500，提示’ 报关总金额大于或小于结算金额（原币）500元!’
            HashMap<String, Object> msg = MapUtil.newHashMap();
            Double sumsetybamount = setybamount.stream().mapToDouble(Double::doubleValue).sum();

            if (sum + Convert.toDouble(shippFee) + Convert.toDouble(EstimInsurFee) - sumsetybamount > 500 || sum + Convert.toDouble(shippFee) + Convert.toDouble(EstimInsurFee) - sumsetybamount < -500) {

                msg.put("title", "提示");
                msg.put("msg", "报关总金额大于或小于结算金额（原币）500元!");
                res.add(msg);
            }



        }


        return res;

    }


    /**
     * 判断不能提交审批的情况
     *
     * @param param
     */
    @Override
    public void canNotApproval(JSONObject param) {

        JSONObject ieJiesuanS = param.getJSONObject("IeJiesuanS");
        //前端传来的费用
//        JSONObject otherExpensesForm = param.getJSONObject("otherExpensesForm");
        String invoiceno = ieJiesuanS.getStr("invoiceno");


        HashMap<String, Object> ret = MapUtil.newHashMap();
        //其他费用
        HashMap<String, Object> qitafeiyongDetails = this.getQitafeiyongDetails(invoiceno);
        ret.putAll(qitafeiyongDetails);


        Double retFeiyong1 = Convert.toDouble(ret.getOrDefault("feiyong1", 0.0));
        Double formFeiyong1 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong1", 0.0));
        //A>比较结算单海运费RMB(feiyong1)与付款单统计的海运费RMB金额，如果两者不想等，则提示’ 结算单中海运费和付款单中的海运费不一致,不能申请审批!’，程序回退
        if (!NumberUtil.equals(retFeiyong1, formFeiyong1)) {
            throw new ServiceException("结算单中海运费和付款单中的海运费不一致,不能申请审批!");
        }
        Double retotherdecimal2 = Convert.toDouble(ret.getOrDefault("otherdecimal2", 0.0));
        Double formotherdecimal2 = Convert.toDouble(ieJiesuanS.getOrDefault("otherdecimal2", 0.0));
        //比较结算单海运费原币(otherdecimal2)与付款单统计的海运费原币金额，如果两者不想等，则提示‘结算单中海运费(外币)和付款单中的海运费(外币)不一致,不能申请审批!’
        if (!NumberUtil.equals(retotherdecimal2, formotherdecimal2)) {
            throw new ServiceException("结算单中海运费(外币)和付款单中的海运费(外币)不一致,不能申请审批!");
        }
        Double retfeiyong2 = Convert.toDouble(ret.getOrDefault("feiyong2", 0.0));
        Double formfeiyong2 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong2", 0.0));
        //比较结算单内陆运费(feiyong2)和付款单内陆运费合计,如果两者不相等，则提示’ 结算单中内陆运费和付款单中的内陆运费不一致,不能申请审批!’，程序回退
        if (!NumberUtil.equals(retfeiyong2, formfeiyong2)) {
            throw new ServiceException("结算单中内陆运费和付款单中的内陆运费不一致,不能申请审批!");
        }

        Double retfeiyong3 = Convert.toDouble(ret.getOrDefault("feiyong3", 0.0));
        Double formfeiyong3 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong3", 0.0));
        //比较结算单保险费(feiyong3)和付款单保险费合计,如果两者不相等，则提示’ 结算单中保险费和付款单中的保险费不一致,不能申请审批!’，程序回退
        if (!NumberUtil.equals(retfeiyong3, formfeiyong3)) {
            throw new ServiceException("结算单中保险费和付款单中的保险费不一致,不能申请审批!");
        }
        Double retfeiyong4 = Convert.toDouble(ret.getOrDefault("feiyong4", 0.0));
        Double formfeiyong4 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong4", 0.0));
        //比较结算单银行费(feiyong4)和付款单银行费合计,如果两者不相等，则提示’ 结算单中银行费和付款单中的银行费不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong4, formfeiyong4)) {
            throw new ServiceException("结算单中银行费和付款单中的银行费不一致,不能申请审批!");
        }
        Double retfeiyong5 = Convert.toDouble(ret.getOrDefault("feiyong5", 0.0));
        Double formfeiyong5 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong5", 0.0));
        //比较结算单邮寄费(feiyong5)和付款单邮寄费合计,如果两者不相等，则提示’ 结算单中邮寄费和付款单中的邮寄费不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong5, formfeiyong5)) {
            throw new ServiceException("结算单中邮寄费和付款单中的邮寄费不一致,不能申请审批!");
        }
        Double retfeiyong6 = Convert.toDouble(ret.getOrDefault("feiyong6", 0.0));
        Double formfeiyong6 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong6", 0.0));
        //比较结算单L/C通知费(feiyong6)和付款单L/C通知费合计,如果两者不相等，则提示’ 结算单中L/C通知费和付款单中的L/C通知费不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong6, formfeiyong6)) {
            throw new ServiceException("结算单中L/C通知费和付款单中的L/C通知费不一致,不能申请审批!");
        }
        Double retfeiyong7 = Convert.toDouble(ret.getOrDefault("feiyong7", 0.0));
        Double formfeiyong7 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong7", 0.0));
        //比较结算单FORM A OR C.O. (feiyong7)和付款单FORM A OR C.O.合计,如果两者不相等，则提示’ 结算单中FORM A OR C.O.和付款单中的FORM A OR C.O.不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong7, formfeiyong7)) {
            throw new ServiceException("结算单中FORM A OR C.O.和付款单中的FORM A OR C.O.不一致,不能申请审批!");
        }
        Double retfeiyong8 = Convert.toDouble(ret.getOrDefault("feiyong8", 0.0));
        Double formfeiyong8 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong8", 0.0));
        //比较结算单商检费(feiyong8)和付款单商检费合计,如果两者不相等，则提示’ 结算单中商检费和付款单中的商检费不一致,不能申请审批!’

        if (!NumberUtil.equals(retfeiyong8, formfeiyong8)) {
            throw new ServiceException("结算单中商检费和付款单中的商检费不一致,不能申请审批!");
        }
        Double retfeiyong9 = Convert.toDouble(ret.getOrDefault("feiyong9", 0.0));
        Double formfeiyong9 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong9", 0.0));
        //比较结算单现金交入(feiyong9)和付款单现金交入合计,如果两者不相等，则提示’ 结算单中现金交入和付款单中的现金交入不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong9, formfeiyong9)) {
            throw new ServiceException("结算单中现金交入和付款单中的现金交入不一致,不能申请审批!");
        }
        Double retfeiyong10 = Convert.toDouble(ret.getOrDefault("feiyong10", 0.0));
        Double formfeiyong10 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong10", 0.0));
        //比较结算单现金取出(feiyong10)和付款单现金取出合计,如果两者不相等，则提示’ 结算单中现金取出和付款单中的现金取出不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong10, formfeiyong10)) {
            throw new ServiceException("结算单中现金取出和付款单中的现金取出不一致,不能申请审批!");
        }
        Double retfeiyong11 = Convert.toDouble(ret.getOrDefault("feiyong11", 0.0));
        Double formfeiyong11 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong11", 0.0));
        //比较结算单费用(feiyong11)和付款单费用合计,如果两者不相等，则提示’ 结算单中费用和付款单中的费用不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong11, formfeiyong11)) {
            throw new ServiceException("结算单中费用和付款单中的费用不一致,不能申请审批!");
        }
        Double retfeiyong14 = Convert.toDouble(ret.getOrDefault("feiyong14", 0.0));
        Double formfeiyong14 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong14", 0.0));
        //比较结算单邮电费(feiyong14)和付款单邮电费合计,如果两者不相等，则提示’ 结算单中邮电费和付款单中的邮电费不一致,不能申请审批!’
        if (!NumberUtil.equals(retfeiyong14, formfeiyong14)) {
            throw new ServiceException("结算单中邮电费和付款单中的邮电费不一致,不能申请审批!");
        }
        Double retfeiyong16 = Convert.toDouble(ret.getOrDefault("feiyong16", 0.0));
        Double formfeiyong16 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong16", 0.0));
        //比较结算单客户佣金(feiyong16)和付款单客户佣金合计,如果两者不相等，则提示’ 结算单中客户佣金和付款单中的客户佣金不一致,不能申请审批!
        if (!NumberUtil.equals(retfeiyong16, formfeiyong16)) {
            throw new ServiceException("结算单中客户佣金和付款单中的客户佣金不一致,不能申请审批!");
        }
        Double retotherdecimal3 = Convert.toDouble(ret.getOrDefault("otherdecimal3", 0.0));
        Double formotherdecimal3 = Convert.toDouble(ieJiesuanS.getOrDefault("otherdecimal3", 0.0));
        //比较结算单客户佣金原币(otherdecimal3)和付款单客户佣金原币合计,如果两者不相等，则提示’ 结算单中客户佣金(外币)和付款单中的客户佣金(外币)不一致,不能申请审批!’
        if (!NumberUtil.equals(retotherdecimal3, formotherdecimal3)) {
            throw new ServiceException("结算单中客户佣金和付款单中的客户佣金不一致,不能申请审批!");
        }
        //比较结算单其他(feiyong19)和付款单其他合计,如果两者不相等，则提示’ 结算单中其他和付款单中的其他不一致,不能申请审批!’

        Double qitafeiyonghj = Convert.toDouble(ret.getOrDefault("qitafeiyonghj", 0.0));
        //retfeiyong19 = qitafeiyonghj - feiyong1 - feiyong2 - feiyong3 - feiyong4 - feiyong5 - feiyong6 - feiyong7 - feiyong8 - feiyong9 - feiyong10 -feiyong11 - feiyong14 - feiyong16 - feiyong18
        Double retfeiyong19 = qitafeiyonghj - retFeiyong1 - retfeiyong2 - retfeiyong3 - retfeiyong4 - retfeiyong5 - retfeiyong6 - retfeiyong7 - retfeiyong8 - retfeiyong9 - retfeiyong10 - retfeiyong11 - retfeiyong14 - retfeiyong16 - Convert.toDouble(ret.getOrDefault("feiyong18", 0.0));
        retfeiyong19 = Convert.toDouble(NumberUtil.round(retfeiyong19, 4));
        Double formfeiyong19 = Convert.toDouble(ieJiesuanS.getOrDefault("feiyong19", 0.0));
        if (!NumberUtil.equals(retfeiyong19, formfeiyong19)) {
            throw new ServiceException("结算单中其他和付款单中的其他不一致,不能申请审批!");
        }


        Long sid = ieJiesuanS.getLong("SID");
        if (ObjectUtil.isNotEmpty(sid)) {
            //获取结算单
            IeJiesuanSVo ieJiesuanSVo = baseMapper.queryById(sid);
            if (ObjectUtil.isNotEmpty(ieJiesuanSVo)) {
                //审批同意的结算单不能再次申请审批，提示’所选出口结算单已经审批同意，不可再次申请审批!’
                if (ObjectUtil.isNotEmpty(ieJiesuanSVo)) {
                    if (Objects.equals(ieJiesuanSVo.getAuditstatus(), "Y")) {
                        throw new ServiceException("所选出口结算单已经审批同意，不可再次申请审批!");
                    }
                    //已经送审的结算单不能再次申请审批，提示’所选出口结算单已经发送审批，不可再次申请审批!’
                    if (Objects.equals(ieJiesuanSVo.getAuditstatus(), "S")) {
                        throw new ServiceException("所选出口结算单已经发送审批，不可再次申请审批!");
                    }
                    //已经上报的结算单不能再次申请审批，提示’所选出口结算单已经审批上报，不可再次申请审批!’
                    if (Objects.equals(ieJiesuanSVo.getAuditstatus(), "UP")) {
                        throw new ServiceException("所选出口结算单已经审批上报，不可再次申请审批!");
                    }

                    //如果主表othervarchar2=‘Y’，则提示‘申请审批前请不要选择“预结算”!’
                    if (Objects.equals(ieJiesuanSVo.getOthervarchar2(), "Y")) {
                        throw new ServiceException("申请审批前请不要选择“预结算”!");
                    }
                }
            }


        }


        //判断出口发票号项下是否存在送审和上报的付款单记录，如果存在，提示’ 发票'+ls_invoiceno+'存在未审批的付款通知单,请先处理!’
        List<LinkedHashMap<String, Object>> checkpaystatus = baseMapper.checkpaystatus(invoiceno);
        if (ObjectUtil.isNotEmpty(checkpaystatus) && Convert.toInt(checkpaystatus.get(0).get("ll_countpay")) > 0) {
            throw new ServiceException("发票" + invoiceno + "存在未审批的付款通知单,请先处理!");
        }

        JSONArray IeJeansPayALL = param.getJSONObject("IeJesuanPay").getJSONArray("allRecords");
//        JSONArray IeJeansPayALL = param.getJSONArray("IeJeansPayALL");


        int isAudit = Convert.toInt(param.get("isAudit"),0);

        if (ObjectUtil.isNotEmpty(IeJeansPayALL)) {
            this.checkfukuan(IeJeansPayALL,isAudit);
        }


        //出口日期>=20210101且非坏账的出口结算单申请审批的时候增加控制：没有退单日期不允许申请审批，出口日期=主表exportdate，坏账标记=主表isbad，退单日期=主表otherdatetime2，如果出口日期不为空，并且>2021-01-01，并且坏账标记=0，并且退单日期为空，提示’ 退单日期为空，请处理!’，
        if (ObjectUtil.isNotEmpty(ieJiesuanS.getStr("exportdate")) && DateUtil.parse(ieJiesuanS.getStr("exportdate")).isAfter(DateUtil.parse("2021-01-01"))) {
            if (Objects.equals(ieJiesuanS.getStr("isbad"), "0") && ObjectUtil.isEmpty(ieJiesuanS.getStr("otherdatetime2"))) {
                throw new ServiceException("退单日期为空，请处理!");
            }
        }


    }

    @Autowired
    private final IIeFileprocessService ieFileprocessService;

    /**
     * 提交审批
     *
     * @param spf
     * @param userId
     * @return
     */
    @Override
    public boolean auditapply(spFileaudit spf, Long userId) {


        spf.setApplytype(1);
        spf.setAuditclass(1);
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
        HashMap<String, Object> adg = hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0) {
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag > 0 && flag < 6) {
            if (flag == 1 || flag == 2) {
                //更新ie_invoices表 直接更新ie_invoices表
                auditstatus = "Y2";


            } else if (flag == 3 || flag == 4 || flag == 5) {
                auditstatus = "S";

                String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
                if (ObjectUtil.isEmpty(auditgroupno)) {
                    throw new ServiceException("审批组为空");
                }
                spf.setAuditgroupno(auditgroupno);
                ieFileprocessService.apply(spf, userId);
            }
            LambdaUpdateWrapper<IeJiesuanS> upw = Wrappers.lambdaUpdate(IeJiesuanS.class);
            upw.eq(IeJiesuanS::getJsno, spf.getObjno());
            upw.set(IeJiesuanS::getAuditstatus, auditstatus);
            return Db.update(upw);
        }

        return false;
    }

    /**
     * 申请撤销
     *
     * @param spf
     * @param userId
     * @return
     */

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {

        IeJiesuanSVo ieJiesuanSVo = this.queryById(Convert.toLong(spf.getObjid()));
        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(ieJiesuanSVo.getAuditstatus(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }

        return true;
    }

    private final IeFilesuploadServiceImpl ieFilesuploadService;

    /**
     * 删除
     *
     * @param siDs
     * @param userId
     */
    @Override
    public int deleteBySids(List<Long> siDs, Long userId) {

        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<IeJiesuanS> lqw = Wrappers.lambdaQuery(IeJiesuanS.class);
        lqw.in(IeJiesuanS::getSID, siDs);
        List<IeJiesuanS> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                IeJiesuanS ieJiesuanS = list.get(i);
                CommTools.clearStrBlankone(ieJiesuanS);
                if (ObjectUtil.notEqual(ieJiesuanS.getEmpId(), userId)) {
                    throw new ServiceException("不能删除他人的单据");
                }
                if (ObjectUtil.notEqual(ieJiesuanS.getAuditstatus(), "D")) {
                    throw new ServiceException(ieJiesuanS.getJsno() + "该结算单状态不可删除");
                }
            }


        } else {
            throw new ServiceException("没有找到对应的单据");
        }


        LambdaUpdateWrapper<IeJesuanSet> ieJesuanSetLambdaUpdateWrapper = Wrappers.lambdaUpdate(IeJesuanSet.class);
        ieJesuanSetLambdaUpdateWrapper.in(IeJesuanSet::getSID, siDs);
        Db.remove(ieJesuanSetLambdaUpdateWrapper);

        LambdaUpdateWrapper<IeJesuanPay> ieJesuanPayLambdaUpdateWrapper = Wrappers.lambdaUpdate(IeJesuanPay.class);
        ieJesuanPayLambdaUpdateWrapper.in(IeJesuanPay::getSID, siDs);
        Db.remove(ieJesuanPayLambdaUpdateWrapper);


        return baseMapper.deleteByIds(siDs);

    }



    /**
     * 10.付款单明细逐行判断结算金额(RMB)是否超过付款单未结算金额，如果超过，提示’ 第'+string(ll_pay)+'行的结算金额(RMB)超过了付款单未结算金额!’，程序回退。
     * 结算金额(RMB)=付款明细记录payrmbamount字段
     * 付款单未结算金额=付款单金额 – 付款单已结算金额
     * 付款单金额= select IE_PaymentM.duesum,IE_Payments.exchrate into :duesum,:exchrate
     * from IE_PaymentM,IE_Payments
     * where PaymentMID = :al_PaymentMID
     * and IE_Payments.payno = IE_Paymentm.payno
     * and IE_Payments.auditstatus like 'Y%'
     * 参数：al_PaymentMID ，付款单明细ID
     * 付款单已结算金额= select sum(isnull(ie_jesuan_pay.payrmbamount,0))  into :ld_yjs
     * from ie_jesuan_pay,ie_jiesuan_s
     * where ie_jesuan_pay.sid = ie_jiesuan_s.sid
     * and ie_jesuan_pay.PaymentMID = :al_PaymentMID
     * and (ie_jiesuan_s.auditstatus like 'Y%' or ie_jiesuan_s.auditstatus like 'S%' or
     * ie_jiesuan_s.auditstatus = 'UP' or ie_jiesuan_s.auditstatus = 'U1'
     * or isnull(ie_jiesuan_s.othervarchar2,'') = 'Y' )
     * 参数：al_PaymentMID，付款单明细ID
     *
     * @param ieJeansPayALL
     * @param isAudit
     */

    private void checkfukuan(JSONArray ieJeansPayALL, int isAudit) {
        for (int i = 0; i < ieJeansPayALL.size(); i++) {
            JSONObject ieJeansPay = ieJeansPayALL.getJSONObject(i);
            LambdaQueryWrapper<IeSettlementm> lqw = Wrappers.lambdaQuery(IeSettlementm.class);
            lqw.apply("pm.PaymentMID = {0}", ieJeansPay.getLong("PaymentMID"));
            List<HashMap<String, Object>> list = new ArrayList<>();
            if (isAudit == 1) {
                list = baseMapper.checkfukuanForAudit(lqw);
            }else{
                list = baseMapper.checkfukuan(lqw);
            }

            HashMap<String, Object> one = list.get(0);

            Double payrmbamount = ieJeansPay.getDouble("payrmbamount",0.0);
            Double dueamount = Convert.toDouble(one.get("dueamount"),0.0);
            //和上面一样
            Double yjsamount = Convert.toDouble(one.get("yjsamount"),0.0);
            Double weijiesuan = Convert.toDouble(NumberUtil.round(dueamount - yjsamount, 2));
            if (payrmbamount > weijiesuan) {
                throw new ServiceException("第" + (i+1) + "行的结算金额(RMB)超过了付款单未结算金额!");
            }

        }
    }


    /**
     * 9.收汇水单明细逐行判断结算金额(RMB)是否超过水单未结算金额金额，如果超过，提示’ 第'+string(ll_set)+'行的结算金额(RMB)超过了水单未结算金额!’，程序回退.
     * 结算金额(RMB)=收汇水单明细(setrmbamount)
     * 水单未结算金额 = 水单金额 – 水单已结算金额
     * 水单金额= 水单金额 * 汇率
     * 水单金额= select fpkid,settlementmoney into :ll_fpkid,:settlementmoney
     * from ie_settlementm where pkid = :al_pkid
     * 参数：al_pkid 水单明细的ID
     * 汇率= select exchangerate into :exchangerate
     * from ie_settlements where pkid = :ll_fpkid
     * 参数：ll_fpkid,水单主表的ID
     * 水单已结算金额 = select sum(isnull(ie_jesuan_set.setrmbamount,0))  into :ld_yjs
     * from ie_jesuan_set,ie_jiesuan_s
     * where ie_jesuan_set.sid = ie_jiesuan_s.sid
     * and ie_jesuan_set.pkid = :al_pkid
     * and (ie_jiesuan_s.auditstatus like 'Y%' or ie_jiesuan_s.auditstatus like 'S%' or
     * ie_jiesuan_s.auditstatus = 'UP' or ie_jiesuan_s.auditstatus = 'U1'
     * or isnull(ie_jiesuan_s.othervarchar2,'') = 'Y' )
     * 参数：al_pkid 水单ie_settlementm表ID
     */
    public void checkshuidan(JSONArray IeJeansSetALL) {
        for (int i = 0; i < IeJeansSetALL.size(); i++) {
            JSONObject ieJeansSet = IeJeansSetALL.getJSONObject(i);
            LambdaQueryWrapper<IeSettlementm> lqw = Wrappers.lambdaQuery(IeSettlementm.class);
//            lqw.eq(IeSettlementm::getPkid, ieJeansSet.getLong("pkid"));
            lqw.apply("ie_settlementM.pkid = {0}", ieJeansSet.getLong("pkid"));
            List<HashMap<String, Object>> list = baseMapper.checkshuidan(lqw);
            HashMap<String, Object> one = list.get(0);
            Double setrmbamount = Convert.toDouble(ieJeansSet.getOrDefault("setrmbamount", 0.0));

            Double settlementmoney = Convert.toDouble(one.getOrDefault("settlementmoney", 0.0));
            Double exchangerate = Convert.toDouble(one.getOrDefault("exchangerate", 1.0));
            Double yjsamount = Convert.toDouble(one.getOrDefault("yjsamount", 0.0));
            Double weijiesuan = settlementmoney * exchangerate - yjsamount;
            weijiesuan = Convert.toDouble(NumberUtil.round(weijiesuan, 2));
            if (setrmbamount > weijiesuan) {
                throw new ServiceException("第" + (i + 1) + "行的结算金额(RMB)超过了水单未结算金额!");
            }

        }


    }

    /**
     * 校验是否存在审批不同意的风控单
     *
     * @param invoiceno
     */
    private void checkfenkongdan(String invoiceno) {
        List<LinkedHashMap<String, Object>> fklist = baseMapper.checkfenkongdan(invoiceno);
        //如果ll_count > 0 ,则提示’ 结算单'+ls_jsno+'项下,存在风控单号为'+ls_docno+'的审核不同意的记录,请先处理!’
        if (ObjectUtil.isNotEmpty(fklist) && Convert.toInt(fklist.get(0).get("llcount")) > 0) {
            throw new ServiceException("结算单" + invoiceno + "项下,存在风控单号为" + fklist.get(0).get("ls_docno") + "的审核不同意的记录,请先处理!");
        }
    }


    /**
     * 组合往来账信息
     *
     * @param res
     * @return
     */
    private Map<String, Object> createWlz(List<LinkedHashMap<String, Object>> res, Integer EmployeeId) {
        final BigDecimal[] yeamount_total = {new BigDecimal("0.00")}; //期初额
        final BigDecimal[] lryeamount_total = {new BigDecimal("0.00")}; //利润支出

        final BigDecimal[] sramountrmb_total = {new BigDecimal("0.00")}; //收入金额(RMB)
        final BigDecimal[] zcamountrmb_total = {new BigDecimal("0.00")}; //支出金额(RMB)


        CollUtil.forEach(res, (v, i) -> {
            DateTime wldate = DateUtil.parse(Convert.toStr(v.get("wldate")));
            v.put("wldate", DateUtil.format(wldate, "yyyy-MM-dd"));
            yeamount_total[0] = NumberUtil.add(yeamount_total[0], Convert.toBigDecimal(v.get("yeamount")));
            sramountrmb_total[0] = NumberUtil.add(sramountrmb_total[0], Convert.toBigDecimal(v.get("sramountrmb")));
            zcamountrmb_total[0] = NumberUtil.add(zcamountrmb_total[0], Convert.toBigDecimal(v.get("zcamountrmb")));
            lryeamount_total[0] = NumberUtil.add(lryeamount_total[0], Convert.toBigDecimal(v.get("lryeamount")));

            String sramount = ObjectUtil.isNotEmpty(v.get("sramount")) ? NumberUtil.decimalFormat(",###.##", Convert.toDouble(v.get("sramount"))) : "-";
            v.put("sramount", sramount);
            String sramountrmb = ObjectUtil.isNotEmpty(v.get("sramountrmb")) ? NumberUtil.decimalFormat(",###.##", Convert.toDouble(v.get("sramountrmb"))) : "-";
            v.put("sramountrmb", sramountrmb);
            String zcamountrmb = ObjectUtil.isNotEmpty(v.get("zcamountrmb")) ? NumberUtil.decimalFormat(",###.##", Convert.toDouble(v.get("zcamountrmb"))) : "-";
            v.put("zcamountrmb", zcamountrmb);
            String jlyeamount = ObjectUtil.isNotEmpty(v.get("jlyeamount")) ? NumberUtil.decimalFormat(",###.##", Convert.toDouble(v.get("jlyeamount"))) : "-";
            v.put("jlyeamount", jlyeamount);


        });

        //总余额
        BigDecimal zongyue = NumberUtil.sub(NumberUtil.add(yeamount_total[0], sramountrmb_total[0]), zcamountrmb_total[0]);
        //用户信息
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, EmployeeId);
        VEmp employee = Db.getOne(vEmpLambdaQueryWrapper);

        //利润余额
        BigDecimal lirunyue = NumberUtil.add(lryeamount_total[0], yeamount_total[0]);
        //货款余额
        BigDecimal huokuanyue = NumberUtil.sub(zongyue, lirunyue);

        //结果集res根据tjid字段排序
//        res.sort((o1, o2) -> {
//            Integer tjid1 = Convert.toInt(o1.get("tjid"));
//            Integer tjid2 = Convert.toInt(o2.get("tjid"));
//            return tjid1.compareTo(tjid2);
//        });


        HashMap<String, Object> resmap = MapUtil.newHashMap();
        resmap.put("Totalrows", res.size());
        resmap.put("rows", res);
        resmap.put("employee", employee);
        resmap.put("yeamount_total", NumberUtil.decimalFormat(",###.##", yeamount_total[0]));
        resmap.put("sramountrmb_total", NumberUtil.decimalFormat(",###.##", sramountrmb_total[0]));
        resmap.put("zcamountrmb_total", NumberUtil.decimalFormat(",###.##", zcamountrmb_total[0]));
        resmap.put("lryeamount_total", NumberUtil.decimalFormat(",###.##", lryeamount_total[0]));
        resmap.put("zongyue", NumberUtil.decimalFormat(",###.##", zongyue));
        resmap.put("lirunyue", NumberUtil.decimalFormat(",###.##", lirunyue));
        resmap.put("huokuanyue", NumberUtil.decimalFormat(",###.##", huokuanyue));

        return resmap;

    }
    /**
     * 检查当前用户是否可以获取信息
     */
    @Override
    public boolean checkUser(Map<String, String> map) {
        Long SID = Convert.toLong(map.get("SID"));
        if (ObjectUtil.isNull(SID)){
            throw new ServiceException("请输入正确的单据号");
        }
        Integer userId = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        IeJiesuanSBo bo = new IeJiesuanSBo();
        bo.setSID(SID);

        TableDataInfo<IeJiesuanSVo> res = this.getlist(userId, bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该单据信息");
        }
        return true;
    }


    /**
     * 获取委托方结转
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public Page<IeConsignJzdetail> getJiezhuan(VEmp bo, PageQuery pageQuery) {

        LambdaQueryWrapper<VEmp> lqw = Wrappers.lambdaQuery(VEmp.class);
        lqw.eq(ObjectUtil.isNotEmpty(bo.getEmployeeid()), VEmp::getEmployeeid, bo.getEmployeeid());
        lqw.eq(StrUtil.isNotBlank(bo.getEmployeeno()), VEmp::getEmployeeno, bo.getEmployeeno());


        Page<IeConsignJzdetail> jiezhuanList = baseMapper.getJiezhuan(lqw, pageQuery.build());

        return jiezhuanList;
    }
    private final IIeTable3xService ieTable3xService;

    /**
     * 获取委托方列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<HashMap<String,Object>> getWeiTuoFangList(VEmp bo, PageQuery pageQuery, Integer issearch) {
        //获取委托方列表
        LoginUser loginUser = LoginHelper.getLoginUser();
        if(LoginHelper.isSuperAdmin()){
//            bo.setEmployeeid(1989);
            loginUser.setEmployeeid(1988L);
        }
        Page<VEmp> data = null;
        if (issearch!=null && issearch==1){
            data = ieTable3xService.getkehuForAll(bo, pageQuery);
        }else {
            data = ieTable3xService.getkehu(loginUser.getEmployeeid(),bo, pageQuery);
        }

        ArrayList<HashMap<String,Object>> list = CollUtil.newArrayList();
        //插入总余额和利润余额
        for (VEmp vEmp : data.getRecords()) {
            Dict bean = BeanUtil.toBean(vEmp, Dict.class);
            if (null != vEmp.getEmployeeid()){
                HashMap<String, Object> stringObjectHashMap = this.getxinwlzTotal(vEmp.getEmployeeid(), 0);
//                bean.putAll(stringObjectHashMap);
                bean.put("c_zye",stringObjectHashMap.get("c_zye"));
                bean.put("c_lrye",stringObjectHashMap.get("c_lrye"));
            }
            HashMap<String,Object> bean1 = bean.toBean(HashMap.class);
            list.add(bean1);
        }

        Page<HashMap<String, Object>> re = new Page<>();
        re.setRecords(list);
        re.setTotal(data.getTotal());
        re.setCurrent(data.getCurrent());
        re.setSize(data.getSize());


        return TableDataInfo.build(re);
    }





}
