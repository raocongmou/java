package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywImpnoticmBo;
import org.dromara.system.domain.vo.HhywImpnoticmVo;
import org.dromara.system.domain.HhywImpnoticm;
import org.dromara.system.mapper.HhywImpnoticmMapper;
import org.dromara.system.service.IHhywImpnoticmService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品明细表Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-26
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywImpnoticmServiceImpl extends ServiceImpl<HhywImpnoticmMapper, HhywImpnoticm> implements IHhywImpnoticmService {

    private final HhywImpnoticmMapper baseMapper;

    /**
     * 查询商品明细表
     *
     * @param impnoticmid 主键
     * @return 商品明细表
     */
    @Override
    public HhywImpnoticmVo queryById(Long impnoticmid){
        return baseMapper.selectVoById(impnoticmid);
    }

    /**
     * 分页查询商品明细表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品明细表分页列表
     */
    @Override
    public TableDataInfo<HhywImpnoticmVo> queryPageList(HhywImpnoticmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpnoticm> lqw = buildQueryWrapper(bo);
        Page<HhywImpnoticmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpnoticmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品明细表列表
     *
     * @param bo 查询条件
     * @return 商品明细表列表
     */
    @Override
    public List<HhywImpnoticmVo> queryList(HhywImpnoticmBo bo) {
        LambdaQueryWrapper<HhywImpnoticm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpnoticm> buildQueryWrapper(HhywImpnoticmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpnoticm> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPdtid()), HhywImpnoticm::getPdtid, bo.getPdtid());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtno1()), HhywImpnoticm::getPdtno1, bo.getPdtno1());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtcodec()), HhywImpnoticm::getPdtcodec, bo.getPdtcodec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamec()), HhywImpnoticm::getPdtnamec, bo.getPdtnamec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), HhywImpnoticm::getPdtnamee, bo.getPdtnamee());
        lqw.eq(StringUtils.isNotBlank(bo.getSpec()), HhywImpnoticm::getSpec, bo.getSpec());
        lqw.eq(StringUtils.isNotBlank(bo.getUom()), HhywImpnoticm::getUom, bo.getUom());
        lqw.eq(bo.getUnitprice() != null, HhywImpnoticm::getUnitprice, bo.getUnitprice());
        lqw.eq(bo.getUnitpricea() != null, HhywImpnoticm::getUnitpricea, bo.getUnitpricea());
        lqw.eq(bo.getQuantity() != null, HhywImpnoticm::getQuantity, bo.getQuantity());
        lqw.eq(bo.getSubprice() != null, HhywImpnoticm::getSubprice, bo.getSubprice());
        lqw.eq(bo.getSubpricea() != null, HhywImpnoticm::getSubpricea, bo.getSubpricea());
        lqw.eq(StringUtils.isNotBlank((CharSequence) bo.getOverage()), HhywImpnoticm::getOverage, bo.getOverage());
        lqw.eq(StringUtils.isNotBlank((CharSequence) bo.getShortage()), HhywImpnoticm::getShortage, bo.getShortage());
        lqw.eq(StringUtils.isNotBlank(bo.getPortshipping()), HhywImpnoticm::getPortshipping, bo.getPortshipping());
        lqw.eq(StringUtils.isNotBlank(bo.getPortdestination()), HhywImpnoticm::getPortdestination, bo.getPortdestination());
        lqw.eq(StringUtils.isNotBlank(bo.getKzFlag()), HhywImpnoticm::getKzFlag, bo.getKzFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getDdFlag()), HhywImpnoticm::getDdFlag, bo.getDdFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getRkFlag()), HhywImpnoticm::getRkFlag, bo.getRkFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getComment()), HhywImpnoticm::getComment, bo.getComment());
        lqw.eq(bo.getImpnoticmid() != null, HhywImpnoticm::getImpnoticmid, bo.getImpnoticmid());
        lqw.eq(bo.getImpnoticsid() != null, HhywImpnoticm::getImpnoticsid, bo.getImpnoticsid());
        lqw.eq(bo.getAmountps() != null, HhywImpnoticm::getAmountps, bo.getAmountps());
        lqw.eq(StringUtils.isNotBlank(bo.getUom1()), HhywImpnoticm::getUom1, bo.getUom1());
        lqw.eq(bo.getPieces() != null, HhywImpnoticm::getPieces, bo.getPieces());
        lqw.eq(bo.getVolume() != null, HhywImpnoticm::getVolume, bo.getVolume());
        lqw.eq(bo.getGrossweight() != null, HhywImpnoticm::getGrossweight, bo.getGrossweight());
        lqw.eq(bo.getNetweight() != null, HhywImpnoticm::getNetweight, bo.getNetweight());
        lqw.eq(StringUtils.isNotBlank(bo.getVolumeuom()), HhywImpnoticm::getVolumeuom, bo.getVolumeuom());
        lqw.eq(StringUtils.isNotBlank(bo.getWeightuom()), HhywImpnoticm::getWeightuom, bo.getWeightuom());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywImpnoticm::getObjectno, bo.getObjectno());
        lqw.eq(bo.getAtr() != null, HhywImpnoticm::getAtr, bo.getAtr());
        lqw.eq(bo.getTrc() != null, HhywImpnoticm::getTrc, bo.getTrc());
        lqw.eq(bo.getTrcst() != null, HhywImpnoticm::getTrcst, bo.getTrcst());
        lqw.eq(bo.getAtramount() != null, HhywImpnoticm::getAtramount, bo.getAtramount());
        lqw.eq(bo.getTrcamount() != null, HhywImpnoticm::getTrcamount, bo.getTrcamount());
        lqw.eq(bo.getTrcstamount() != null, HhywImpnoticm::getTrcstamount, bo.getTrcstamount());
        lqw.eq(bo.getTaxamount() != null, HhywImpnoticm::getTaxamount, bo.getTaxamount());
        lqw.eq(bo.getShippingdate() != null, HhywImpnoticm::getShippingdate, bo.getShippingdate());
        lqw.eq(bo.getImpordersid() != null, HhywImpnoticm::getImpordersid, bo.getImpordersid());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), HhywImpnoticm::getOrderno, bo.getOrderno());
        lqw.eq(bo.getOrdermid() != null, HhywImpnoticm::getOrdermid, bo.getOrdermid());
        lqw.eq(bo.getBhsdj() != null, HhywImpnoticm::getBhsdj, bo.getBhsdj());
        lqw.eq(bo.getHsdj() != null, HhywImpnoticm::getHsdj, bo.getHsdj());
        lqw.eq(bo.getRkSl() != null, HhywImpnoticm::getRkSl, bo.getRkSl());
        lqw.eq(bo.getRkSl1() != null, HhywImpnoticm::getRkSl1, bo.getRkSl1());
        lqw.eq(bo.getKrkSl() != null, HhywImpnoticm::getKrkSl, bo.getKrkSl());
        lqw.eq(bo.getFlag1() != null, HhywImpnoticm::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywImpnoticm::getFlag2, bo.getFlag2());
        lqw.eq(bo.getSysdate() != null, HhywImpnoticm::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增商品明细表
     *
     * @param bo 商品明细表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpnoticmBo bo) {
        HhywImpnoticm add = MapstructUtils.convert(bo, HhywImpnoticm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setImpnoticmid(add.getImpnoticmid());
        }
        return flag;
    }

    /**
     * 修改商品明细表
     *
     * @param bo 商品明细表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpnoticmBo bo) {
        HhywImpnoticm update = MapstructUtils.convert(bo, HhywImpnoticm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpnoticm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品明细表信息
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
     * @param HhywImpnoticmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpnoticmBo> HhywImpnoticmBos) {
        List<HhywImpnoticm> HhywImpnoticms = BeanUtil.copyToList(HhywImpnoticmBos, HhywImpnoticm.class);
        return baseMapper.saveBatchCom(HhywImpnoticms);
    }
}
