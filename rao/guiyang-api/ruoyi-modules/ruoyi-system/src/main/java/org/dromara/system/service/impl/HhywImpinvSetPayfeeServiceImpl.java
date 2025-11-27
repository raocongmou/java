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
import org.dromara.system.domain.bo.HhywImpinvSetPayfeeBo;
import org.dromara.system.domain.vo.HhywImpinvSetPayfeeVo;
import org.dromara.system.domain.HhywImpinvSetPayfee;
import org.dromara.system.mapper.HhywImpinvSetPayfeeMapper;
import org.dromara.system.service.IHhywImpinvSetPayfeeService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 结算单付款费用信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class HhywImpinvSetPayfeeServiceImpl extends ServiceImpl<HhywImpinvSetPayfeeMapper, HhywImpinvSetPayfee> implements IHhywImpinvSetPayfeeService {

    private final HhywImpinvSetPayfeeMapper baseMapper;

    /**
     * 查询结算单付款费用信息
     *
     * @param pkid 主键
     * @return 结算单付款费用信息
     */
    @Override
    public HhywImpinvSetPayfeeVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询结算单付款费用信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单付款费用信息分页列表
     */
    @Override
    public TableDataInfo<HhywImpinvSetPayfeeVo> queryPageList(HhywImpinvSetPayfeeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpinvSetPayfee> lqw = buildQueryWrapper(bo);
        Page<HhywImpinvSetPayfeeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpinvSetPayfeeVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的结算单付款费用信息列表
     *
     * @param bo 查询条件
     * @return 结算单付款费用信息列表
     */
    @Override
    public List<HhywImpinvSetPayfeeVo> queryList(HhywImpinvSetPayfeeBo bo) {
        LambdaQueryWrapper<HhywImpinvSetPayfee> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpinvSetPayfee> buildQueryWrapper(HhywImpinvSetPayfeeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpinvSetPayfee> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywImpinvSetPayfee::getPkid, bo.getPkid());
        lqw.eq(bo.getSettleid() != null, HhywImpinvSetPayfee::getSettleid, bo.getSettleid());
        lqw.eq(StringUtils.isNotBlank(bo.getSettleno()), HhywImpinvSetPayfee::getSettleno, bo.getSettleno());
        lqw.eq(StringUtils.isNotBlank(bo.getPayno()), HhywImpinvSetPayfee::getPayno, bo.getPayno());
        lqw.eq(bo.getPaymentmid() != null, HhywImpinvSetPayfee::getPaymentmid, bo.getPaymentmid());
        lqw.eq(bo.getAmount1() != null, HhywImpinvSetPayfee::getAmount1, bo.getAmount1());
        lqw.eq(bo.getAmount2() != null, HhywImpinvSetPayfee::getAmount2, bo.getAmount2());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywImpinvSetPayfee::getObjectno, bo.getObjectno());
        lqw.eq(StringUtils.isNotBlank(bo.getDocno()), HhywImpinvSetPayfee::getDocno, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getPayitem()), HhywImpinvSetPayfee::getPayitem, bo.getPayitem());
        lqw.eq(bo.getPaydate() != null, HhywImpinvSetPayfee::getPaydate, bo.getPaydate());
        lqw.eq(StringUtils.isNotBlank(bo.getPaymode()), HhywImpinvSetPayfee::getPaymode, bo.getPaymode());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywImpinvSetPayfee::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate() != null, HhywImpinvSetPayfee::getExchrate, bo.getExchrate());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywImpinvSetPayfee::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getAcctcode()), HhywImpinvSetPayfee::getAcctcode, bo.getAcctcode());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), HhywImpinvSetPayfee::getCustno, bo.getCustno());
        lqw.like(StringUtils.isNotBlank(bo.getCustname()), HhywImpinvSetPayfee::getCustname, bo.getCustname());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno()), HhywImpinvSetPayfee::getRefno, bo.getRefno());
        lqw.eq(bo.getFlag1() != null, HhywImpinvSetPayfee::getFlag1, bo.getFlag1());
        lqw.eq(bo.getSysdate() != null, HhywImpinvSetPayfee::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增结算单付款费用信息
     *
     * @param bo 结算单付款费用信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpinvSetPayfeeBo bo) {
        HhywImpinvSetPayfee add = MapstructUtils.convert(bo, HhywImpinvSetPayfee.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(Long.valueOf(add.getPkid()));
        }
        return flag;
    }

    /**
     * 修改结算单付款费用信息
     *
     * @param bo 结算单付款费用信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpinvSetPayfeeBo bo) {
        HhywImpinvSetPayfee update = MapstructUtils.convert(bo, HhywImpinvSetPayfee.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpinvSetPayfee entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除结算单付款费用信息信息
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
     * @param HhywImpinvSetPayfeeBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpinvSetPayfeeBo> HhywImpinvSetPayfeeBos) {
        List<HhywImpinvSetPayfee> HhywImpinvSetPayfees = BeanUtil.copyToList(HhywImpinvSetPayfeeBos, HhywImpinvSetPayfee.class);
        return baseMapper.saveBatchCom(HhywImpinvSetPayfees);
    }
}
