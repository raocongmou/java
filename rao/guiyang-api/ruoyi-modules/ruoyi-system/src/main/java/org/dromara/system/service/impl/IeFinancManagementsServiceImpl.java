package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeFinancManagementm;
import org.dromara.system.domain.IeFinancManagements;
import org.dromara.system.domain.bo.IeFinancManagementmBo;
import org.dromara.system.domain.bo.IeFinancManagementsBo;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeFinancManagementsVo;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.mapper.IeFinancManagementmMapper;
import org.dromara.system.mapper.IeFinancManagementsMapper;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeFinancManagementsService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 融资管理主Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-24
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeFinancManagementsServiceImpl extends ServiceImpl<IeFinancManagementsMapper, IeFinancManagements> implements IIeFinancManagementsService {

    private final IeFinancManagementsMapper baseMapper;

    @Autowired
    private final CommFuncServiceImpl commFuncService;

    private final IeFinancManagementmMapper ieFinancManagementmMapper;

    @Autowired
    private final IIeFileprocessService ieFileprocessService;


    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    /**
     * 查询融资管理主
     *
     * @param pkid 主键
     * @return 融资管理主
     */
    @Override
    public IeFinancManagementsVo queryById(Long pkid) {
        IeFinancManagementsVo item = baseMapper.selectVoByPkid(pkid);
        BigDecimal financingInterest = new BigDecimal(item.getAmount1() != null ? item.getAmount1() : "0").add(new BigDecimal(item.getAmount2() != null ? item.getAmount2() : "0"));
        item.setFinancingInterest(NumberUtil.decimalFormat("#.########", financingInterest));
        BigDecimal payamountInterest = new BigDecimal(item.getPayamount() != null ? item.getPayamount() : "0").add(new BigDecimal(item.getPayamtrest() != null ? item.getPayamtrest() : "0"));
        item.setPayamountInterest(NumberUtil.decimalFormat("#.########", payamountInterest));
        return item;
    }


    /**
     * 检查当前用户是否可以获取信息
     */
    @Override
    public boolean checkUser(Map<String, String> map) {
        Long pkid = Convert.toLong(map.get("pkid"));
        if (ObjectUtil.isNull(pkid)){
            throw new ServiceException("请输入正确的单据号");
        }
        Integer userId = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        IeFinancManagementsBo bo = new IeFinancManagementsBo();
        bo.setPkid(pkid);

        TableDataInfo<IeFinancManagementsVo> res = this.queryPageList( bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该单据信息");
        }
        return true;
    }

    /**
     * 分页查询融资管理主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 融资管理主分页列表
     */
    @Override
    public TableDataInfo<IeFinancManagementsVo> queryPageList(IeFinancManagementsBo bo, PageQuery pageQuery) {
        String objectno = "SU03";
        LoginUser loginUser = LoginHelper.getLoginUser();
        String sd01 = commFuncService.getDatashareSyntax(objectno, loginUser.getEmployeeid().intValue(), "ie_financ_managements.employeeid",
            "ie_financ_managements.empid");
        String iniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        if(StringUtils.isNotBlank(sd01)){
            String replace = sd01.replace("ie_financ_managements", "t");
            bo.setSd01(replace);
        }
        if (StringUtils.isNotBlank(iniQuerySyntax1)){
            bo.setIniQuerySyntax1(iniQuerySyntax1);
        }
        LambdaQueryWrapper<IeFinancManagements> lqw = buildQueryWrapper(bo);
        Page<IeFinancManagementsVo> result = baseMapper.selectPageVo(lqw,pageQuery.build());
        List<IeFinancManagementsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        listre.forEach(item -> {
            BigDecimal financingInterest = new BigDecimal(item.getAmount1() != null ? item.getAmount1() : "0").add(new BigDecimal(item.getAmount2() != null ? item.getAmount2() : "0"));
            item.setFinancingInterest(NumberUtil.decimalFormat("#.########", financingInterest));
            BigDecimal payamountInterest = new BigDecimal(item.getPayamount() != null ? item.getPayamount() : "0").add(new BigDecimal(item.getPayamtrest() != null ? item.getPayamtrest() : "0"));
            item.setPayamountInterest(NumberUtil.decimalFormat("#.########", payamountInterest));
            BigDecimal unPayAmount = new BigDecimal(item.getAmount1() != null ? item.getAmount1() : "0").subtract(new BigDecimal(item.getPayamount() != null ? item.getPayamount() : "0"));
            item.setUnPayAmount(NumberUtil.decimalFormat("#.########", unPayAmount));
        });
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的融资管理主列表
     *
     * @param bo 查询条件
     * @return 融资管理主列表
     */
    @Override
    public List<IeFinancManagementsVo> queryList(IeFinancManagementsBo bo) {
        LambdaQueryWrapper<IeFinancManagements> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeFinancManagements> buildQueryWrapper(IeFinancManagementsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeFinancManagements> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeFinancManagements::getPkid, bo.getPkid());
        lqw.like(StringUtils.isNotBlank(bo.getDocno()), IeFinancManagements::getDocno, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getPaystatus()), IeFinancManagements::getPaystatus, bo.getPaystatus());
        lqw.eq(StringUtils.isNotBlank(bo.getFinatype()), IeFinancManagements::getFinatype, bo.getFinatype());

        lqw.between(params.get("beginStartdate") != null && params.get("endStartdate") != null, IeFinancManagements::getStartdate, params.get("beginStartdate"), params.get("endStartdate"));
        lqw.between(params.get("beginDuedate") != null && params.get("endDuedate") != null, IeFinancManagements::getEnddate, params.get("beginDuedate"), params.get("endDuedate"));
        lqw.between(bo.getBeginAmount1() != null && bo.getEndAmount1() != null, IeFinancManagements::getAmount1, bo.getBeginAmount1(), bo.getEndAmount1());
        lqw.eq(bo.getFinamonrate() != null, IeFinancManagements::getFinamonrate, bo.getFinamonrate());
        lqw.between(bo.getBeginAmount2() != null && bo.getEndAmount2() != null, IeFinancManagements::getAmount2, bo.getBeginAmount2(), bo.getEndAmount2());
        lqw.between(params.get("beginDocdate")!= null && params.get("endDocdate")!=null, IeFinancManagements::getDocdate, params.get("beginDocdate"), params.get("endDocdate"));
        lqw.apply(bo.getBeginFinancingInterest() != null, "amount1+amount2>=" + bo.getBeginFinancingInterest());
        lqw.apply(bo.getEndFinancingInterest() != null, "amount1+amount2<" + bo.getEndFinancingInterest());
        lqw.apply(bo.getBeginPayamountInterest() != null, "payamount+payamtrest>=" + bo.getBeginPayamountInterest());
        lqw.apply(bo.getEndPayamountInterest() != null, "payamount+payamtrest<" + bo.getEndPayamountInterest());
        lqw.eq(bo.getPayamount() != null, IeFinancManagements::getPayamount, bo.getPayamount());
        lqw.eq(bo.getPayamtrest() != null, IeFinancManagements::getPayamtrest, bo.getPayamtrest());
        lqw.eq(bo.getFinayearrate() != null, IeFinancManagements::getFinayearrate, bo.getFinayearrate());
        lqw.eq(bo.getAmount3() != null, IeFinancManagements::getAmount3, bo.getAmount3());
        lqw.eq(bo.getAmount4() != null, IeFinancManagements::getAmount4, bo.getAmount4());
        lqw.eq(StringUtils.isNotBlank(bo.getEmployeeno()), IeFinancManagements::getEmployeeno, bo.getEmployeeno());
        lqw.apply(bo.getEmployeeid() != null, "t.employeeid=" + bo.getEmployeeid());
        lqw.apply(bo.getDeptid() != null, "t.deptid=" + bo.getDeptid());
        lqw.eq(bo.getTeamid() != null, IeFinancManagements::getTeamid, bo.getTeamid());
        lqw.apply(bo.getEmpid() != null,"t.empid="+bo.getEmpid());
        lqw.eq(bo.getDocdate() != null, IeFinancManagements::getDocdate, bo.getDocdate());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IeFinancManagements::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeFinancManagements::getRemark, bo.getRemark());
        lqw.eq(bo.getAuditman() != null, IeFinancManagements::getAuditman, bo.getAuditman());
        lqw.eq(bo.getAuditdate() != null, IeFinancManagements::getAuditdate, bo.getAuditdate());
        lqw.apply(bo.getIniQuerySyntax1() != null,"("+bo.getIniQuerySyntax1()+")");
        lqw.apply(bo.getSd01() != null,bo.getSd01());
        // finatypeList
        lqw.in(ObjectUtil.isNotEmpty(params.get("finatypeList")), IeFinancManagements::getFinatype, StrUtil.split((String) params.get("finatypeList"), ","));
        //beginPayamount
        lqw.between(ObjectUtil.isNotEmpty(bo.getBeginPayamount()) && ObjectUtil.isNotEmpty(bo.getEndPayamount()), IeFinancManagements::getPayamount, bo.getBeginPayamount(), bo.getEndPayamount());
        //beginAmount4
        lqw.between(ObjectUtil.isNotEmpty(bo.getBeginAmount4()) && ObjectUtil.isNotEmpty(bo.getEndAmount4()), IeFinancManagements::getAmount4, bo.getBeginAmount4(), bo.getEndAmount4());
        // beginRepaymentdate
        lqw.between(ObjectUtil.isNotEmpty(params.get("beginFinancedate")) && ObjectUtil.isNotEmpty(params.get("endFinancedate")), IeFinancManagements::getStartdate, params.get("beginFinancedate"), params.get("endFinancedate"));
        lqw.in(ObjectUtil.isNotEmpty(params.get("AUDITSTATUArr")),  IeFinancManagements::getAuditstatus, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        if(ObjectUtil.isNotEmpty(params.get("beginRepaymentdate")) && ObjectUtil.isNotEmpty(params.get("endRepaymentdate"))){
            lqw.apply(ObjectUtil.isNotEmpty(params.get("beginRepaymentdate")) && ObjectUtil.isNotEmpty(params.get("endRepaymentdate")), "pkid in (select fpkid from ie_financ_managementm where paydate>= \'" + params.get("beginRepaymentdate") + "\'" +
                " and paydate <\'" + params.get("endRepaymentdate") + "\')");
        }





        return lqw;
    }

    /**
     * 新增融资管理主
     *
     * @param param 融资管理主
     * @return 是否新增成功
     */
    @Override
    public Map<String,Object> insertByBo(@RequestBody JSONObject param) {
        Map<String,Object> result = new HashMap<>();
        JSONObject ieInvoicesJSON = param.getJSONObject("IeFinancManagementsBo");
        IeFinancManagementsBo bo = BeanUtil.toBean(ieInvoicesJSON, IeFinancManagementsBo.class);

        IeFinancManagements add = MapstructUtils.convert(bo, IeFinancManagements.class);
        validEntityBeforeSave(add);
        Object su03 = commFuncService.getNextObjid("IE_Financ_ManasID");
        Long pkid = Long.parseLong(su03.toString());
        add.setPkid(pkid);
        Object nextObjno = commFuncService.getNextObjno("SU03", "");
        add.setDocno(nextObjno.toString());
        add.setPaystatus("0");
        JSONObject itemInfo = param.getJSONObject("itemInfo");
        if (itemInfo != null) {
            JSONArray installItem = itemInfo.getJSONArray("installItem");
            if (CollUtil.isNotEmpty(installItem)) {
                List<IeFinancManagementmBo> ieFinancManagementmBos = BeanUtil.copyToList(installItem, IeFinancManagementmBo.class);
                for (IeFinancManagementmBo ieFinancManagementmBo : ieFinancManagementmBos) {
                    ieFinancManagementmBo.setFpkid(bo.getPkid());
                }
                List<IeFinancManagementm> ieFinancManagementms = MapstructUtils.convert(ieFinancManagementmBos, IeFinancManagementm.class);
                if(CollUtil.isNotEmpty(ieFinancManagementms)){
                    ieFinancManagementmMapper.saveBatchCom(ieFinancManagementms);
                }
            }
        }
        baseMapper.insert(add);
        result.put("pkid",pkid);
        result.put("docno",add.getDocno());

        return result;
    }

    /**
     * 修改融资管理主
     *
     * @param param 融资管理主
     * @return 是否修改成功
     */
    @Override
    public Map<String,Object> updateByBo(JSONObject param) {
        Map<String,Object> result = new HashMap<>();
        JSONObject ieInvoicesJSON = param.getJSONObject("IeFinancManagementsBo");
        IeFinancManagementsBo bo = BeanUtil.toBean(ieInvoicesJSON, IeFinancManagementsBo.class);
        IeFinancManagements update = MapstructUtils.convert(bo, IeFinancManagements.class);
        validEntityBeforeSave(update);
        JSONObject itemInfo = param.getJSONObject("itemInfo");
        if (itemInfo != null) {
            JSONArray installItem = itemInfo.getJSONArray("insertItem");
            if (CollUtil.isNotEmpty(installItem)) {
                List<IeFinancManagementmBo> ieFinancManagementmBos = BeanUtil.copyToList(installItem, IeFinancManagementmBo.class);
                for (IeFinancManagementmBo ieFinancManagementmBo : ieFinancManagementmBos) {
                    ieFinancManagementmBo.setFpkid(bo.getPkid());
                }
                List<IeFinancManagementm> ieFinancManagementms = MapstructUtils.convert(ieFinancManagementmBos, IeFinancManagementm.class);
                if(CollUtil.isNotEmpty(ieFinancManagementms)){
                    ieFinancManagementmMapper.saveBatchCom(ieFinancManagementms);
                }

            }

            JSONArray updateItem = itemInfo.getJSONArray("updateItem");
            if (CollUtil.isNotEmpty(updateItem)) {
                List<IeFinancManagementmBo> ieFinancManagementmBos = BeanUtil.copyToList(updateItem, IeFinancManagementmBo.class);
                List<IeFinancManagementm> ieFinancManagementms = MapstructUtils.convert(ieFinancManagementmBos, IeFinancManagementm.class);
                if(CollUtil.isNotEmpty(ieFinancManagementms)){
                    ieFinancManagementmMapper.updateBatchById(ieFinancManagementms);
                }

            }

            JSONArray deleteItem = itemInfo.getJSONArray("deleteItem");
            if (CollUtil.isNotEmpty(deleteItem)) {
                List<Integer> pkids = BeanUtil.copyToList(deleteItem, Integer.class);
                if(CollUtil.isNotEmpty(pkids)){
                    ieFinancManagementmMapper.deleteBatchIds(pkids);
                }

            }

        }
        result.put("pkid",update.getPkid());
        result.put("docno",update.getDocno());
        baseMapper.updateById(update);
        return  result;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeFinancManagements entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除融资管理主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public void deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        Integer i = baseMapper.deleteBoByIds(ids.stream().toList());
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeFinancManagementsBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeFinancManagementsBo> IeFinancManagementsBos) {
        List<IeFinancManagements> IeFinancManagementss = BeanUtil.copyToList(IeFinancManagementsBos, IeFinancManagements.class);
        return baseMapper.saveBatchCom(IeFinancManagementss);
    }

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
            //更新ie_invoices表 直接更新ie_invoices表
            auditstatus = "Y2";

            LambdaUpdateWrapper<IeFinancManagements> upw = Wrappers.lambdaUpdate(IeFinancManagements.class);
            upw.eq(IeFinancManagements::getPkid, spf.getObjid());
            upw.set(IeFinancManagements::getAuditstatus, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<IeFinancManagements> upw = Wrappers.lambdaUpdate(IeFinancManagements.class);
            upw.eq(IeFinancManagements::getPkid, spf.getObjid());
            upw.set(IeFinancManagements::getAuditstatus, auditstatus);
            return Db.update(upw);
        }

        return false;
    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        IeFinancManagementsVo ieFinancManagementsVo = this.queryById(Long.valueOf(spf.getObjid()));
        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(ieFinancManagementsVo.getAuditstatus(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }


        //更新ie_invoices表
//        LambdaUpdateWrapper<IeInvoices> upw = Wrappers.lambdaUpdate(IeInvoices.class);
//        upw.eq(IeInvoices::getInvoiceNo, spf.getObjno());
//        upw.set(IeInvoices::getAUDITSTATU, "UN");
//        Db.update(upw);
        return true;
    }
}
