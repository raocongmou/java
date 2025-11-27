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
import org.dromara.system.domain.bo.HhywImpnotics1Bo;
import org.dromara.system.domain.vo.HhywImpnotics1Vo;
import org.dromara.system.domain.HhywImpnotics1;
import org.dromara.system.mapper.HhywImpnotics1Mapper;
import org.dromara.system.service.IHhywImpnotics1Service;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 进口到单辅助Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-01
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class HhywImpnotics1ServiceImpl extends ServiceImpl<HhywImpnotics1Mapper, HhywImpnotics1> implements IHhywImpnotics1Service {

    private final HhywImpnotics1Mapper baseMapper;

    /**
     * 查询进口到单辅助
     *
     * @param controlb 主键
     * @return 进口到单辅助
     */
    @Override
    public HhywImpnotics1Vo queryById(String controlb){
        return baseMapper.selectVoById(controlb);
    }

    /**
     * 分页查询进口到单辅助列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口到单辅助分页列表
     */
    @Override
    public TableDataInfo<HhywImpnotics1Vo> queryPageList(HhywImpnotics1Bo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpnotics1> lqw = buildQueryWrapper(bo);
        Page<HhywImpnotics1Vo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpnotics1Vo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进口到单辅助列表
     *
     * @param bo 查询条件
     * @return 进口到单辅助列表
     */
    @Override
    public List<HhywImpnotics1Vo> queryList(HhywImpnotics1Bo bo) {
        LambdaQueryWrapper<HhywImpnotics1> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpnotics1> buildQueryWrapper(HhywImpnotics1Bo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpnotics1> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getControlb()), HhywImpnotics1::getControlb, bo.getControlb());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxproperty()), HhywImpnotics1::getTaxproperty, bo.getTaxproperty());
        lqw.eq(bo.getPermissionflag() != null, HhywImpnotics1::getPermissionflag, bo.getPermissionflag());
        lqw.eq(StringUtils.isNotBlank(bo.getPermissionno()), HhywImpnotics1::getPermissionno, bo.getPermissionno());
        lqw.eq(bo.getIssuedate() != null, HhywImpnotics1::getIssuedate, bo.getIssuedate());
        lqw.eq(bo.getArrivedate() != null, HhywImpnotics1::getArrivedate, bo.getArrivedate());
        lqw.eq(bo.getCustomsfee() != null, HhywImpnotics1::getCustomsfee, bo.getCustomsfee());
        lqw.eq(bo.getCustomsfeeflag() != null, HhywImpnotics1::getCustomsfeeflag, bo.getCustomsfeeflag());
        lqw.eq(bo.getInsurancefee() != null, HhywImpnotics1::getInsurancefee, bo.getInsurancefee());
        lqw.eq(bo.getInsurancefeeflag() != null, HhywImpnotics1::getInsurancefeeflag, bo.getInsurancefeeflag());
        lqw.eq(bo.getInsuranceamount() != null, HhywImpnotics1::getInsuranceamount, bo.getInsuranceamount());
        lqw.eq(StringUtils.isNotBlank(bo.getShipplineno()), HhywImpnotics1::getShipplineno, bo.getShipplineno());
        lqw.eq(StringUtils.isNotBlank(bo.getShippline()), HhywImpnotics1::getShippline, bo.getShippline());
        lqw.eq(bo.getShippfee1() != null, HhywImpnotics1::getShippfee1, bo.getShippfee1());
        lqw.eq(StringUtils.isNotBlank(bo.getWtbook()), HhywImpnotics1::getWtbook, bo.getWtbook());
        lqw.eq(StringUtils.isNotBlank(bo.getIsnotax()), HhywImpnotics1::getIsnotax, bo.getIsnotax());
        lqw.eq(StringUtils.isNotBlank(bo.getBkno()), HhywImpnotics1::getBkno, bo.getBkno());
        lqw.like(StringUtils.isNotBlank(bo.getBkname()), HhywImpnotics1::getBkname, bo.getBkname());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurno()), HhywImpnotics1::getInsurno, bo.getInsurno());
        lqw.like(StringUtils.isNotBlank(bo.getInsurconame()), HhywImpnotics1::getInsurconame, bo.getInsurconame());
        lqw.eq(bo.getImpnoticsid() != null, HhywImpnotics1::getImpnoticsid, bo.getImpnoticsid());
        return lqw;
    }

    /**
     * 新增进口到单辅助
     *
     * @param bo 进口到单辅助
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpnotics1Bo bo) {
        HhywImpnotics1 add = MapstructUtils.convert(bo, HhywImpnotics1.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setControlb(add.getControlb());
        }
        return flag;
    }

    /**
     * 修改进口到单辅助
     *
     * @param bo 进口到单辅助
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpnotics1Bo bo) {
        HhywImpnotics1 update = MapstructUtils.convert(bo, HhywImpnotics1.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpnotics1 entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进口到单辅助信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HhywImpnotics1Bos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpnotics1Bo> HhywImpnotics1Bos) {
        List<HhywImpnotics1> HhywImpnotics1s = BeanUtil.copyToList(HhywImpnotics1Bos, HhywImpnotics1.class);
        return baseMapper.saveBatchCom(HhywImpnotics1s);
    }
}
