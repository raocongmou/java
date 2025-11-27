package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeJesuanPay;
import org.dromara.system.domain.bo.IeJesuanPayBo;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.system.domain.vo.IeJesuanPayVo;
import org.dromara.system.mapper.IeJesuanPayMapper;
import org.dromara.system.service.IIeJesuanPayService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 出口结算单付款信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-20
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeJesuanPayServiceImpl extends ServiceImpl<IeJesuanPayMapper, IeJesuanPay> implements IIeJesuanPayService {

    private final IeJesuanPayMapper baseMapper;

    /**
     * 查询出口结算单付款信息
     *
     * @param MID 主键
     * @return 出口结算单付款信息
     */
    @Override
    public IeJesuanPayVo queryById(Long MID){
        return baseMapper.selectVoById(MID);
    }

    /**
     * 分页查询出口结算单付款信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口结算单付款信息分页列表
     */
    @Override
    public TableDataInfo<IeJesuanPayVo> queryPageList(IeJesuanPayBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeJesuanPay> lqw = buildQueryWrapper(bo);
        Page<IeJesuanPayVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeJesuanPayVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口结算单付款信息列表
     *
     * @param bo 查询条件
     * @return 出口结算单付款信息列表
     */
    @Override
    public List<IeJesuanPayVo> queryList(IeJesuanPayBo bo) {
        LambdaQueryWrapper<IeJesuanPay> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeJesuanPay> buildQueryWrapper(IeJesuanPayBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeJesuanPay> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getMID() != null, IeJesuanPay::getMID, bo.getMID());
        lqw.eq(bo.getSID() != null, IeJesuanPay::getSID, bo.getSID());
        lqw.eq(StringUtils.isNotBlank(bo.getPayno()), IeJesuanPay::getPayno, bo.getPayno());
        lqw.eq(bo.getDuepaydate() != null, IeJesuanPay::getDuepaydate, bo.getDuepaydate());
        lqw.like(StringUtils.isNotBlank(bo.getRcvconame()), IeJesuanPay::getRcvconame, bo.getRcvconame());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), IeJesuanPay::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate() != null, IeJesuanPay::getExchrate, bo.getExchrate());
        return lqw;
    }

    /**
     * 新增出口结算单付款信息
     *
     * @param bo 出口结算单付款信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeJesuanPayBo bo) {
        IeJesuanPay add = MapstructUtils.convert(bo, IeJesuanPay.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMID(add.getMID());
        }
        return flag;
    }

    /**
     * 修改出口结算单付款信息
     *
     * @param bo 出口结算单付款信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeJesuanPayBo bo) {
        IeJesuanPay update = MapstructUtils.convert(bo, IeJesuanPay.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeJesuanPay entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口结算单付款信息信息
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
     * @param IeJesuanPayBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeJesuanPayBo> IeJesuanPayBos) {
        List<IeJesuanPay> IeJesuanPays = BeanUtil.copyToList(IeJesuanPayBos, IeJesuanPay.class);

//        return baseMapper.insertBatch(IeJesuanPays);
        return baseMapper.saveBatchCom(IeJesuanPays);
    }

    @Override
    public void add(JSONObject param, IeJiesuanSBo iejiesuanSBo) {
        JSONArray jsonArray = param.getJSONObject("IeJesuanPay").getJSONArray("insertRecords");
        List<JSONObject> newinsertarr = CollUtil.map(jsonArray, (d) -> {

            JSONObject bean = BeanUtil.toBean(d, JSONObject.class);
            bean.set("MID", null);
            bean.set("SID", iejiesuanSBo.getSID());
            return bean;
        }, true);

        List<IeJesuanPayBo> ieJesuanPayBos = BeanUtil.copyToList(newinsertarr, IeJesuanPayBo.class);
        if (CollUtil.isNotEmpty(ieJesuanPayBos)) {
            this.insertBatch(ieJesuanPayBos);
        }


    }
    @Override
    public void edit(JSONObject param, IeJiesuanSBo iejiesuanSBo) {
        this.add(param,iejiesuanSBo);

        List<IeJesuanPayBo> ieJesuanPayBosupdate = BeanUtil.copyToList(param.getJSONObject("IeJesuanPay").getJSONArray("updateRecords"), IeJesuanPayBo.class);
        if (CollUtil.isNotEmpty(ieJesuanPayBosupdate)) {
            this.updateList(ieJesuanPayBosupdate);
        }

        List<IeJesuanPayBo> ieJesuanPayBosremove = BeanUtil.copyToList(param.getJSONObject("IeJesuanPay").getJSONArray("removeRecords"), IeJesuanPayBo.class);
        if (CollUtil.isNotEmpty(ieJesuanPayBosremove)) {
            this.delList(ieJesuanPayBosremove);
        }
    }
    @Override
    public void delList(List<IeJesuanPayBo> ieJesuanPayBosremove) {
        this.deleteWithValidByIds(CollUtil.getFieldValues(ieJesuanPayBosremove, "MID", Long.class), true);
    }
    @Override
    public void updateList(List<IeJesuanPayBo> ieJesuanPayBosupdate) {
        CollUtil.map(ieJesuanPayBosupdate, IeJesuanPay -> {
            IeJesuanPay.setSID(null);
            IeJesuanPay.setPaymentMID(null);
            IeJesuanPay.setPayno(null);
            IeJesuanPay.setDuepaydate(null);
            IeJesuanPay.setCurrencycode(null);
            IeJesuanPay.setExchrate(null);
            return IeJesuanPay;
        },true);

        List<IeJesuanPay> convert = MapstructUtils.convert(ieJesuanPayBosupdate, IeJesuanPay.class);
        this.updateBatchById(convert);
    }
}
