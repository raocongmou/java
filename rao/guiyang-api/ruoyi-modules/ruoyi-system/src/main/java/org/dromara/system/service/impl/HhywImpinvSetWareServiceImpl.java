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
import org.dromara.system.domain.bo.HhywImpinvSetWareBo;
import org.dromara.system.domain.vo.HhywImpinvSetWareVo;
import org.dromara.system.domain.HhywImpinvSetWare;
import org.dromara.system.mapper.HhywImpinvSetWareMapper;
import org.dromara.system.service.IHhywImpinvSetWareService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 结算单出入库信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class HhywImpinvSetWareServiceImpl extends ServiceImpl<HhywImpinvSetWareMapper, HhywImpinvSetWare> implements IHhywImpinvSetWareService {

    private final HhywImpinvSetWareMapper baseMapper;

    /**
     * 查询结算单出入库信息
     *
     * @param pkid 主键
     * @return 结算单出入库信息
     */
    @Override
    public HhywImpinvSetWareVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询结算单出入库信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单出入库信息分页列表
     */
    @Override
    public TableDataInfo<HhywImpinvSetWareVo> queryPageList(HhywImpinvSetWareBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpinvSetWare> lqw = buildQueryWrapper(bo);
        Page<HhywImpinvSetWareVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpinvSetWareVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的结算单出入库信息列表
     *
     * @param bo 查询条件
     * @return 结算单出入库信息列表
     */
    @Override
    public List<HhywImpinvSetWareVo> queryList(HhywImpinvSetWareBo bo) {
        LambdaQueryWrapper<HhywImpinvSetWare> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpinvSetWare> buildQueryWrapper(HhywImpinvSetWareBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpinvSetWare> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywImpinvSetWare::getPkid, bo.getPkid());
        lqw.eq(bo.getSettleid() != null, HhywImpinvSetWare::getSettleid, bo.getSettleid());
        lqw.eq(StringUtils.isNotBlank(bo.getSettleno()), HhywImpinvSetWare::getSettleno, bo.getSettleno());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehsw()), HhywImpinvSetWare::getWarehsw, bo.getWarehsw());
        lqw.eq(bo.getWarehsno() != null, HhywImpinvSetWare::getWarehsno, bo.getWarehsno());
        lqw.eq(bo.getWarehsid() != null, HhywImpinvSetWare::getWarehsid, bo.getWarehsid());
        lqw.eq(bo.getWarehsmid() != null, HhywImpinvSetWare::getWarehsmid, bo.getWarehsmid());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywImpinvSetWare::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate() != null, HhywImpinvSetWare::getExchrate, bo.getExchrate());
        lqw.eq(bo.getAmount1() != null, HhywImpinvSetWare::getAmount1, bo.getAmount1());
        lqw.eq(bo.getAmount2() != null, HhywImpinvSetWare::getAmount2, bo.getAmount2());
        lqw.eq(bo.getWaredate() != null, HhywImpinvSetWare::getWaredate, bo.getWaredate());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywImpinvSetWare::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), HhywImpinvSetWare::getCustno, bo.getCustno());
        lqw.like(StringUtils.isNotBlank(bo.getCustname()), HhywImpinvSetWare::getCustname, bo.getCustname());
        lqw.eq(StringUtils.isNotBlank(bo.getWarelocno()), HhywImpinvSetWare::getWarelocno, bo.getWarelocno());
        lqw.eq(StringUtils.isNotBlank(bo.getWareloc()), HhywImpinvSetWare::getWareloc, bo.getWareloc());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno()), HhywImpinvSetWare::getRefno, bo.getRefno());
        lqw.eq(bo.getFlag() != null, HhywImpinvSetWare::getFlag, bo.getFlag());
        lqw.eq(bo.getSysdate() != null, HhywImpinvSetWare::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增结算单出入库信息
     *
     * @param bo 结算单出入库信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpinvSetWareBo bo) {
        HhywImpinvSetWare add = MapstructUtils.convert(bo, HhywImpinvSetWare.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(Long.valueOf(add.getPkid()));
        }
        return flag;
    }

    /**
     * 修改结算单出入库信息
     *
     * @param bo 结算单出入库信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpinvSetWareBo bo) {
        HhywImpinvSetWare update = MapstructUtils.convert(bo, HhywImpinvSetWare.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpinvSetWare entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除结算单出入库信息信息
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
     * @param HhywImpinvSetWareBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpinvSetWareBo> HhywImpinvSetWareBos) {
        List<HhywImpinvSetWare> HhywImpinvSetWares = BeanUtil.copyToList(HhywImpinvSetWareBos, HhywImpinvSetWare.class);
        return baseMapper.saveBatchCom(HhywImpinvSetWares);
    }
}
