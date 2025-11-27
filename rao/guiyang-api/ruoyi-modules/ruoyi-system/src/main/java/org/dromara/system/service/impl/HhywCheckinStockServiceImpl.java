package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HhywCheckoutDetail;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywCheckinStockBo;
import org.dromara.system.domain.vo.HhywCheckinStockVo;
import org.dromara.system.domain.HhywCheckinStock;
import org.dromara.system.mapper.HhywCheckinStockMapper;
import org.dromara.system.service.IHhywCheckinStockService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 入库单辅助Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-03
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywCheckinStockServiceImpl extends ServiceImpl<HhywCheckinStockMapper, HhywCheckinStock> implements IHhywCheckinStockService {

    private final HhywCheckinStockMapper baseMapper;

    /**
     * 查询入库单辅助
     *
     * @param pkid 主键
     * @return 入库单辅助
     */
    @Override
    public HhywCheckinStockVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询入库单辅助列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 入库单辅助分页列表
     */
    @Override
    public TableDataInfo<HhywCheckinStockVo> queryPageList(HhywCheckinStockBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywCheckinStock> lqw = buildQueryWrapper(bo);
        Page<HhywCheckinStockVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywCheckinStockVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的入库单辅助列表
     *
     * @param bo 查询条件
     * @return 入库单辅助列表
     */
    @Override
    public List<HhywCheckinStockVo> queryList(HhywCheckinStockBo bo) {
        LambdaQueryWrapper<HhywCheckinStock> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywCheckinStock> buildQueryWrapper(HhywCheckinStockBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywCheckinStock> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywCheckinStock::getPkid, bo.getPkid());
        lqw.eq(bo.getWarehsid() != null, HhywCheckinStock::getWarehsid, bo.getWarehsid());
        lqw.eq(bo.getWarehsmid() != null, HhywCheckinStock::getWarehsmid, bo.getWarehsmid());
        lqw.eq(bo.getWarehsno() != null, HhywCheckinStock::getWarehsno, bo.getWarehsno());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehscode()), HhywCheckinStock::getWarehscode, bo.getWarehscode());
        lqw.eq(StringUtils.isNotBlank(bo.getWarelocno()), HhywCheckinStock::getWarelocno, bo.getWarelocno());
        lqw.eq(bo.getPdtid() != null, HhywCheckinStock::getPdtid, bo.getPdtid());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtno1()), HhywCheckinStock::getPdtno1, bo.getPdtno1());
        lqw.eq(StringUtils.isNotBlank(bo.getLotno()), HhywCheckinStock::getLotno, bo.getLotno());
        lqw.eq(bo.getRkFlag() != null, HhywCheckinStock::getRkFlag, bo.getRkFlag());
        lqw.eq(bo.getYsFlag() != null, HhywCheckinStock::getYsFlag, bo.getYsFlag());
        lqw.eq(bo.getYsDate() != null, HhywCheckinStock::getYsDate, bo.getYsDate());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywCheckinStock::getObjectno, bo.getObjectno());
        lqw.eq(bo.getOrdermid() != null, HhywCheckinStock::getOrdermid, bo.getOrdermid());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), HhywCheckinStock::getOrderno, bo.getOrderno());
        lqw.eq(bo.getImpordersid() != null, HhywCheckinStock::getImpordersid, bo.getImpordersid());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), HhywCheckinStock::getInvoiceno, bo.getInvoiceno());
        lqw.eq(bo.getImpnoticsid() != null, HhywCheckinStock::getImpnoticsid, bo.getImpnoticsid());
        lqw.eq(bo.getImpnoticmid() != null, HhywCheckinStock::getImpnoticmid, bo.getImpnoticmid());
        lqw.eq(bo.getDeptid() != null, HhywCheckinStock::getDeptid, bo.getDeptid());
        lqw.eq(bo.getEmpid() != null, HhywCheckinStock::getEmpid, bo.getEmpid());
        lqw.eq(bo.getUomrate() != null, HhywCheckinStock::getUomrate, bo.getUomrate());
        lqw.eq(bo.getCbj() != null, HhywCheckinStock::getCbj, bo.getCbj());
        lqw.eq(bo.getBhscbj() != null, HhywCheckinStock::getBhscbj, bo.getBhscbj());
        lqw.eq(StringUtils.isNotBlank(bo.getUom()), HhywCheckinStock::getUom, bo.getUom());
        lqw.eq(bo.getAmountps() != null, HhywCheckinStock::getAmountps, bo.getAmountps());
        lqw.eq(bo.getYrkSl() != null, HhywCheckinStock::getYrkSl, bo.getYrkSl());
        lqw.eq(bo.getYrkJs() != null, HhywCheckinStock::getYrkJs, bo.getYrkJs());
        lqw.eq(bo.getSrkSl() != null, HhywCheckinStock::getSrkSl, bo.getSrkSl());
        lqw.eq(bo.getSrkJs() != null, HhywCheckinStock::getSrkJs, bo.getSrkJs());
        lqw.eq(bo.getPkSl() != null, HhywCheckinStock::getPkSl, bo.getPkSl());
        lqw.eq(bo.getPkJs() != null, HhywCheckinStock::getPkJs, bo.getPkJs());
        lqw.eq(bo.getPkSl1() != null, HhywCheckinStock::getPkSl1, bo.getPkSl1());
        lqw.eq(bo.getPkJs1() != null, HhywCheckinStock::getPkJs1, bo.getPkJs1());
        lqw.eq(bo.getCkysSl() != null, HhywCheckinStock::getCkysSl, bo.getCkysSl());
        lqw.eq(bo.getCkysJs() != null, HhywCheckinStock::getCkysJs, bo.getCkysJs());
        lqw.eq(bo.getCkysSl1() != null, HhywCheckinStock::getCkysSl1, bo.getCkysSl1());
        lqw.eq(bo.getCkysJs1() != null, HhywCheckinStock::getCkysJs1, bo.getCkysJs1());
        lqw.eq(bo.getJySl() != null, HhywCheckinStock::getJySl, bo.getJySl());
        lqw.eq(bo.getJyJs() != null, HhywCheckinStock::getJyJs, bo.getJyJs());
        lqw.eq(bo.getYdSl() != null, HhywCheckinStock::getYdSl, bo.getYdSl());
        lqw.eq(bo.getYdJs() != null, HhywCheckinStock::getYdJs, bo.getYdJs());
        lqw.eq(bo.getYdSl1() != null, HhywCheckinStock::getYdSl1, bo.getYdSl1());
        lqw.eq(bo.getYdJs1() != null, HhywCheckinStock::getYdJs1, bo.getYdJs1());
        lqw.eq(bo.getKydSl() != null, HhywCheckinStock::getKydSl, bo.getKydSl());
        lqw.eq(bo.getKydJs() != null, HhywCheckinStock::getKydJs, bo.getKydJs());
        lqw.eq(StringUtils.isNotBlank(bo.getWareloc()), HhywCheckinStock::getWareloc, bo.getWareloc());
        lqw.eq(bo.getOriginalsid() != null, HhywCheckinStock::getOriginalsid, bo.getOriginalsid());
        lqw.eq(bo.getOriginalid() != null, HhywCheckinStock::getOriginalid, bo.getOriginalid());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywCheckinStock::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywCheckinStock::getCurrencycode, bo.getCurrencycode());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode1()), HhywCheckinStock::getCurrencycode1, bo.getCurrencycode1());
        lqw.eq(bo.getExchrate() != null, HhywCheckinStock::getExchrate, bo.getExchrate());
        lqw.eq(bo.getKpSl() != null, HhywCheckinStock::getKpSl, bo.getKpSl());
        lqw.eq(bo.getKpAmount() != null, HhywCheckinStock::getKpAmount, bo.getKpAmount());
        lqw.eq(bo.getFee() != null, HhywCheckinStock::getFee, bo.getFee());
        lqw.eq(StringUtils.isNotBlank(bo.getTradetype()), HhywCheckinStock::getTradetype, bo.getTradetype());
        lqw.eq(bo.getFlag1() != null, HhywCheckinStock::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag6() != null, HhywCheckinStock::getFlag6, bo.getFlag6());
        lqw.eq(bo.getFinishdate() != null, HhywCheckinStock::getFinishdate, bo.getFinishdate());
        lqw.eq(bo.getKphxSl() != null, HhywCheckinStock::getKphxSl, bo.getKphxSl());
        lqw.eq(bo.getKphxAmount() != null, HhywCheckinStock::getKphxAmount, bo.getKphxAmount());
        lqw.eq(bo.getKphxAmountnt() != null, HhywCheckinStock::getKphxAmountnt, bo.getKphxAmountnt());
        lqw.eq(bo.getKphxTaxamount() != null, HhywCheckinStock::getKphxTaxamount, bo.getKphxTaxamount());
        lqw.eq(bo.getRkdate() != null, HhywCheckinStock::getRkdate, bo.getRkdate());
        lqw.eq(bo.getXskpSl() != null, HhywCheckinStock::getXskpSl, bo.getXskpSl());
        lqw.eq(bo.getXskpAmount() != null, HhywCheckinStock::getXskpAmount, bo.getXskpAmount());
        lqw.eq(bo.getXskpAmountnt() != null, HhywCheckinStock::getXskpAmountnt, bo.getXskpAmountnt());
        lqw.eq(StringUtils.isNotBlank(bo.getSourceObjectno()), HhywCheckinStock::getSourceObjectno, bo.getSourceObjectno());
        lqw.eq(bo.getSourceObjid() != null, HhywCheckinStock::getSourceObjid, bo.getSourceObjid());
        lqw.eq(StringUtils.isNotBlank(bo.getSourceObjno()), HhywCheckinStock::getSourceObjno, bo.getSourceObjno());
        lqw.eq(bo.getSourceObjmid() != null, HhywCheckinStock::getSourceObjmid, bo.getSourceObjmid());
        lqw.eq(StringUtils.isNotBlank(bo.getPoinvno()), HhywCheckinStock::getPoinvno, bo.getPoinvno());
        lqw.eq(bo.getSysdate() != null, HhywCheckinStock::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增入库单辅助
     *
     * @param bo 入库单辅助
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywCheckinStockBo bo) {
        HhywCheckinStock add = MapstructUtils.convert(bo, HhywCheckinStock.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改入库单辅助
     *
     * @param bo 入库单辅助
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywCheckinStockBo bo) {
        HhywCheckinStock update = MapstructUtils.convert(bo, HhywCheckinStock.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywCheckinStock entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除入库单辅助信息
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
     * @param HhywCheckinStockBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywCheckinStockBo> HhywCheckinStockBos) {
        List<HhywCheckinStock> HhywCheckinStocks = BeanUtil.copyToList(HhywCheckinStockBos, HhywCheckinStock.class);
        return baseMapper.saveBatchCom(HhywCheckinStocks);
    }

    @Override
    public void removeallByWareHsIds(String[] wareHsIds) {
        QueryWrapper<HhywCheckinStock> qw = new QueryWrapper<>();
        qw.in("warehsid", wareHsIds);
        baseMapper.delete(qw);
    }

    @Override
    public void updateBatchById(List<HhywCheckinStock> updateCheckinStocks, int i) {
        baseMapper.updateBatchById(updateCheckinStocks, i);
    }
}
