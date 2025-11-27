package org.dromara.system.service.impl;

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
import org.dromara.system.domain.bo.IeReftablexBo;
import org.dromara.system.domain.vo.IeReftablexVo;
import org.dromara.system.domain.IeReftablex;
import org.dromara.system.mapper.IeReftablexMapper;
import org.dromara.system.service.IIeReftablexService;
import org.dromara.system.tools.CommTools;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 业务基础数据主Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-08
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeReftablexServiceImpl implements IIeReftablexService {

    private final IeReftablexMapper baseMapper;

    /**
     * 查询业务基础数据主
     *
     * @param RefID 主键
     * @return 业务基础数据主
     */
    @Override
    public IeReftablexVo queryById(Long RefID){
        IeReftablexVo ieReftablexVo = baseMapper.selectVoById(RefID);
        CommTools.clearStrBlankone(ieReftablexVo);
        return ieReftablexVo;
    }

    /**
     * 分页查询业务基础数据主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 业务基础数据主分页列表
     */
    @Override
    public TableDataInfo<IeReftablexVo> queryPageList(IeReftablexBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeReftablex> lqw = buildQueryWrapper(bo);
        Page<IeReftablexVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeReftablexVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的业务基础数据主列表
     *
     * @param bo 查询条件
     * @return 业务基础数据主列表
     */
    @Override
    public List<IeReftablexVo> queryList(IeReftablexBo bo) {
        LambdaQueryWrapper<IeReftablex> lqw = buildQueryWrapper(bo);
        List<IeReftablexVo> ieReftablexVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(ieReftablexVos);
        return ieReftablexVos;
    }

    private LambdaQueryWrapper<IeReftablex> buildQueryWrapper(IeReftablexBo bo) {
        LambdaQueryWrapper<IeReftablex> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getRefObj()), IeReftablex::getRefObj, bo.getRefObj());
        lqw.like(StringUtils.isNotBlank(bo.getRefValue()), IeReftablex::getRefValue, bo.getRefValue());
        lqw.like(StringUtils.isNotBlank(bo.getRefvalueE()), IeReftablex::getRefvalueE, bo.getRefvalueE());
        lqw.eq(StringUtils.isNotBlank(bo.getClasss()), IeReftablex::getClasss, bo.getClasss());
        return lqw;
    }

    /**
     * 新增业务基础数据主
     *
     * @param bo 业务基础数据主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeReftablexBo bo) {
        IeReftablex add = MapstructUtils.convert(bo, IeReftablex.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        return flag;
    }

    /**
     * 修改业务基础数据主
     *
     * @param bo 业务基础数据主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeReftablexBo bo) {
        IeReftablex update = MapstructUtils.convert(bo, IeReftablex.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeReftablex entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除业务基础数据主信息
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
}
