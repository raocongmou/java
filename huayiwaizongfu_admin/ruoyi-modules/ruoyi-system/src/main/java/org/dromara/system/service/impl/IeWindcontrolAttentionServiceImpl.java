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
import org.dromara.system.domain.bo.IeWindcontrolAttentionBo;
import org.dromara.system.domain.vo.IeWindcontrolAttentionVo;
import org.dromara.system.domain.IeWindcontrolAttention;
import org.dromara.system.mapper.IeWindcontrolAttentionMapper;
import org.dromara.system.service.IIeWindcontrolAttentionService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 持续关注Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeWindcontrolAttentionServiceImpl extends ServiceImpl<IeWindcontrolAttentionMapper, IeWindcontrolAttention> implements IIeWindcontrolAttentionService {

    private final IeWindcontrolAttentionMapper baseMapper;

    /**
     * 查询持续关注
     *
     * @param pkid 主键
     * @return 持续关注
     */
    @Override
    public IeWindcontrolAttentionVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询持续关注列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 持续关注分页列表
     */
    @Override
    public TableDataInfo<IeWindcontrolAttentionVo> queryPageList(IeWindcontrolAttentionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeWindcontrolAttention> lqw = buildQueryWrapper(bo);
        Page<IeWindcontrolAttentionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeWindcontrolAttentionVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的持续关注列表
     *
     * @param bo 查询条件
     * @return 持续关注列表
     */
    @Override
    public List<IeWindcontrolAttentionVo> queryList(IeWindcontrolAttentionBo bo) {
        LambdaQueryWrapper<IeWindcontrolAttention> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeWindcontrolAttention> buildQueryWrapper(IeWindcontrolAttentionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeWindcontrolAttention> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeWindcontrolAttention::getPkid, bo.getPkid());
        lqw.eq(bo.getFpkid() != null, IeWindcontrolAttention::getFpkid, bo.getFpkid());
        lqw.eq(StringUtils.isNotBlank(bo.getAttitem()), IeWindcontrolAttention::getAttitem, bo.getAttitem());
        lqw.eq(bo.getFlag1() != null, IeWindcontrolAttention::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, IeWindcontrolAttention::getFlag2, bo.getFlag2());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeWindcontrolAttention::getRemark, bo.getRemark());
        lqw.eq(bo.getSysdate() != null, IeWindcontrolAttention::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增持续关注
     *
     * @param bo 持续关注
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeWindcontrolAttentionBo bo) {
        IeWindcontrolAttention add = MapstructUtils.convert(bo, IeWindcontrolAttention.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改持续关注
     *
     * @param bo 持续关注
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeWindcontrolAttentionBo bo) {
        IeWindcontrolAttention update = MapstructUtils.convert(bo, IeWindcontrolAttention.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeWindcontrolAttention entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除持续关注信息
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
     * @param IeWindcontrolAttentionBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeWindcontrolAttentionBo> IeWindcontrolAttentionBos) {
        List<IeWindcontrolAttention> IeWindcontrolAttentions = BeanUtil.copyToList(IeWindcontrolAttentionBos, IeWindcontrolAttention.class);
        return baseMapper.saveBatchCom(IeWindcontrolAttentions);
    }

    @Override
    public void updateBatch(List<IeWindcontrolAttentionBo> updateIeWindcontrolAttentions) {
        List<IeWindcontrolAttention> IeWindcontrolAttentions = BeanUtil.copyToList(updateIeWindcontrolAttentions, IeWindcontrolAttention.class);
        baseMapper.updateBatchById(IeWindcontrolAttentions);
    }
}
