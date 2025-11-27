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
import org.dromara.system.domain.bo.HhywImpinvSetRecBo;
import org.dromara.system.domain.vo.HhywImpinvSetRecVo;
import org.dromara.system.domain.HhywImpinvSetRec;
import org.dromara.system.mapper.HhywImpinvSetRecMapper;
import org.dromara.system.service.IHhywImpinvSetRecService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 结算单收款信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class HhywImpinvSetRecServiceImpl extends ServiceImpl<HhywImpinvSetRecMapper, HhywImpinvSetRec> implements IHhywImpinvSetRecService {

    private final HhywImpinvSetRecMapper baseMapper;

    /**
     * 查询结算单收款信息
     *
     * @param pkid 主键
     * @return 结算单收款信息
     */
    @Override
    public HhywImpinvSetRecVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询结算单收款信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单收款信息分页列表
     */
    @Override
    public TableDataInfo<HhywImpinvSetRecVo> queryPageList(HhywImpinvSetRecBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpinvSetRec> lqw = buildQueryWrapper(bo);
        Page<HhywImpinvSetRecVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpinvSetRecVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的结算单收款信息列表
     *
     * @param bo 查询条件
     * @return 结算单收款信息列表
     */
    @Override
    public List<HhywImpinvSetRecVo> queryList(HhywImpinvSetRecBo bo) {
        LambdaQueryWrapper<HhywImpinvSetRec> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpinvSetRec> buildQueryWrapper(HhywImpinvSetRecBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpinvSetRec> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywImpinvSetRec::getPkid, bo.getPkid());
        lqw.eq(bo.getSettleid() != null, HhywImpinvSetRec::getSettleid, bo.getSettleid());
        lqw.eq(StringUtils.isNotBlank(bo.getSettleno()), HhywImpinvSetRec::getSettleno, bo.getSettleno());
        lqw.eq(StringUtils.isNotBlank(bo.getRano()), HhywImpinvSetRec::getRano, bo.getRano());
        lqw.eq(bo.getRecmid() != null, HhywImpinvSetRec::getRecmid, bo.getRecmid());
        lqw.eq(StringUtils.isNotBlank(bo.getItemtype()), HhywImpinvSetRec::getItemtype, bo.getItemtype());
        lqw.eq(bo.getIssuedate() != null, HhywImpinvSetRec::getIssuedate, bo.getIssuedate());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywImpinvSetRec::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate() != null, HhywImpinvSetRec::getExchrate, bo.getExchrate());
        lqw.eq(bo.getAmount1() != null, HhywImpinvSetRec::getAmount1, bo.getAmount1());
        lqw.eq(bo.getAmount2() != null, HhywImpinvSetRec::getAmount2, bo.getAmount2());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywImpinvSetRec::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), HhywImpinvSetRec::getCustno, bo.getCustno());
        lqw.like(StringUtils.isNotBlank(bo.getCustname()), HhywImpinvSetRec::getCustname, bo.getCustname());
        lqw.eq(bo.getFlag1() != null, HhywImpinvSetRec::getFlag1, bo.getFlag1());
        lqw.eq(bo.getSysdate() != null, HhywImpinvSetRec::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增结算单收款信息
     *
     * @param bo 结算单收款信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpinvSetRecBo bo) {
        HhywImpinvSetRec add = MapstructUtils.convert(bo, HhywImpinvSetRec.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(Long.valueOf(add.getPkid()));
        }
        return flag;
    }

    /**
     * 修改结算单收款信息
     *
     * @param bo 结算单收款信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpinvSetRecBo bo) {
        HhywImpinvSetRec update = MapstructUtils.convert(bo, HhywImpinvSetRec.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpinvSetRec entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除结算单收款信息信息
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
     * @param HhywImpinvSetRecBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpinvSetRecBo> HhywImpinvSetRecBos) {
        List<HhywImpinvSetRec> HhywImpinvSetRecs = BeanUtil.copyToList(HhywImpinvSetRecBos, HhywImpinvSetRec.class);
        return baseMapper.saveBatchCom(HhywImpinvSetRecs);
    }
}
