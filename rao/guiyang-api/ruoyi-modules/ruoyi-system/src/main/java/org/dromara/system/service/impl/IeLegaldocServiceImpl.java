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
import org.dromara.system.domain.bo.IeLegaldocBo;
import org.dromara.system.domain.vo.IeLegaldocVo;
import org.dromara.system.domain.IeLegaldoc;
import org.dromara.system.mapper.IeLegaldocMapper;
import org.dromara.system.service.IIeLegaldocService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 条款Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-19
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeLegaldocServiceImpl extends ServiceImpl<IeLegaldocMapper, IeLegaldoc> implements IIeLegaldocService {

    private final IeLegaldocMapper baseMapper;

    /**
     * 查询条款
     *
     * @param LglDocId 主键
     * @return 条款
     */
    @Override
    public IeLegaldocVo queryById(Long LglDocId){
        return baseMapper.selectVoById(LglDocId);
    }

    /**
     * 分页查询条款列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 条款分页列表
     */
    @Override
    public TableDataInfo<IeLegaldocVo> queryPageList(IeLegaldocBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeLegaldoc> lqw = buildQueryWrapper(bo);
        Page<IeLegaldocVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeLegaldocVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的条款列表
     *
     * @param bo 查询条件
     * @return 条款列表
     */
    @Override
    public List<IeLegaldocVo> queryList(IeLegaldocBo bo) {
        LambdaQueryWrapper<IeLegaldoc> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeLegaldoc> buildQueryWrapper(IeLegaldocBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeLegaldoc> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增条款
     *
     * @param bo 条款
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeLegaldocBo bo) {
        IeLegaldoc add = MapstructUtils.convert(bo, IeLegaldoc.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLglDocId(add.getLglDocId());
        }
        return flag;
    }

    /**
     * 修改条款
     *
     * @param bo 条款
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeLegaldocBo bo) {
        IeLegaldoc update = MapstructUtils.convert(bo, IeLegaldoc.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeLegaldoc entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除条款信息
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
     * @param IeLegaldocBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeLegaldocBo> IeLegaldocBos) {
        List<IeLegaldoc> IeLegaldocs = BeanUtil.copyToList(IeLegaldocBos, IeLegaldoc.class);
        return baseMapper.saveBatchCom(IeLegaldocs);
    }
}
