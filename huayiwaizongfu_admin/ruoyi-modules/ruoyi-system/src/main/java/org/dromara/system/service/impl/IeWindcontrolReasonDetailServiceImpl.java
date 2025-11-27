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
import org.dromara.system.domain.bo.IeWindcontrolReasonDetailBo;
import org.dromara.system.domain.vo.IeWindcontrolReasonDetailVo;
import org.dromara.system.domain.IeWindcontrolReasonDetail;
import org.dromara.system.mapper.IeWindcontrolReasonDetailMapper;
import org.dromara.system.service.IIeWindcontrolReasonDetailService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 风控事由明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeWindcontrolReasonDetailServiceImpl extends ServiceImpl<IeWindcontrolReasonDetailMapper, IeWindcontrolReasonDetail> implements IIeWindcontrolReasonDetailService {

    private final IeWindcontrolReasonDetailMapper baseMapper;

    /**
     * 查询风控事由明细
     *
     * @param pkid 主键
     * @return 风控事由明细
     */
    @Override
    public IeWindcontrolReasonDetailVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询风控事由明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控事由明细分页列表
     */
    @Override
    public TableDataInfo<IeWindcontrolReasonDetailVo> queryPageList(IeWindcontrolReasonDetailBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeWindcontrolReasonDetail> lqw = buildQueryWrapper(bo);
        Page<IeWindcontrolReasonDetailVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeWindcontrolReasonDetailVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风控事由明细列表
     *
     * @param bo 查询条件
     * @return 风控事由明细列表
     */
    @Override
    public List<IeWindcontrolReasonDetailVo> queryList(IeWindcontrolReasonDetailBo bo) {
        LambdaQueryWrapper<IeWindcontrolReasonDetail> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeWindcontrolReasonDetail> buildQueryWrapper(IeWindcontrolReasonDetailBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeWindcontrolReasonDetail> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeWindcontrolReasonDetail::getPkid, bo.getPkid());
        lqw.eq(bo.getDocid() != null, IeWindcontrolReasonDetail::getDocid, bo.getDocid());
        lqw.eq(bo.getFpkid() != null, IeWindcontrolReasonDetail::getFpkid, bo.getFpkid());
        lqw.eq(StringUtils.isNotBlank(bo.getItem()), IeWindcontrolReasonDetail::getItem, bo.getItem());
        lqw.eq(StringUtils.isNotBlank(bo.getDocno()), IeWindcontrolReasonDetail::getDocno, bo.getDocno());
        lqw.eq(bo.getFlag1() != null, IeWindcontrolReasonDetail::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, IeWindcontrolReasonDetail::getFlag2, bo.getFlag2());
        lqw.eq(bo.getSysdate() != null, IeWindcontrolReasonDetail::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增风控事由明细
     *
     * @param bo 风控事由明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeWindcontrolReasonDetailBo bo) {
        IeWindcontrolReasonDetail add = MapstructUtils.convert(bo, IeWindcontrolReasonDetail.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改风控事由明细
     *
     * @param bo 风控事由明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeWindcontrolReasonDetailBo bo) {
        IeWindcontrolReasonDetail update = MapstructUtils.convert(bo, IeWindcontrolReasonDetail.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeWindcontrolReasonDetail entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风控事由明细信息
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

    @Override
    public Boolean deleteByFpkid(Collection<Long> fPkids) {
        LambdaQueryWrapper<IeWindcontrolReasonDetail> lqw = Wrappers.lambdaQuery();
        lqw.in(fPkids != null, IeWindcontrolReasonDetail::getFpkid, fPkids);
        return baseMapper.delete(lqw) >0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeWindcontrolReasonDetailBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeWindcontrolReasonDetailBo> IeWindcontrolReasonDetailBos) {
        List<IeWindcontrolReasonDetail> IeWindcontrolReasonDetails = BeanUtil.copyToList(IeWindcontrolReasonDetailBos, IeWindcontrolReasonDetail.class);
        return baseMapper.saveBatchCom(IeWindcontrolReasonDetails);
    }

    @Override
    public void updateBatch(List<IeWindcontrolReasonDetailBo> updateIeWindcontrolReasonDetails) {
        List<IeWindcontrolReasonDetail> IeWindcontrolReasonDetails = BeanUtil.copyToList(updateIeWindcontrolReasonDetails, IeWindcontrolReasonDetail.class);
        baseMapper.updateBatchById(IeWindcontrolReasonDetails);
    }
}
