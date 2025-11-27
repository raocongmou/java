package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeInvoicempendingBo;
import org.dromara.system.domain.vo.IeInvoicempendingVo;
import org.dromara.system.mapper.IeInvoicempendingMapper;
import org.dromara.system.service.IIeInvoicempendingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.math.BigDecimal;
import java.util.*;

/**
 * 单证受理商品Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-01
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvoicempendingServiceImpl extends ServiceImpl<IeInvoicempendingMapper, IeInvoicempending> implements IIeInvoicempendingService {

    private final IeInvoicempendingMapper baseMapper;
    @Autowired
    private CommFuncServiceImpl commFuncService;

    /**
     * 查询单证受理商品
     *
     * @param InvoiceMId 主键
     * @return 单证受理商品
     */
    @Override
    public IeInvoicempendingVo queryById(Long InvoiceMId){
        return baseMapper.selectVoById(InvoiceMId);
    }

    /**
     * 分页查询单证受理商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理商品分页列表
     */
    @Override
    public TableDataInfo<IeInvoicempendingVo> queryPageList(IeInvoicempendingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoicempending> lqw = buildQueryWrapper(bo);
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isNotBlank(tenantId)){
            lqw.apply("imv.tenant_id = {0}", tenantId);
        }else{
            throw new ServiceException("无法获取租户信息");
        }
        Page<IeInvoicempendingVo> result = baseMapper.selectVoPageV(pageQuery.build(), lqw);
        List<IeInvoicempendingVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);

        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的单证受理商品列表
     *
     * @param bo 查询条件
     * @return 单证受理商品列表
     */
    @Override
    public List<IeInvoicempendingVo> queryList(IeInvoicempendingBo bo) {
        LambdaQueryWrapper<IeInvoicempending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvoicempending> buildQueryWrapper(IeInvoicempendingBo bo) {
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<IeInvoicempending> lqw = Wrappers.lambdaQuery();
        if (ObjectUtil.isNotEmpty(params.get("ExcludeMid"))){
            lqw.notIn(IeInvoicempending::getInvoiceMId, Convert.toList(Long.class,params.get("ExcludeMid")));
        }
        lqw.eq(bo.getInvoiceMId() != null, IeInvoicempending::getInvoiceMId, bo.getInvoiceMId());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectNo()), IeInvoicempending::getObjectNo, bo.getObjectNo());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IeInvoicempending::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNo1()), IeInvoicempending::getPdtNo1, bo.getPdtNo1());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNo()), IeInvoicempending::getRefNo, bo.getRefNo());
        lqw.like(StringUtils.isNotBlank(bo.getPdtName()), IeInvoicempending::getPdtName, bo.getPdtName());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNameE()), IeInvoicempending::getPdtNameE, bo.getPdtNameE());
        lqw.eq(bo.getUniqueid() != null, IeInvoicempending::getUniqueid, bo.getUniqueid());
        return lqw;
    }

    /**
     * 新增单证受理商品
     *
     * @param bo 单证受理商品
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoicempendingBo bo) {
        IeInvoicempending add = MapstructUtils.convert(bo, IeInvoicempending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInvoiceMId(add.getInvoiceMId());
        }
        return flag;
    }

    /**
     * 修改单证受理商品
     *
     * @param bo 单证受理商品
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoicempendingBo bo) {
        IeInvoicempending update = MapstructUtils.convert(bo, IeInvoicempending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoicempending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单证受理商品信息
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
     * @param IeInvoicempendingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeInvoicempendingBo> IeInvoicempendingBos) {
        ArrayList<IeInvoicempending> insertclasses = CollUtil.newArrayList();
        Integer count = IeInvoicempendingBos.size();
        List<Integer> ieInvoicemidList = commFuncService.getNextObjidList("IE_INVOICEMID", count * 2);
        final Integer[] ff = {0};
        CollUtil.map(IeInvoicempendingBos, obj -> {
            String tempContrla = StrUtil.isBlank(obj.getContrla()) ? "" : obj.getContrla();
            obj.setContrla(null);
            obj.setObjectNo("SD01");
            Object ieInvoicemid = ieInvoicemidList.get(ff[0]);
            ff[0]++;
            obj.setInvoiceMId(Convert.toLong(ieInvoicemid));
            obj.setPdtCodeC(obj.getPdtNo1());
            obj.setPdtId(0L);

            insertclasses.add(BeanUtil.toBean(obj, IeInvoicempending.class));

            IeInvoicempendingBo clone = ObjectUtil.clone(obj);
            Object ieInvoicemidclone = ieInvoicemidList.get(ff[0]);
            ff[0]++;
            clone.setObjectNo("ED11");
            clone.setUOM1(obj.getUOMS1());
            clone.setInvoiceMId(Convert.toLong(ieInvoicemidclone));
            clone.setContrla(tempContrla);
            insertclasses.add(BeanUtil.toBean(clone, IeInvoicempending.class));
            return obj;
        }, false);
        return baseMapper.insertBatch(insertclasses);
    }
    /**
     * 计算金额
     *
     * @param ieInvoicempendingbos
     * @param ExchRate
     * @return
     */
    @Override
    public HashMap<String, Object> computeTotal(List<IeInvoicempendingBo> ieInvoicempendingbos, Double ExchRate) {
        final BigDecimal[] total = {BigDecimal.valueOf(0.0)};
        final BigDecimal[] totala = {BigDecimal.valueOf(0.0)};
        CollUtil.map(ieInvoicempendingbos, obj -> {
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
     * 统一跟新商品的美元价格
     *
     * @param param
     * @return
     */
    @Override
    public int updateInvoiceMPrice(JSONObject param) {
        IeInvoicespendingBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicespendingBo.class);
        IeInvoicempendingBo bo = new IeInvoicempendingBo();
        bo.setInvoiceno(ieInvoicesBo.getInvoiceNo());
        LambdaQueryWrapper<IeInvoicempending> lqw = this.buildQueryWrapper(bo);
        List<IeInvoicempending> ieInvoicems = baseMapper.selectList(lqw);
        if (CollUtil.isEmpty(ieInvoicems)){
            return 0;
        }
        List<IeInvoicempendingBo> ieInvoicemBos = BeanUtil.copyToList(ieInvoicems, IeInvoicempendingBo.class);
        this.computeTotal(ieInvoicemBos, Convert.toDouble(ieInvoicesBo.getExchRate()));
        return baseMapper.updateBatchById(BeanUtil.copyToList(ieInvoicemBos, IeInvoicempending.class)) ? 1 : 0;
    }


    /**
     * 编辑单据时调用的方法
     */
    @Override
    public void edit(JSONObject param, IeInvoicespendingBo ieInvoicesBo, IeInvoicespending oldieInvoices) {
        //更新商品明细
        JSONArray updateRecords = param.getJSONObject("IeInvoicem").getJSONArray("updateRecords");


        if (CollUtil.isNotEmpty(updateRecords)) {

            List<IeInvoicempendingBo> ieInvoicembos_update = BeanUtil.copyToList(updateRecords, IeInvoicempendingBo.class);

            CollUtil.map(ieInvoicembos_update, obj -> {

                obj.setUniqueid(oldieInvoices.getInvsid());
                return obj;
            }, false);
//            List<IeInvoicemBo> ieInvoicemBos = CollUtil.newArrayList(BeanUtil.toBean(ieInvoicembos_update, IeInvoicemBo.class));
            this.computeTotal(ieInvoicembos_update, Convert.toDouble(ieInvoicesBo.getExchRate()));

            this.updateList(BeanUtil.copyToList(ieInvoicembos_update, IeInvoicempending.class));
        }


        //插入商品明细
        JSONArray insertRecords = param.getJSONObject("IeInvoicem").getJSONArray("insertRecords");


        if (CollUtil.isNotEmpty(insertRecords)) {
            List<IeInvoicempendingBo> ieInvoicembos_insert = BeanUtil.copyToList(insertRecords, IeInvoicempendingBo.class);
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
            List<IeInvoicempendingBo> ieInvoicembos_del = BeanUtil.copyToList(removeRecords, IeInvoicempendingBo.class);
            this.delList(ieInvoicembos_del);
        }


        //让数据库触发器来实现 TOdo 暂时让前端计算，后端保存

//        this.computeAllTotal(BeanUtil.toBean(ieInvoicesBo,IeInvoices.class));
        if (CollUtil.isNotEmpty(removeRecords) || CollUtil.isNotEmpty(insertRecords) || CollUtil.isNotEmpty(updateRecords)) {
            this.resortContrla(ieInvoicesBo.getInvoiceNo());
        }

    }



    /**
     * 给ED11创建序号
     *
     * @param InvoiceNo
     */
    @Override
    public void resortContrla(String InvoiceNo) {

        QueryWrapper<IeInvoicempending> qw = new QueryWrapper<>();
        qw.eq("Invoiceno", InvoiceNo);
        qw.eq("ObjectNo", "ED11");
        List<IeInvoicempending> ieInvoicems = baseMapper.selectList(qw);

        if (CollUtil.isNotEmpty(ieInvoicems)) {
            ieInvoicems = this.resortSort(ieInvoicems);

            for (int i = 0; i < ieInvoicems.size(); i++) {
                ieInvoicems.get(i).setContrla(StrUtil.padPre(StrUtil.toString(i + 1), 2, '0'));
            }

            baseMapper.updateBatchById(ieInvoicems);
        }


    }

    /**
     * 重新排序
     *
     * @param ieInvoicems
     * @return
     */
    @Override
    public List<IeInvoicempending> resortSort(List<IeInvoicempending> ieInvoicems) {

        CollUtil.sort(ieInvoicems, (o1, o2) -> {
            return Convert.toInt(o1.getRefNo()) < Convert.toInt(o2.getRefNo()) ? -1 : StrUtil.equals(o1.getRefNo(), o2.getRefNo()) ? 0 : 1;
        });

        return ieInvoicems;
    }

    @Override
    public void delList(List<IeInvoicempendingBo> ieInvoicembosDel) {
        String Invoiceno = ieInvoicembosDel.get(0).getInvoiceno();
        List<String> refNo = CollUtil.getFieldValues(ieInvoicembosDel, "RefNo", String.class);
        if (CollUtil.isEmpty(refNo)) {
            throw new ServiceException("删除的明细中缺少RefNo内容，无法删除");
        }
        QueryWrapper<IeInvoicempending> qw = new QueryWrapper<>();
        qw.eq("Invoiceno", Invoiceno);
        qw.in("RefNo", refNo);
        baseMapper.delete(qw);

    }

    @Override
    public void updateList(List<IeInvoicempending> ieInvoicems) {
        ArrayList<IeInvoicempending> updateList = CollUtil.newArrayList();

        CollUtil.map(ieInvoicems, obj -> {


            updateList.add(obj);
            //查询数据库相同的ED11的数据  这里可能需要先查数据库SD01数据然后再查ED11的数据
            QueryWrapper<IeInvoicempending> qw = new QueryWrapper<>();
            qw.eq("Invoiceno", obj.getInvoiceno());
//            qw.eq("uniqueid", obj.getUniqueid());
            qw.eq("RefNo", obj.getRefNo());
            qw.eq("ObjectNo", "ED11");

            IeInvoicempending ieInvoicemED11 = baseMapper.selectOne(qw);
            IeInvoicempending clone = ObjectUtil.clone(obj);

            clone.setInvoiceMId(ieInvoicemED11.getInvoiceMId());
            clone.setObjectNo("ED11");
            clone.setUOM1(obj.getUOMS1());

            updateList.add(clone);

            return obj;
        }, false);

        baseMapper.updateBatchById(updateList);


    }

    /**
     * 根据单号批量删除
     *
     * @param invoiceNos
     * @return
     */
    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoicempending> qw = new QueryWrapper<>();
        qw.in("Invoiceno", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }

    @Override
    public List<IeInvoicempending> getInvomList(String invoiceNo) {
        LambdaQueryWrapper<IeInvoicempending> law = Wrappers.lambdaQuery(IeInvoicempending.class);
        law.eq(IeInvoicempending::getInvoiceno, invoiceNo);
        law.eq(IeInvoicempending::getObjectNo, "SD01");
        List<IeInvoicempending> res = baseMapper.selectList(law);

        return res;
    }

}
