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
import org.dromara.system.domain.IeWindcontrolPdt;
import org.dromara.system.domain.bo.IeWindcontrolPdtBo;
import org.dromara.system.domain.vo.IeWindcontrolPdtVo;
import org.dromara.system.mapper.IeWindcontrolPdtMapper;
import org.dromara.system.service.IIeWindcontrolPdtService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 风控商品大类Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeWindcontrolPdtServiceImpl extends ServiceImpl<IeWindcontrolPdtMapper, IeWindcontrolPdt> implements IIeWindcontrolPdtService {

    private final IeWindcontrolPdtMapper baseMapper;

    /**
     * 查询风控商品大类
     *
     * @param pkid 主键
     * @return 风控商品大类
     */
    @Override
    public IeWindcontrolPdtVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询风控商品大类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控商品大类分页列表
     */
    @Override
    public TableDataInfo<IeWindcontrolPdtVo> queryPageList(IeWindcontrolPdtBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeWindcontrolPdt> lqw = buildQueryWrapper(bo);
        Page<IeWindcontrolPdtVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeWindcontrolPdtVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风控商品大类列表
     *
     * @param bo 查询条件
     * @return 风控商品大类列表
     */
    @Override
    public List<IeWindcontrolPdtVo> queryList(IeWindcontrolPdtBo bo) {
        LambdaQueryWrapper<IeWindcontrolPdt> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeWindcontrolPdt> buildQueryWrapper(IeWindcontrolPdtBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeWindcontrolPdt> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeWindcontrolPdt::getPkid, bo.getPkid());
        lqw.eq(bo.getFpkid() != null, IeWindcontrolPdt::getFpkid, bo.getFpkid());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtclass()), IeWindcontrolPdt::getPdtclass, bo.getPdtclass());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamec()), IeWindcontrolPdt::getPdtnamec, bo.getPdtnamec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), IeWindcontrolPdt::getPdtnamee, bo.getPdtnamee());
        lqw.eq(bo.getSysdate() != null, IeWindcontrolPdt::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增风控商品大类
     *
     * @param bo 风控商品大类
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeWindcontrolPdtBo bo) {
        IeWindcontrolPdt add = MapstructUtils.convert(bo, IeWindcontrolPdt.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改风控商品大类
     *
     * @param bo 风控商品大类
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeWindcontrolPdtBo bo) {
        IeWindcontrolPdt update = MapstructUtils.convert(bo, IeWindcontrolPdt.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeWindcontrolPdt entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风控商品大类信息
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
     * @param IeWindcontrolPdtBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeWindcontrolPdtBo> IeWindcontrolPdtBos) {
        List<IeWindcontrolPdt> IeWindcontrolPdts = BeanUtil.copyToList(IeWindcontrolPdtBos, IeWindcontrolPdt.class);
        return baseMapper.saveBatchCom(IeWindcontrolPdts);
    }

    @Override
    public void updateBatch(List<IeWindcontrolPdtBo> updateIeWindcontrolPdts) {
        List<IeWindcontrolPdt> IeWindcontrolPdts = BeanUtil.copyToList(updateIeWindcontrolPdts, IeWindcontrolPdt.class);
        baseMapper.updateBatchById(IeWindcontrolPdts);
    }
}
