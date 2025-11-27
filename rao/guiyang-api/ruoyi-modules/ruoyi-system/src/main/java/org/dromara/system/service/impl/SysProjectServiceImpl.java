package org.dromara.system.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysProjectBo;
import org.dromara.system.domain.vo.SysProjectVo;
import org.dromara.system.domain.SysProject;
import org.dromara.system.mapper.SysProjectMapper;
import org.dromara.system.service.ISysProjectService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 项目Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-24
 */
@RequiredArgsConstructor
@Service
public class SysProjectServiceImpl implements ISysProjectService {

    private final SysProjectMapper baseMapper;

    /**
     * 查询项目
     *
     * @param projectId 主键
     * @return 项目
     */
    @Override
    public SysProjectVo queryById(Long projectId){
        return baseMapper.selectVoById(projectId);
    }

    /**
     * 分页查询项目列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目分页列表
     */
    @Override
    public TableDataInfo<SysProjectVo> queryPageList(SysProjectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysProject> lqw = buildQueryWrapper(bo);
        Page<SysProjectVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的项目列表
     *
     * @param bo 查询条件
     * @return 项目列表
     */
    @Override
    public List<SysProjectVo> queryList(SysProjectBo bo) {
        LambdaQueryWrapper<SysProject> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysProject> buildQueryWrapper(SysProjectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysProject> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getProjectTitle()), SysProject::getProjectTitle, bo.getProjectTitle());
        return lqw;
    }

    /**
     * 新增项目
     *
     * @param bo 项目
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysProjectBo bo) {
        SysProject add = MapstructUtils.convert(bo, SysProject.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setProjectId(add.getProjectId());
        }
        return flag;
    }

    /**
     * 修改项目
     *
     * @param bo 项目
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysProjectBo bo) {
        SysProject update = MapstructUtils.convert(bo, SysProject.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysProject entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除项目信息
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
