package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.XmlUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.IeInvoicem;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.IePdtcodect;
import org.dromara.system.domain.IeSysRiskBasedata;
import org.dromara.system.domain.bo.IeInvoicemBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeInvoicemVo;
import org.dromara.system.mapper.IeInvoicemMapper;
import org.dromara.system.service.IIeInvoicemService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 出口单证商品明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-08
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvoicemServiceImpl implements IIeInvoicemService {

    private final IeInvoicemMapper baseMapper;


    /**
     * 查询出口单证商品明细
     *
     * @param InvoiceMId 主键
     * @return 出口单证商品明细
     */
    @Override
    public IeInvoicemVo queryById(Long InvoiceMId) {
        return baseMapper.selectVoById(InvoiceMId);
    }

    /**
     * 分页查询出口单证商品明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口单证商品明细分页列表
     */
    @Override
    public TableDataInfo<HashMap<String, Object>> queryPageList(IeInvoicemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoicem> lqw = buildQueryWrapper(bo);
        //单独加上租户
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isNotBlank(tenantId)){
            lqw.apply("IE_INVOICEM.tenant_id = {0}", tenantId);
        }else{
            throw new ServiceException("无法获取租户信息");
        }
        Page<HashMap<String, Object>> result = baseMapper.selectVoPageV(pageQuery.build(), lqw);
        List<HashMap<String, Object>> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口单证商品明细列表
     *
     * @param bo 查询条件
     * @return 出口单证商品明细列表
     */
    @Override
    public List<IeInvoicemVo> queryList(IeInvoicemBo bo) {
        LambdaQueryWrapper<IeInvoicem> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvoicem> buildQueryWrapper(IeInvoicemBo bo) {
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<IeInvoicem> lqw = Wrappers.lambdaQuery();
        if (ObjectUtil.isNotEmpty(params.get("ExcludeMid"))){
            lqw.notIn(IeInvoicem::getInvoiceMId, Convert.toList(Long.class,params.get("ExcludeMid")));
        }
        lqw.eq(bo.getInvoiceMId() != null, IeInvoicem::getInvoiceMId, bo.getInvoiceMId());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectNo()), IeInvoicem::getObjectNo, bo.getObjectNo());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IeInvoicem::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNo1()), IeInvoicem::getPdtNo1, bo.getPdtNo1());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNo()), IeInvoicem::getRefNo, bo.getRefNo());
        lqw.like(StringUtils.isNotBlank(bo.getPdtName()), IeInvoicem::getPdtName, bo.getPdtName());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNameE()), IeInvoicem::getPdtNameE, bo.getPdtNameE());
        lqw.eq(bo.getUniqueid() != null, IeInvoicem::getUniqueid, bo.getUniqueid());

        return lqw;
    }

    /**
     * 新增出口单证商品明细
     *
     * @param bo 出口单证商品明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoicemBo bo) {
        IeInvoicem add = MapstructUtils.convert(bo, IeInvoicem.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInvoiceMId(add.getInvoiceMId());
        }
        return flag;
    }

    /**
     * 修改出口单证商品明细
     *
     * @param bo 出口单证商品明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoicemBo bo) {
        IeInvoicem update = MapstructUtils.convert(bo, IeInvoicem.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoicem entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口单证商品明细信息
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

    @Autowired
    private CommFuncServiceImpl commFuncService;
    @Autowired
    private IePdtcodectServiceImpl iePdtcodectService;

    /**
     * 根据单号批量删除
     *
     * @param invoiceNos
     * @return
     */
    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoicem> qw = new QueryWrapper<>();
        qw.in("Invoiceno", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }

    @Override
    public boolean insertBatch(List<IeInvoicemBo> ieInvoicembos) {
        ArrayList<IeInvoicem> insertclasses = CollUtil.newArrayList();
        Integer count = ieInvoicembos.size();
        List<Integer> ieInvoicemidList = commFuncService.getNextObjidList("IE_INVOICEMID", count * 2);

        final Integer[] ff = {0};
        CollUtil.map(ieInvoicembos, obj -> {
            String tempContrla = StrUtil.isBlank(obj.getContrla()) ? "" : obj.getContrla();
            obj.setContrla(null);
            obj.setObjectNo("SD01");
            Object ieInvoicemid = ieInvoicemidList.get(ff[0]);
            ff[0]++;
            obj.setInvoiceMId(Convert.toLong(ieInvoicemid));
            obj.setPdtCodeC(obj.getPdtNo1());
//            if (obj.getPdtNo1() != null) {
//                IePdtcodect bclass = iePdtcodectService.getBclass(obj.getPdtNo1());
//                obj.setRefNo3(bclass.getBclass());
//                obj.setPdtNo1(this.clearStrBlank(obj.getPdtNo1()));
//            }
            obj.setPdtId(0);
            if (StrUtil.equals("1", this.checkIsJMLY(obj))){
                obj.setLicensUOM("1");
            }else{
                obj.setLicensUOM("0");
            }
            insertclasses.add(BeanUtil.toBean(obj, IeInvoicem.class));

            IeInvoicemBo clone = ObjectUtil.clone(obj);
            Object ieInvoicemidclone = ieInvoicemidList.get(ff[0]);
            ff[0]++;
            clone.setObjectNo("ED11");
            clone.setUOM1(obj.getUOMS1());
            clone.setInvoiceMId(Convert.toLong(ieInvoicemidclone));
            clone.setContrla(tempContrla);
            insertclasses.add(BeanUtil.toBean(clone, IeInvoicem.class));
            return obj;
        }, false);
        return baseMapper.insertBatch(insertclasses);
    }

    /**
     * 去除字符串中的特殊怪字符、制表符、回车、换行
     */
    private String clearStrBlank(String str) {
        if (StrUtil.isBlank(str)) {
            return "";
        }
        str = str.replaceAll("\\s*|\t|\r|\n", "");
        return str;
    }


    /**
     * 计算金额
     *
     * @param ieInvoicembos
     * @param ExchRate
     * @return
     */
    @Override
    public HashMap<String, Object> computeTotal(List<IeInvoicemBo> ieInvoicembos, Double ExchRate) {
        final BigDecimal[] total = {BigDecimal.valueOf(0.0)};
        final BigDecimal[] totala = {BigDecimal.valueOf(0.0)};
        CollUtil.map(ieInvoicembos, obj -> {
            //计算商品单项合计
//            obj.setSubPrice(NumberUtil.mul(obj.getUnitPrice(), obj.getQuatity()));
            BigDecimal div = NumberUtil.round(Convert.toDouble(obj.getSubPrice()) / ExchRate, 2);
            obj.setSubPriceA(div);
            BigDecimal div1 = NumberUtil.round(Convert.toDouble(obj.getUnitPrice()) / ExchRate, 4);
            obj.setUnitPriceA(div1);
            total[0] = NumberUtil.add(total[0], obj.getSubPrice());
            totala[0] = NumberUtil.add(totala[0], obj.getSubPriceA());
            return obj;
        }, false);

        HashMap<String, Object> mp = MapUtil.newHashMap();
        mp.put("total", total[0]);
        mp.put("totala", totala[0]);
        return mp;
    }


    /**
     * 计算所有商品的合计
     *
     * @param ieInvoices
     * @return
     */
    @Override
    public HashMap<String, Object> computeAllTotal(IeInvoices ieInvoices) {
        //更新单证信息
        QueryWrapper<IeInvoicem> qw = new QueryWrapper<>();
        qw.eq("uniqueid", ieInvoices.getInvsid());
        qw.eq("ObjectNo", "SD01");
        List<IeInvoicem> newieInvoicemslist = baseMapper.selectList(qw);
        return computeTotal(BeanUtil.copyToList(newieInvoicemslist, IeInvoicemBo.class), Convert.toDouble(ieInvoices.getExchRate()));
    }

    @Override
    public void updateList(List<IeInvoicem> ieInvoicems) {
        ArrayList<IeInvoicem> updateList = CollUtil.newArrayList();

        CollUtil.map(ieInvoicems, obj -> {
//            IePdtcodect bclass = iePdtcodectService.getBclass(obj.getPdtNo1());
//            if (obj.getPdtNo1() != null) {
//                obj.setRefNo3(bclass.getBclass());
//                obj.setPdtNo1(this.clearStrBlank(obj.getPdtNo1()));
//            }
            if (StrUtil.equals("1", this.checkIsJMLY(BeanUtil.toBean(obj, IeInvoicemBo.class)))){
                obj.setLicensUOM("1");
            }else{
                obj.setLicensUOM("0");
            }

            updateList.add(obj);
            //查询数据库相同的ED11的数据  这里可能需要先查数据库SD01数据然后再查ED11的数据
            QueryWrapper<IeInvoicem> qw = new QueryWrapper<>();
            qw.eq("Invoiceno", obj.getInvoiceno());
//            qw.eq("uniqueid", obj.getUniqueid());
            qw.eq("RefNo", obj.getRefNo());
            qw.eq("ObjectNo", "ED11");

            IeInvoicem ieInvoicemED11 = baseMapper.selectOne(qw);
            IeInvoicem clone = ObjectUtil.clone(obj);

            clone.setInvoiceMId(ieInvoicemED11.getInvoiceMId());
            clone.setObjectNo("ED11");
            clone.setUOM1(obj.getUOMS1());

            updateList.add(clone);

            return obj;
        }, false);

        baseMapper.updateBatchById(updateList);
    }

    /**
     * 重新排序
     *
     * @param ieInvoicems
     * @return
     */
    @Override
    public List<IeInvoicem> resortSort(List<IeInvoicem> ieInvoicems) {

        CollUtil.sort(ieInvoicems, (o1, o2) -> {
            return Convert.toInt(o1.getRefNo()) < Convert.toInt(o2.getRefNo()) ? -1 : StrUtil.equals(o1.getRefNo(), o2.getRefNo()) ? 0 : 1;
        });

        return ieInvoicems;
    }

    /**
     * 给ED11创建序号
     *
     * @param InvoiceNo
     */
    @Override
    public void resortContrla(String InvoiceNo) {

        QueryWrapper<IeInvoicem> qw = new QueryWrapper<>();
        qw.eq("Invoiceno", InvoiceNo);
        qw.eq("ObjectNo", "ED11");
        List<IeInvoicem> ieInvoicems = baseMapper.selectList(qw);

        if (CollUtil.isNotEmpty(ieInvoicems)) {
            ieInvoicems = this.resortSort(ieInvoicems);

            for (int i = 0; i < ieInvoicems.size(); i++) {
                ieInvoicems.get(i).setContrla(StrUtil.padPre(StrUtil.toString(i + 1), 2, '0'));
            }

            baseMapper.updateBatchById(ieInvoicems);
        }


    }

    @Override
    public void delList(List<IeInvoicemBo> ieInvoicembosDel) {
        String Invoiceno = ieInvoicembosDel.get(0).getInvoiceno();
        List<String> refNo = CollUtil.getFieldValues(ieInvoicembosDel, "RefNo", String.class);
        if (CollUtil.isEmpty(refNo)) {
            throw new ServiceException("删除的明细中缺少RefNo内容，无法删除");
        }
        QueryWrapper<IeInvoicem> qw = new QueryWrapper<>();
        qw.eq("Invoiceno", Invoiceno);
        qw.in("RefNo", refNo);
        baseMapper.delete(qw);

    }

    /**
     * 编辑单据时调用的方法
     */
    @Override
    public void edit(JSONObject param, IeInvoicesBo ieInvoicesBo, IeInvoices oldieInvoices) {
        //更新商品明细
        JSONArray updateRecords = param.getJSONObject("IeInvoicem").getJSONArray("updateRecords");


        if (CollUtil.isNotEmpty(updateRecords)) {

            List<IeInvoicemBo> ieInvoicembos_update = BeanUtil.copyToList(updateRecords, IeInvoicemBo.class);

            CollUtil.map(ieInvoicembos_update, obj -> {

                obj.setUniqueid(oldieInvoices.getInvsid());
                return obj;
            }, false);
//            List<IeInvoicemBo> ieInvoicemBos = CollUtil.newArrayList(BeanUtil.toBean(ieInvoicembos_update, IeInvoicemBo.class));
            this.computeTotal(ieInvoicembos_update, Convert.toDouble(ieInvoicesBo.getExchRate()));

            this.updateList(BeanUtil.copyToList(ieInvoicembos_update, IeInvoicem.class));
        }


        //插入商品明细
        JSONArray insertRecords = param.getJSONObject("IeInvoicem").getJSONArray("insertRecords");


        if (CollUtil.isNotEmpty(insertRecords)) {
            List<IeInvoicemBo> ieInvoicembos_insert = BeanUtil.copyToList(insertRecords, IeInvoicemBo.class);
            CollUtil.map(ieInvoicembos_insert, obj -> {
                obj.setInvoiceno(ieInvoicesBo.getInvoiceNo());
                obj.setUniqueid(Long.valueOf(ieInvoicesBo.getInvsid()));
                return obj;
            }, false);
            this.computeTotal(ieInvoicembos_insert, Convert.toDouble(ieInvoicesBo.getExchRate()));
            this.insertBatch(ieInvoicembos_insert);
        }


        //删除商品明细
        JSONArray removeRecords = param.getJSONObject("IeInvoicem").getJSONArray("removeRecords");

        if (CollUtil.isNotEmpty(removeRecords)) {
            List<IeInvoicemBo> ieInvoicembos_del = BeanUtil.copyToList(removeRecords, IeInvoicemBo.class);
            this.delList(ieInvoicembos_del);
        }



        //让数据库触发器来实现 TOdo 暂时让前端计算，后端保存

//        this.computeAllTotal(BeanUtil.toBean(ieInvoicesBo,IeInvoices.class));
        if (CollUtil.isNotEmpty(removeRecords) || CollUtil.isNotEmpty(insertRecords) || CollUtil.isNotEmpty(updateRecords)) {
            this.resortContrla(ieInvoicesBo.getInvoiceNo());
        }

    }

    /**
     * 获取PDF数据
     *
     * @param map
     * @return
     */
    @Override
    public HashMap<String, Object> getPDFdata(Map<String, String> map) {
        HashMap<String, Object> res = MapUtil.newHashMap();
        QueryWrapper<IeInvoicem> qw = new QueryWrapper<>();
        qw.eq("Invoiceno", map.get("InvoiceNo"));
        qw.eq("ObjectNo", "SD01");
        List<IeInvoicem> ieInvoicems = baseMapper.selectList(qw);
        ieInvoicems.sort(Comparator.comparingInt(ie -> Convert.toInt(ie.getRefNo(),0)));
        List<IeInvoicemVo> ieInvoicemVos = BeanUtil.copyToList(ieInvoicems, IeInvoicemVo.class);
        if (CollUtil.isNotEmpty(ieInvoicemVos)) {
            CommTools.clearStrBlank(ieInvoicemVos);
            final Double[] GrossWeighSum = {0.00};
            final Double[] NetWeighSum = {0.00};
            final Double[] VolumeSum = {0.00};
            final Double[] PiecesSum = {0.00};
            final Integer[] index = {1};
            final Double[] SubPriceTotal = {0.00};
            CollUtil.map(ieInvoicemVos, (v) -> {
                if (ObjectUtil.isEmpty(v.getUOM())){
                    v.setUOM("");
//                    throw new ServiceException("商品单位不能为空");
                }
                if (ObjectUtil.isEmpty(v.getUOM1())){
//                    throw new ServiceException("包装单位不能为空");
                    v.setUOM1("");
                }
                if (ObjectUtil.isNotEmpty(v.getDecelements())){
                    v.setDecelements(XmlUtil.escape(v.getDecelements()));
                }

                if (ObjectUtil.isNotEmpty(v.getDecelementsprint())){
                    v.setDecelementsprint(XmlUtil.escape(v.getDecelementsprint()));
                }


                v.setAuom(v.getUOM());
                v.setAuoms(v.getUOMS());
                v.setAuoms1(v.getUOMS1());
                v.setAuom1(v.getUOM1());
                v.setXianghao(Convert.toStr(index[0]));
                index[0]++;
                GrossWeighSum[0] += Convert.toDouble(v.getGrossWeighSum());
                NetWeighSum[0] += Convert.toDouble(v.getNetWeighSum());
                VolumeSum[0] += Convert.toDouble(v.getVolumeSum());
                PiecesSum[0] += Convert.toDouble(v.getPieces());
                SubPriceTotal[0] += Convert.toDouble(v.getSubPrice());
                return v;
            }, true);
            Map<String, BigDecimal> collect = ieInvoicemVos.stream().filter(vo -> ObjectUtil.isNotEmpty(vo.getUOM())).collect(Collectors.groupingBy(
                IeInvoicemVo::getUOM,
                Collectors.reducing(BigDecimal.ZERO, IeInvoicemVo::getQuatity, BigDecimal::add)
            ));
            ArrayList<HashMap<String, Object>> collectarr = CollUtil.newArrayList();
            if (CollUtil.isNotEmpty(collect)){
                MapUtil.map(collect, (k, v) -> {
                    HashMap<String, Object> temp = MapUtil.newHashMap();

                    temp.put("a", Convert.toStr(k));
                    temp.put("b", Convert.toDouble(v));
                    collectarr.add(temp);
                    return null;
                });
            }
            //循环ieInvoicemVos，检查 uoms1 是否为空，如果为空，返回异常，提示uoms1不能为空
            if (CollUtil.isNotEmpty(ieInvoicemVos)) {
                for (IeInvoicemVo ieInvoicemVo : ieInvoicemVos) {
                    if (ObjectUtil.isEmpty(ieInvoicemVo.getUOMS1())){
                        throw new ServiceException("单位复数不能为空");
                    }
                }

            }
            //uoms1 的统计
            Map<String, BigDecimal> collectuoms1 = ieInvoicemVos.stream().filter(vo -> ObjectUtil.isNotEmpty(vo.getUOM())).collect(Collectors.groupingBy(
                IeInvoicemVo::getUOMS1,
                Collectors.reducing(BigDecimal.ZERO, IeInvoicemVo::getPieces, BigDecimal::add)
            ));

            ArrayList<HashMap<String, Object>> collectuoms1arr = CollUtil.newArrayList();
            if (CollUtil.isNotEmpty(collectuoms1)){
                MapUtil.map(collectuoms1, (k, v) -> {
                    HashMap<String, Object> temp = MapUtil.newHashMap();

                    temp.put("a", Convert.toStr(k));
                    temp.put("b", Convert.toDouble(v));
                    collectuoms1arr.add(temp);
                    return null;
                });
            }

            res.put("ieInvoicemVos", ieInvoicemVos);
            res.put("collectarr", collectarr);
            res.put("collectuoms1arr", collectuoms1arr);
            res.put("GrossWeighSumtotal", NumberUtil.round(GrossWeighSum[0],2));
            res.put("NetWeighSumtotal", NumberUtil.round(NetWeighSum[0],2));
            res.put("VolumeSumtotal", NumberUtil.round(VolumeSum[0],2));
            res.put("Piecestotal", PiecesSum[0]);
            res.put("SubPricetotal", SubPriceTotal[0]);
        }

        return res;
    }

    /**
     * 统一跟新商品的美元价格
     *
     * @param param
     * @return
     */
    @Override
    public int updateInvoiceMPrice(JSONObject param) {
        IeInvoicesBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicesBo.class);
        IeInvoicemBo bo = new IeInvoicemBo();
        bo.setInvoiceno(ieInvoicesBo.getInvoiceNo());
        LambdaQueryWrapper<IeInvoicem> lqw = this.buildQueryWrapper(bo);
        List<IeInvoicem> ieInvoicems = baseMapper.selectList(lqw);
        if (CollUtil.isEmpty(ieInvoicems)){
            return 0;
        }
        List<IeInvoicemBo> ieInvoicemBos = BeanUtil.copyToList(ieInvoicems, IeInvoicemBo.class);
        this.computeTotal(ieInvoicemBos, Convert.toDouble(ieInvoicesBo.getExchRate()));
        return baseMapper.updateBatchById(BeanUtil.copyToList(ieInvoicemBos, IeInvoicem.class)) ? 1 : 0;
    }

    /**
     * 涉及军民两用物资检查
     * @param bo
     * @return
     */
    @Override
    public String checkIsJMLY(IeInvoicemBo bo) {
        if (StrUtil.isNotBlank(bo.getPdtNo1())){
            //校验SQL：Select Count(*) Into :ll_count From ie_sys_risk_basedata Where reftype = 'JMLY' And refcode = :ls_tmp And isnull(useflag,0) = 1，如果大于0
            LambdaQueryWrapper<IeSysRiskBasedata> risklqw = Wrappers.lambdaQuery(IeSysRiskBasedata.class);
            risklqw.eq(IeSysRiskBasedata::getReftype, "JMLY")
                .eq(IeSysRiskBasedata::getUseflag, 1)
                .eq(IeSysRiskBasedata::getRefcode, bo.getPdtNo1());

            long risklqwtcount = Db.count(risklqw);
            if (risklqwtcount > 0) {
                return "1";
            }
        }
        return "0";
    }


}
