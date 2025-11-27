package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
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
import org.dromara.system.domain.HhywImpcontractm;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywCheckoutDetailBo;
import org.dromara.system.domain.vo.HhywCheckoutDetailVo;
import org.dromara.system.domain.HhywCheckoutDetail;
import org.dromara.system.mapper.HhywCheckoutDetailMapper;
import org.dromara.system.service.IHhywCheckoutDetailService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 出库单辅助Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-03
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywCheckoutDetailServiceImpl extends ServiceImpl<HhywCheckoutDetailMapper, HhywCheckoutDetail> implements IHhywCheckoutDetailService {

    private final HhywCheckoutDetailMapper baseMapper;

    /**
     * 查询出库单辅助
     *
     * @param pkid 主键
     * @return 出库单辅助
     */
    @Override
    public HhywCheckoutDetailVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询出库单辅助列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出库单辅助分页列表
     */
    @Override
    public TableDataInfo<HhywCheckoutDetailVo> queryPageList(HhywCheckoutDetailBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywCheckoutDetail> lqw = buildQueryWrapper(bo);
        Page<HhywCheckoutDetailVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywCheckoutDetailVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出库单辅助列表
     *
     * @param bo 查询条件
     * @return 出库单辅助列表
     */
    @Override
    public List<HhywCheckoutDetailVo> queryList(HhywCheckoutDetailBo bo) {
        LambdaQueryWrapper<HhywCheckoutDetail> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywCheckoutDetail> buildQueryWrapper(HhywCheckoutDetailBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywCheckoutDetail> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywCheckoutDetail::getPkid, bo.getPkid());
        lqw.eq(bo.getWarehsidI() != null, HhywCheckoutDetail::getWarehsidI, bo.getWarehsidI());
        lqw.eq(bo.getWarehsmidI() != null, HhywCheckoutDetail::getWarehsmidI, bo.getWarehsmidI());
        lqw.eq(bo.getWarehsnoI() != null, HhywCheckoutDetail::getWarehsnoI, bo.getWarehsnoI());
        lqw.eq(bo.getWarehsidO() != null, HhywCheckoutDetail::getWarehsidO, bo.getWarehsidO());
        lqw.eq(bo.getWarehsmidO() != null, HhywCheckoutDetail::getWarehsmidO, bo.getWarehsmidO());
        lqw.eq(bo.getWarehsnoO() != null, HhywCheckoutDetail::getWarehsnoO, bo.getWarehsnoO());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehscode()), HhywCheckoutDetail::getWarehscode, bo.getWarehscode());
        lqw.eq(bo.getCkFlag() != null, HhywCheckoutDetail::getCkFlag, bo.getCkFlag());
        lqw.eq(bo.getYsFlag() != null, HhywCheckoutDetail::getYsFlag, bo.getYsFlag());
        lqw.eq(bo.getYsDate() != null, HhywCheckoutDetail::getYsDate, bo.getYsDate());
        lqw.eq(bo.getFhFlag() != null, HhywCheckoutDetail::getFhFlag, bo.getFhFlag());
        lqw.eq(bo.getFhDate() != null, HhywCheckoutDetail::getFhDate, bo.getFhDate());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywCheckoutDetail::getObjectno, bo.getObjectno());
        lqw.eq(bo.getOrdermid() != null, HhywCheckoutDetail::getOrdermid, bo.getOrdermid());
        lqw.eq(bo.getImpordersid() != null, HhywCheckoutDetail::getImpordersid, bo.getImpordersid());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), HhywCheckoutDetail::getOrderno, bo.getOrderno());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), HhywCheckoutDetail::getInvoiceno, bo.getInvoiceno());
        lqw.eq(bo.getImpnoticsid() != null, HhywCheckoutDetail::getImpnoticsid, bo.getImpnoticsid());
        lqw.eq(bo.getImpnoticmid() != null, HhywCheckoutDetail::getImpnoticmid, bo.getImpnoticmid());
        lqw.eq(StringUtils.isNotBlank(bo.getIsno()), HhywCheckoutDetail::getIsno, bo.getIsno());
        lqw.eq(bo.getIsmid() != null, HhywCheckoutDetail::getIsmid, bo.getIsmid());
        lqw.eq(bo.getPdtid() != null, HhywCheckoutDetail::getPdtid, bo.getPdtid());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtno1()), HhywCheckoutDetail::getPdtno1, bo.getPdtno1());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamec()), HhywCheckoutDetail::getPdtnamec, bo.getPdtnamec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), HhywCheckoutDetail::getPdtnamee, bo.getPdtnamee());
        lqw.eq(StringUtils.isNotBlank(bo.getSpec()), HhywCheckoutDetail::getSpec, bo.getSpec());
        lqw.eq(StringUtils.isNotBlank(bo.getLotno()), HhywCheckoutDetail::getLotno, bo.getLotno());
        lqw.eq(StringUtils.isNotBlank(bo.getUom()), HhywCheckoutDetail::getUom, bo.getUom());
        lqw.eq(bo.getUomrate() != null, HhywCheckoutDetail::getUomrate, bo.getUomrate());
        lqw.eq(bo.getCbj() != null, HhywCheckoutDetail::getCbj, bo.getCbj());
        lqw.eq(bo.getBhscbj() != null, HhywCheckoutDetail::getBhscbj, bo.getBhscbj());
        lqw.eq(bo.getHsdj() != null, HhywCheckoutDetail::getHsdj, bo.getHsdj());
        lqw.eq(bo.getBhsdj() != null, HhywCheckoutDetail::getBhsdj, bo.getBhsdj());
        lqw.eq(bo.getAtr() != null, HhywCheckoutDetail::getAtr, bo.getAtr());
        lqw.eq(bo.getAmountps() != null, HhywCheckoutDetail::getAmountps, bo.getAmountps());
        lqw.eq(bo.getYckSl() != null, HhywCheckoutDetail::getYckSl, bo.getYckSl());
        lqw.eq(bo.getYckJs() != null, HhywCheckoutDetail::getYckJs, bo.getYckJs());
        lqw.eq(bo.getSckSl() != null, HhywCheckoutDetail::getSckSl, bo.getSckSl());
        lqw.eq(bo.getSckJs() != null, HhywCheckoutDetail::getSckJs, bo.getSckJs());
        lqw.eq(StringUtils.isNotBlank(bo.getWarelocno()), HhywCheckoutDetail::getWarelocno, bo.getWarelocno());
        lqw.eq(StringUtils.isNotBlank(bo.getWareloc()), HhywCheckoutDetail::getWareloc, bo.getWareloc());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), HhywCheckoutDetail::getCustno, bo.getCustno());
        lqw.like(StringUtils.isNotBlank(bo.getCustname()), HhywCheckoutDetail::getCustname, bo.getCustname());
        lqw.eq(bo.getKpFlag() != null, HhywCheckoutDetail::getKpFlag, bo.getKpFlag());
        lqw.eq(bo.getKpSl() != null, HhywCheckoutDetail::getKpSl, bo.getKpSl());
        lqw.eq(bo.getKpchSl() != null, HhywCheckoutDetail::getKpchSl, bo.getKpchSl());
        lqw.eq(bo.getEmpid() != null, HhywCheckoutDetail::getEmpid, bo.getEmpid());
        lqw.eq(bo.getDeptid() != null, HhywCheckoutDetail::getDeptid, bo.getDeptid());
        lqw.eq(bo.getOriginalid() != null, HhywCheckoutDetail::getOriginalid, bo.getOriginalid());
        lqw.eq(bo.getOriginalsid() != null, HhywCheckoutDetail::getOriginalsid, bo.getOriginalsid());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywCheckoutDetail::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehscode1()), HhywCheckoutDetail::getWarehscode1, bo.getWarehscode1());
        lqw.eq(StringUtils.isNotBlank(bo.getTradetype()), HhywCheckoutDetail::getTradetype, bo.getTradetype());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywCheckoutDetail::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getAmount() != null, HhywCheckoutDetail::getAmount, bo.getAmount());
        lqw.eq(bo.getKpamount() != null, HhywCheckoutDetail::getKpamount, bo.getKpamount());
        lqw.eq(bo.getCkkpSl() != null, HhywCheckoutDetail::getCkkpSl, bo.getCkkpSl());
        lqw.eq(bo.getCkkpAmount() != null, HhywCheckoutDetail::getCkkpAmount, bo.getCkkpAmount());
        lqw.eq(bo.getCkdate() != null, HhywCheckoutDetail::getCkdate, bo.getCkdate());
        lqw.eq(StringUtils.isNotBlank(bo.getSourceObjectno()), HhywCheckoutDetail::getSourceObjectno, bo.getSourceObjectno());
        lqw.eq(bo.getSourceObjid() != null, HhywCheckoutDetail::getSourceObjid, bo.getSourceObjid());
        lqw.eq(StringUtils.isNotBlank(bo.getSourceObjno()), HhywCheckoutDetail::getSourceObjno, bo.getSourceObjno());
        lqw.eq(bo.getSourceObjmid() != null, HhywCheckoutDetail::getSourceObjmid, bo.getSourceObjmid());
        lqw.eq(bo.getSysdate() != null, HhywCheckoutDetail::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增出库单辅助
     *
     * @param bo 出库单辅助
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywCheckoutDetailBo bo) {
        HhywCheckoutDetail add = MapstructUtils.convert(bo, HhywCheckoutDetail.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改出库单辅助
     *
     * @param bo 出库单辅助
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywCheckoutDetailBo bo) {
        HhywCheckoutDetail update = MapstructUtils.convert(bo, HhywCheckoutDetail.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywCheckoutDetail entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出库单辅助信息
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
     * @param HhywCheckoutDetailBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywCheckoutDetailBo> HhywCheckoutDetailBos) {
        List<HhywCheckoutDetail> HhywCheckoutDetails = BeanUtil.copyToList(HhywCheckoutDetailBos, HhywCheckoutDetail.class);
        return baseMapper.saveBatchCom(HhywCheckoutDetails);
    }

    @Override
    public void removeallByWareHsIds(String[] wareHsIds) {
        QueryWrapper<HhywCheckoutDetail> qw = new QueryWrapper<>();
        qw.in("warehsid_o", wareHsIds);
        baseMapper.delete(qw);
    }

    @Override
    public void updateBatchById(List<HhywCheckoutDetail> updateCheckoutDetails, int i) {
        baseMapper.updateBatchById(updateCheckoutDetails, i);
    }

    @Override
    public boolean updateBatchByBo(List<HhywCheckoutDetailBo> list) {
        List<HhywCheckoutDetail> entityList = list.stream()
            .map(bo -> BeanUtil.toBean(bo, HhywCheckoutDetail.class, CopyOptions.create().ignoreNullValue()))
            .collect(Collectors.toList());
        return this.updateBatchById(entityList);
    }
}
