package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeSettlementm;
import org.dromara.system.domain.bo.IeSettlementmBo;
import org.dromara.system.domain.vo.IeSettlementdVo;
import org.dromara.system.domain.vo.IeSettlementmVo;
import org.dromara.system.domain.vo.IeSettlementsVo;
import org.dromara.system.mapper.IeSettlementmMapper;
import org.dromara.system.service.IIeSettlementmService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-21
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeSettlementmServiceImpl extends ServiceImpl<IeSettlementmMapper, IeSettlementm> implements IIeSettlementmService {

    private final IeSettlementmMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param pkid 主键
     * @return 【请填写功能名称】
     */
    @Override
    public IeSettlementmVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<IeSettlementmVo> queryPageList(IeSettlementmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeSettlementm> lqw = buildQueryWrapper(bo);
        Page<IeSettlementmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeSettlementmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<IeSettlementmVo> queryList(IeSettlementmBo bo) {
        LambdaQueryWrapper<IeSettlementm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeSettlementm> buildQueryWrapper(IeSettlementmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeSettlementm> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeSettlementmBo bo) {
        IeSettlementm add = MapstructUtils.convert(bo, IeSettlementm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeSettlementmBo bo) {
        IeSettlementm update = MapstructUtils.convert(bo, IeSettlementm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeSettlementm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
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
     * @param IeSettlementmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeSettlementmBo> IeSettlementmBos) {
        List<IeSettlementm> IeSettlementms = BeanUtil.copyToList(IeSettlementmBos, IeSettlementm.class);
        return false;
    }

    @Override
    public long countByFpkid(Long fpkid) {
        return count(
            Wrappers.lambdaQuery(IeSettlementm.class)
                .eq(IeSettlementm::getFpkid, fpkid)
        );
    }

    @Override
    public void confirm(IeSettlementsVo ieSettlementsVo, IeSettlementdVo ieSettlementdVo) {
        IeSettlementm ieSettlementm = new IeSettlementm();
        ieSettlementm.setFpkid(ieSettlementsVo.getPkid());
        ieSettlementm.setInvoiceno(ieSettlementdVo.getInvoiceno());
        ieSettlementm.setTotalmoney(ieSettlementsVo.getTotalmoney());

        ieSettlementm.setSettlementmoney(ieSettlementsVo.getSettlementmoney());
        ieSettlementm.setSettlementmoneystat(ieSettlementsVo.getSettlementmoney());
        //abroadcharge=1/exchangeratestat
        BigDecimal abroadcharge = NumberUtil.round(1.0 / Convert.toDouble(ieSettlementsVo.getExchangeratestat()),8);
        ieSettlementm.setAbroadcharge(abroadcharge);
        //totalmoneystat=totalmoney/abroadcharge
        BigDecimal totalmoneystat = NumberUtil.round(Convert.toDouble(ieSettlementsVo.getTotalmoney()) / Convert.toDouble(abroadcharge), 2);
        ieSettlementm.setTotalmoneystat(totalmoneystat);
        ieSettlementm.setCommision(ieSettlementsVo.getTotalmoney());
        ieSettlementm.setObjectno("SD01");
        ieSettlementm.setConfdate(new Date());
        ieSettlementm.setDeptId(ieSettlementdVo.getDeptid());
        ieSettlementm.setEmpid(ieSettlementdVo.getEmployeeid());
        ieSettlementm.setTeamid(ieSettlementdVo.getTeamid());
        ieSettlementm.setEmpid1(ieSettlementdVo.getEmpid1());
        ieSettlementm.setExchrate(null);
        baseMapper.insert(ieSettlementm);
    }

    @Override
    public void cancel(IeSettlementdVo ieSettlementdVo) {
        LambdaQueryWrapper<IeSettlementm> lqw = Wrappers.lambdaQuery(IeSettlementm.class);
        lqw.eq(IeSettlementm::getFpkid, ieSettlementdVo.getFpkid());
        lqw.eq(IeSettlementm::getObjectno, "SD01");
        if(ObjectUtil.isNotEmpty(ieSettlementdVo.getInvoiceno())){
            lqw.eq(IeSettlementm::getInvoiceno, ieSettlementdVo.getInvoiceno());
        }
        remove(lqw);
    }
}
