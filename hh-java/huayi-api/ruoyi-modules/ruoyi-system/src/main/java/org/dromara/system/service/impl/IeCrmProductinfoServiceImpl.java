package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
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
import org.dromara.system.domain.IeCrmProductinfo;
import org.dromara.system.domain.bo.IeCrmProductinfoBo;
import org.dromara.system.domain.vo.IeCrmProductinfoVo;
import org.dromara.system.mapper.IeCrmProductinfoMapper;
import org.dromara.system.service.IIeCrmProductinfoService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 客户商品Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-22
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeCrmProductinfoServiceImpl extends ServiceImpl<IeCrmProductinfoMapper, IeCrmProductinfo> implements IIeCrmProductinfoService {

    private final IeCrmProductinfoMapper baseMapper;

    /**
     * 查询客户商品
     *
     * @param mid 主键
     * @return 客户商品
     */
    @Override
    public IeCrmProductinfoVo queryById(Long mid){
        return baseMapper.selectVoById(mid);
    }

    /**
     * 分页查询客户商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户商品分页列表
     */
    @Override
    public TableDataInfo<IeCrmProductinfoVo> queryPageList(IeCrmProductinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeCrmProductinfo> lqw = buildQueryWrapper(bo);
        Page<IeCrmProductinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeCrmProductinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的客户商品列表
     *
     * @param bo 查询条件
     * @return 客户商品列表
     */
    @Override
    public List<IeCrmProductinfoVo> queryList(IeCrmProductinfoBo bo) {
        LambdaQueryWrapper<IeCrmProductinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeCrmProductinfo> buildQueryWrapper(IeCrmProductinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeCrmProductinfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getMid() != null, IeCrmProductinfo::getMid, bo.getMid());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), IeCrmProductinfo::getCustno, bo.getCustno());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtcodeno()), IeCrmProductinfo::getPdtcodeno, bo.getPdtcodeno());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamec()), IeCrmProductinfo::getPdtnamec, bo.getPdtnamec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), IeCrmProductinfo::getPdtnamee, bo.getPdtnamee());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeCrmProductinfo::getRemark, bo.getRemark());
        lqw.eq(bo.getUnitprice() != null, IeCrmProductinfo::getUnitprice, bo.getUnitprice());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtclass()), IeCrmProductinfo::getPdtclass, bo.getPdtclass());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditflag()), IeCrmProductinfo::getAuditflag, bo.getAuditflag());
        lqw.eq(bo.getAuditman() != null, IeCrmProductinfo::getAuditman, bo.getAuditman());
        lqw.eq(bo.getAuditdate() != null, IeCrmProductinfo::getAuditdate, bo.getAuditdate());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditopinion()), IeCrmProductinfo::getAuditopinion, bo.getAuditopinion());
        lqw.eq(StringUtils.isNotBlank(bo.getSbys()), IeCrmProductinfo::getSbys, bo.getSbys());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckflag()), IeCrmProductinfo::getCheckflag, bo.getCheckflag());
        return lqw;
    }

    /**
     * 新增客户商品
     *
     * @param bo 客户商品
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeCrmProductinfoBo bo) {
        IeCrmProductinfo add = MapstructUtils.convert(bo, IeCrmProductinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMid(add.getMid());
        }
        return flag;
    }

    /**
     * 修改客户商品
     *
     * @param bo 客户商品
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeCrmProductinfoBo bo) {
        IeCrmProductinfo update = MapstructUtils.convert(bo, IeCrmProductinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeCrmProductinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除客户商品信息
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
     * @param IeCrmProductinfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeCrmProductinfoBo> IeCrmProductinfoBos) {
        List<IeCrmProductinfo> IeCrmProductinfos = BeanUtil.copyToList(IeCrmProductinfoBos, IeCrmProductinfo.class);
        return baseMapper.saveBatchCom(IeCrmProductinfos);
    }

    @Override
    public TableDataInfo<IeCrmProductinfoVo> queryPageListByEmpno(IeCrmProductinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeCrmProductinfo> lqw = buildQueryWrapper(bo);
        Page<IeCrmProductinfoVo> result = baseMapper.queryPageListByEmpno(bo.getEmpno(),pageQuery.build(),lqw);
        CommTools.clearStrBlank(result.getRecords());
        return TableDataInfo.build(result);
    }
}
