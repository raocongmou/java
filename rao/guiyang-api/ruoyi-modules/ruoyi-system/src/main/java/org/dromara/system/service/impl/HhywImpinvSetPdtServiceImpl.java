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
import org.dromara.system.domain.bo.HhywImpinvSetPdtBo;
import org.dromara.system.domain.vo.HhywImpinvSetPdtVo;
import org.dromara.system.domain.HhywImpinvSetPdt;
import org.dromara.system.mapper.HhywImpinvSetPdtMapper;
import org.dromara.system.service.IHhywImpinvSetPdtService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 结算单进口商品表Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class HhywImpinvSetPdtServiceImpl extends ServiceImpl<HhywImpinvSetPdtMapper, HhywImpinvSetPdt> implements IHhywImpinvSetPdtService {

    private final HhywImpinvSetPdtMapper baseMapper;

    /**
     * 查询结算单进口商品表
     *
     * @param pkid 主键
     * @return 结算单进口商品表
     */
    @Override
    public HhywImpinvSetPdtVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询结算单进口商品表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单进口商品表分页列表
     */
    @Override
    public TableDataInfo<HhywImpinvSetPdtVo> queryPageList(HhywImpinvSetPdtBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpinvSetPdt> lqw = buildQueryWrapper(bo);
        Page<HhywImpinvSetPdtVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpinvSetPdtVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的结算单进口商品表列表
     *
     * @param bo 查询条件
     * @return 结算单进口商品表列表
     */
    @Override
    public List<HhywImpinvSetPdtVo> queryList(HhywImpinvSetPdtBo bo) {
        LambdaQueryWrapper<HhywImpinvSetPdt> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpinvSetPdt> buildQueryWrapper(HhywImpinvSetPdtBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpinvSetPdt> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywImpinvSetPdt::getPkid, bo.getPkid());
        lqw.eq(bo.getSettleid() != null, HhywImpinvSetPdt::getSettleid, bo.getSettleid());
        lqw.eq(StringUtils.isNotBlank(bo.getSettleno()), HhywImpinvSetPdt::getSettleno, bo.getSettleno());
        lqw.eq(bo.getPdtid() != null, HhywImpinvSetPdt::getPdtid, bo.getPdtid());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtno1()), HhywImpinvSetPdt::getPdtno1, bo.getPdtno1());
        lqw.like(StringUtils.isNotBlank(bo.getPdtname()), HhywImpinvSetPdt::getPdtname, bo.getPdtname());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), HhywImpinvSetPdt::getPdtnamee, bo.getPdtnamee());
        lqw.eq(StringUtils.isNotBlank(bo.getSpec()), HhywImpinvSetPdt::getSpec, bo.getSpec());
        lqw.eq(StringUtils.isNotBlank(bo.getUom()), HhywImpinvSetPdt::getUom, bo.getUom());
        lqw.eq(bo.getQuantity() != null, HhywImpinvSetPdt::getQuantity, bo.getQuantity());
        lqw.eq(bo.getPrice() != null, HhywImpinvSetPdt::getPrice, bo.getPrice());
        lqw.eq(bo.getAmount() != null, HhywImpinvSetPdt::getAmount, bo.getAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), HhywImpinvSetPdt::getOrderno, bo.getOrderno());
        lqw.eq(bo.getOrdermid() != null, HhywImpinvSetPdt::getOrdermid, bo.getOrdermid());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywImpinvSetPdt::getRemark, bo.getRemark());
        lqw.eq(bo.getAtr() != null, HhywImpinvSetPdt::getAtr, bo.getAtr());
        lqw.eq(bo.getFlag1() != null, HhywImpinvSetPdt::getFlag1, bo.getFlag1());
        lqw.eq(bo.getSysdate() != null, HhywImpinvSetPdt::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增结算单进口商品表
     *
     * @param bo 结算单进口商品表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpinvSetPdtBo bo) {
        HhywImpinvSetPdt add = MapstructUtils.convert(bo, HhywImpinvSetPdt.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(Long.valueOf(add.getPkid()));
        }
        return flag;
    }

    /**
     * 修改结算单进口商品表
     *
     * @param bo 结算单进口商品表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpinvSetPdtBo bo) {
        HhywImpinvSetPdt update = MapstructUtils.convert(bo, HhywImpinvSetPdt.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpinvSetPdt entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除结算单进口商品表信息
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
     * @param HhywImpinvSetPdtBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpinvSetPdtBo> HhywImpinvSetPdtBos) {
        List<HhywImpinvSetPdt> HhywImpinvSetPdts = BeanUtil.copyToList(HhywImpinvSetPdtBos, HhywImpinvSetPdt.class);
        return baseMapper.saveBatchCom(HhywImpinvSetPdts);
    }
}
