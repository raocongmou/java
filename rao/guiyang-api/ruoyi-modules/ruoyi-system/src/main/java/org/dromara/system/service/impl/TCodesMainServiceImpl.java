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
import org.dromara.system.domain.bo.TCodesMainBo;
import org.dromara.system.domain.vo.TCodesMainVo;
import org.dromara.system.domain.TCodesMain;
import org.dromara.system.mapper.TCodesMainMapper;
import org.dromara.system.service.ITCodesMainService;
import org.dromara.system.tools.CommTools;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 海关基础数据主Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-09
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class TCodesMainServiceImpl implements ITCodesMainService {

    private final TCodesMainMapper baseMapper;

    /**
     * 查询海关基础数据主
     *
     * @param codeobj 主键
     * @return 海关基础数据主
     */
    @Override
    public TCodesMainVo queryById(String codeobj){
        TCodesMainVo tCodesMainVo = baseMapper.selectVoById(codeobj);
        CommTools.clearStrBlankone(tCodesMainVo);
        return tCodesMainVo;
    }

    /**
     * 分页查询海关基础数据主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关基础数据主分页列表
     */
    @Override
    public TableDataInfo<TCodesMainVo> queryPageList(TCodesMainBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TCodesMain> lqw = buildQueryWrapper(bo);
        Page<TCodesMainVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<TCodesMainVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的海关基础数据主列表
     *
     * @param bo 查询条件
     * @return 海关基础数据主列表
     */
    @Override
    public List<TCodesMainVo> queryList(TCodesMainBo bo) {
        LambdaQueryWrapper<TCodesMain> lqw = buildQueryWrapper(bo);
        List<TCodesMainVo> tCodesMainVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(tCodesMainVos);
        return tCodesMainVos;
    }

    private LambdaQueryWrapper<TCodesMain> buildQueryWrapper(TCodesMainBo bo) {
        LambdaQueryWrapper<TCodesMain> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCodeobj()), TCodesMain::getCodeobj, bo.getCodeobj());
        lqw.like(StringUtils.isNotBlank(bo.getCodeobjdesc()), TCodesMain::getCodeobjdesc, bo.getCodeobjdesc());
        return lqw;
    }

    /**
     * 新增海关基础数据主
     *
     * @param bo 海关基础数据主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TCodesMainBo bo) {
        TCodesMain add = MapstructUtils.convert(bo, TCodesMain.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
           bo.setTcodetypeId(add.getTcodetypeId());
        }
        return flag;
    }

    /**
     * 修改海关基础数据主
     *
     * @param bo 海关基础数据主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TCodesMainBo bo) {
        TCodesMain update = MapstructUtils.convert(bo, TCodesMain.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TCodesMain entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除海关基础数据主信息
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
}
