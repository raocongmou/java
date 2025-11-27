package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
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
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.IeSettlementm;
import org.dromara.system.domain.IeSettlements;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.mapper.IeInvoicesMapper;
import org.dromara.system.mapper.IeJiesuanSMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeJesuanSetBo;
import org.dromara.system.domain.vo.IeJesuanSetVo;
import org.dromara.system.domain.IeJesuanSet;
import org.dromara.system.mapper.IeJesuanSetMapper;
import org.dromara.system.service.IIeJesuanSetService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.math.BigDecimal;
import java.util.*;

/**
 * 出口结算单收汇信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-20
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeJesuanSetServiceImpl extends ServiceImpl<IeJesuanSetMapper, IeJesuanSet> implements IIeJesuanSetService {

    private final IeJesuanSetMapper baseMapper;

    /**
     * 查询出口结算单收汇信息
     *
     * @param MID 主键
     * @return 出口结算单收汇信息
     */
    @Override
    public IeJesuanSetVo queryById(Long MID) {
        return baseMapper.selectVoById(MID);
    }

    /**
     * 分页查询出口结算单收汇信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口结算单收汇信息分页列表
     */
    @Override
    public TableDataInfo<IeJesuanSetVo> queryPageList(IeJesuanSetBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeJesuanSet> lqw = buildQueryWrapper(bo);
        Page<IeJesuanSetVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeJesuanSetVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口结算单收汇信息列表
     *
     * @param bo 查询条件
     * @return 出口结算单收汇信息列表
     */
    @Override
    public List<IeJesuanSetVo> queryList(IeJesuanSetBo bo) {
        LambdaQueryWrapper<IeJesuanSet> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeJesuanSet> buildQueryWrapper(IeJesuanSetBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeJesuanSet> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getMID() != null, IeJesuanSet::getMID, bo.getMID());
        lqw.eq(bo.getSID() != null, IeJesuanSet::getSID, bo.getSID());
        lqw.eq(StringUtils.isNotBlank(bo.getSettlementno()), IeJesuanSet::getSettlementno, bo.getSettlementno());
        lqw.eq(bo.getSettlementdate() != null, IeJesuanSet::getSettlementdate, bo.getSettlementdate());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), IeJesuanSet::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchangerate() != null, IeJesuanSet::getExchangerate, bo.getExchangerate());
        lqw.eq(bo.getSettlementmoney() != null, IeJesuanSet::getSettlementmoney, bo.getSettlementmoney());
        lqw.eq(bo.getAbroadcharge() != null, IeJesuanSet::getAbroadcharge, bo.getAbroadcharge());
        return lqw;
    }

    /**
     * 新增出口结算单收汇信息
     *
     * @param bo 出口结算单收汇信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeJesuanSetBo bo) {
        IeJesuanSet add = MapstructUtils.convert(bo, IeJesuanSet.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMID(add.getMID());
        }
        return flag;
    }

    /**
     * 修改出口结算单收汇信息
     *
     * @param bo 出口结算单收汇信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeJesuanSetBo bo) {
        IeJesuanSet update = MapstructUtils.convert(bo, IeJesuanSet.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeJesuanSet entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口结算单收汇信息信息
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
     * @param IeJesuanSetBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeJesuanSetBo> IeJesuanSetBos) {
        List<IeJesuanSet> IeJesuanSets = BeanUtil.copyToList(IeJesuanSetBos, IeJesuanSet.class);
        return baseMapper.saveBatchCom(IeJesuanSets);
    }

    @Autowired
    private IeInvoicesMapper ieInvoicesMapper;

    @Override
    public TableDataInfo<HashMap<String, Object>> shsdlistforadd(PageQuery pageQuery, Map<String, Object> map) {


        if (ObjectUtil.isEmpty(map.get("InvoiceNo"))) {
            throw new ServiceException("单证票据号不能为空");
        }


        //组合查询条件
        QueryWrapper<Object> qwysh = new QueryWrapper<>();
        String ysh = (String) map.get("ysh");
        if (StrUtil.isNotBlank(ysh)) {
            List<String> yshsplit = StrUtil.split(ysh, ",");
            qwysh.notIn("ie_settlements.pkid", yshsplit);

        }


        QueryWrapper<IeInvoices> qw = new QueryWrapper<>();
        qw.eq("InvoiceNo", map.get("InvoiceNo"));
        IeInvoices ieInvoices = ieInvoicesMapper.selectOne(qw);
        CommTools.clearStrBlankone(ieInvoices);
        if (ieInvoices == null) {
            return TableDataInfo.build();
        }


        Page<HashMap<String, Object>> shsdlist = baseMapper.getShsdlist(ieInvoices, pageQuery.build(), qwysh);
        CommTools.clearStrBlank(shsdlist.getRecords());
        List<HashMap<String, Object>> map1 = CollUtil.map(shsdlist.getRecords(), (obj) -> {
            Double sub = NumberUtil.sub(Convert.toDouble(obj.get("rzrmb")), Convert.toDouble(obj.get("yjsamount")));

            obj.put("rzrmb", NumberUtil.decimalFormat("#.00", obj.get("rzrmb")));
            obj.put("rzusd", NumberUtil.decimalFormat("#.00", obj.get("rzusd")));
            if(ObjectUtil.isNotEmpty(obj.get("settlementmoneystat"))){
                obj.put("settlementmoneystat", NumberUtil.decimalFormat("#.00", obj.get("settlementmoneystat")));
            }

//            if (sub <= 0.0) {
//                return null;
//            }
            HashMap<String, Object> re = baseMapper.fGetSettleamount(Convert.toStr(obj.get("pkid")));
            CommTools.clearStrBlankone(re);
            String note = "";
            //如果入账金额(原币)(ie_jesuan_set.settlementmoney)<>结算金额(原币)(ie_jesuan_set.setybamount),备注note=币别+入账金额(原币)，否则为空串
//            if (Convert.toDouble(re.get("ybamount_set")) != Convert.toDouble(obj.get("settlementmoneystat")) && ObjectUtil.isNotEmpty(re.get("currencycode")) && ObjectUtil.isNotEmpty(re.get("settlementmoneystat"))) {
//                note = StrUtil.format("{} {}", re.get("currencycode"), re.get("settlementmoneystat"));
//            }
//            if (Convert.toDouble(re.get("ybamount_set")) != 0 && ObjectUtil.isNotEmpty(re.get("currencycode")) && ObjectUtil.isNotEmpty(re.get("settlementmoney"))) {
//                note = StrUtil.format("{} {}", re.get("currencycode"), re.get("settlementmoney"));
//            }
//            obj.put("abroadcharge", 1.0000);
            obj.put("note", note);
//            obj.put("rzrmb",re.get("rmbamount"));
            obj.put("kjs", re.get("rmbamount_ye"));
            obj.put("jsyb", re.get("ybamount_ye"));  // 结算金额(原币)
            obj.put("jsusd", re.get("usdamount_ye"));  //结算金额(USD)
            obj.put("jsrmb", re.get("rmbamount_ye")); // 结算金额(RMB)
            obj.put("rmbhuilv", obj.get("abroadcharge"));

            obj.put("kjsrmb", NumberUtil.round(sub, 2)); // 可结算金额(RMB)
            obj.put("exchangerate", NumberUtil.decimalFormat("#.0000",obj.get("exchangerate")));
            obj.put("exchangeratestat", NumberUtil.decimalFormat("#.0000",obj.get("exchangeratestat")));
            return obj;
        }, true);


        return TableDataInfo.build(map1);
    }

    private final IeJiesuanSMapper jiesuanSMapper;

    @Override
    public TableDataInfo<LinkedHashMap<String, Object>> shouhuixinxi(IeJesuanSetBo bo, PageQuery pageQuery) {
        if (bo.getSID() == null) {
            throw new ServiceException("主表主键SID不能为空");
        }
        Map<String, Object> params = bo.getParams();
        int isAudit = Convert.toInt(params.get("isAudit"),0);
        LambdaQueryWrapper<IeJesuanSet> Wrapper = this.buildQueryWrapper(bo);

        IPage<IeJesuanSetVo> ieJesuanSetVoIPage = baseMapper.selectVoPage(pageQuery.build(), Wrapper);
        if (CollUtil.isEmpty(ieJesuanSetVoIPage.getRecords())) {
            ArrayList<LinkedHashMap<String, Object>> emptyarr = CollUtil.newArrayList();
            return TableDataInfo.build(emptyarr);
        }
        CommTools.clearStrBlank(ieJesuanSetVoIPage.getRecords());
        IeJiesuanSVo ieJiesuanSVo = jiesuanSMapper.queryById(bo.getSID());
        CommTools.clearStrBlankone(ieJiesuanSVo);

        List<LinkedHashMap<String, Object>> ieJesuanSetVoList = CollUtil.newArrayList();
        CollUtil.map(ieJesuanSetVoIPage.getRecords(), ieJesuanSetVo -> {

            Double kjs = this.getKjs(ieJesuanSetVo,isAudit);//可结算金额(RMB)
            Double rzrmb = NumberUtil.mul(Convert.toDouble(ieJesuanSetVo.getSettlementmoney()), Convert.toDouble(ieJesuanSetVo.getExchangerate()));
            BigDecimal roundmul = NumberUtil.round(rzrmb, 2);


//            if (ArrayUtil.contains(new String[]{"Y", "S", "Y1", "S1", "UP", "U1"}, ieJiesuanSVo.getAuditstatus())) {
//
//                kjs = Convert.toDouble(roundmul) - sumsrmbamount;
//            } else {
//                kjs = Convert.toDouble(roundmul);
//            }
            LinkedHashMap<String, Object> bean = (LinkedHashMap<String, Object>) BeanUtil.toBean(ieJesuanSetVo, LinkedHashMap.class);
            bean.put("settlementdate", DateUtil.format((Date) bean.get("settlementdate"), "yyyy-MM-dd"));
            Double abroadcharge = ObjectUtil.isEmpty(bean.get("abroadcharge")) ? 1.0000 : Convert.toDouble(bean.get("abroadcharge"));
            Double rzusd = Convert.toDouble(bean.get("settlementmoney")) / abroadcharge;
            bean.put("rzrmb", roundmul);
            bean.put("rzusd", NumberUtil.round(rzusd, 2));
            bean.put("exchangerate", NumberUtil.round(Convert.toDouble(bean.get("exchangerate")), 4));
//            ArrayUtil.indexOf(bean.get(""));
            bean.put("kjs", kjs);

            ieJesuanSetVoList.add(bean);
            return ieJesuanSetVo;
        }, true);
        CommTools.clearStrBlank(ieJesuanSetVoList);

        return TableDataInfo.build(ieJesuanSetVoList);
    }


    /**
     * 获取可结算金额RMB
     * @param ieJesuanSetVo
     * @param isAudit  是否是执行审批  1 是  0 否
     * @return
     */
    private Double getKjs(IeJesuanSetVo ieJesuanSetVo,int isAudit) {
        Long pkid = ieJesuanSetVo.getPkid();
        if (ObjectUtil.isEmpty(pkid)){
            return 0.0;
        }
        //查询ld_yjs
        Double sumsrmbamount = 0.0;
        if (isAudit == 1){
            sumsrmbamount = baseMapper.sumsrmbamountForAudit(pkid);
        }else{
            sumsrmbamount = baseMapper.sumsrmbamount(pkid);
        }
        sumsrmbamount = ObjectUtil.isEmpty(sumsrmbamount) ? 0.0 : sumsrmbamount;


        //去水单附表查询
        LambdaQueryWrapper<IeSettlementm> ieSettlementmLambdaQueryWrapper = Wrappers.lambdaQuery(IeSettlementm.class);
        ieSettlementmLambdaQueryWrapper.eq(IeSettlementm::getPkid, pkid);
        IeSettlementm ieSettlementm = Db.getOne(ieSettlementmLambdaQueryWrapper);
        Double settlementmoney = 0.0;
        if ( ObjectUtil.isNotEmpty(ieSettlementm)){
            settlementmoney = Convert.toDouble(ieSettlementm.getSettlementmoney(),0.0);
        }
        Double exchangerate = 1.0;
        //去水单主表查询
        if (ObjectUtil.isNotEmpty(ieSettlementm.getFpkid())){
            LambdaQueryWrapper<IeSettlements> slqw = Wrappers.lambdaQuery(IeSettlements.class);
            slqw.eq(IeSettlements::getPkid, ieSettlementm.getFpkid());
            IeSettlements ieSettlements = Db.getOne(slqw);
            exchangerate = ObjectUtil.isEmpty(ieSettlements)? 1.0 : Convert.toDouble(ieSettlements.getExchangerate(),1.0);
        }




        BigDecimal kjs = NumberUtil.round(settlementmoney * exchangerate - sumsrmbamount, 2);
        return Convert.toDouble(kjs,0.0);
    }

    /**
     * 添加收汇信息
     *
     * @param param
     */
    @Override
    public void add(JSONObject param, IeJiesuanSBo iejiesuanSBo) {
        JSONArray jsonArray = param.getJSONObject("IeJesuanSet").getJSONArray("insertRecords");
        List<JSONObject> newinsertarr = CollUtil.map(jsonArray, (d) -> {

            JSONObject bean = BeanUtil.toBean(d, JSONObject.class);
            bean.set("MID", null);
            bean.set("SID", iejiesuanSBo.getSID());
            return bean;
        }, true);
        List<IeJesuanSetBo> ieJesuanSetBos = BeanUtil.copyToList(newinsertarr, IeJesuanSetBo.class);
        if (CollUtil.isNotEmpty(ieJesuanSetBos)) {
            this.insertBatch(ieJesuanSetBos);
        }
    }

    @Override
    public void edit(JSONObject param, IeJiesuanSBo iejiesuanSBo) {

        this.add(param, iejiesuanSBo);

        List<IeJesuanSetBo> ieJesuanSetBosupdate = BeanUtil.copyToList(param.getJSONObject("IeJesuanSet").getJSONArray("updateRecords"), IeJesuanSetBo.class);
        if (CollUtil.isNotEmpty(ieJesuanSetBosupdate)) {
            this.updateList(ieJesuanSetBosupdate);
        }

        List<IeJesuanSetBo> ieJesuanSetBosremove = BeanUtil.copyToList(param.getJSONObject("IeJesuanSet").getJSONArray("removeRecords"), IeJesuanSetBo.class);
        if (CollUtil.isNotEmpty(ieJesuanSetBosremove)) {
            this.delList(ieJesuanSetBosremove);
        }
    }

    @Override
    public void delList(List<IeJesuanSetBo> ieJesuanSetBosremove) {
        this.deleteWithValidByIds(CollUtil.getFieldValues(ieJesuanSetBosremove, "MID", Long.class), true);
    }

    @Override
    public void updateList(List<IeJesuanSetBo> ieJesuanSetBosupdate) {
        CollUtil.map(ieJesuanSetBosupdate, ieJesuanSetBo -> {
            ieJesuanSetBo.setSID(null);
            ieJesuanSetBo.setPkid(null);
            ieJesuanSetBo.setFpkid(null);
            ieJesuanSetBo.setSettlementno(null);
            ieJesuanSetBo.setSettlementdate(null);
            ieJesuanSetBo.setCurrencycode(null);
            ieJesuanSetBo.setExchangerate(null);
            return ieJesuanSetBo;
        }, true);

        List<IeJesuanSet> convert = MapstructUtils.convert(ieJesuanSetBosupdate, IeJesuanSet.class);
        this.updateBatchById(convert);
    }


}
