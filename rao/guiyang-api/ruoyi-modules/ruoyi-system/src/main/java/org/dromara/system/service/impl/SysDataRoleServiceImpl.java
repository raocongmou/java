package org.dromara.system.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysDataRoleBo;
import org.dromara.system.domain.vo.SysDataRoleVo;
import org.dromara.system.domain.SysDataRole;
import org.dromara.system.mapper.SysDataRoleMapper;
import org.dromara.system.service.ISysDataRoleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 数据权限角色信息Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-17
 */
@RequiredArgsConstructor
@Service
public class SysDataRoleServiceImpl implements ISysDataRoleService {

    private final SysDataRoleMapper baseMapper;

    /**
     * 查询数据权限角色信息
     *
     * @param dataroleId 主键
     * @return 数据权限角色信息
     */
    @Override
    public SysDataRoleVo queryById(Long dataroleId){
        return baseMapper.selectVoById(dataroleId);
    }

    /**
     * 分页查询数据权限角色信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据权限角色信息分页列表
     */
    @Override
    public TableDataInfo<SysDataRoleVo> queryPageList(SysDataRoleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysDataRole> lqw = buildQueryWrapper(bo);
        Page<SysDataRoleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的数据权限角色信息列表
     *
     * @param bo 查询条件
     * @return 数据权限角色信息列表
     */
    @Override
    public List<SysDataRoleVo> queryList(SysDataRoleBo bo) {
        LambdaQueryWrapper<SysDataRole> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 获取数据角色列表 不包含超级管理员
     * @param bo
     * @return
     */
    @Override
    public List<SysDataRoleVo> selectVoListWithoutSuper(SysDataRoleBo bo) {
        LambdaQueryWrapper<SysDataRole> lqw = buildQueryWrapper(bo);
        lqw.ne(SysDataRole::getDataroleId,1);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 分页查询数据权限角色信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据权限角色信息分页列表
     */
    @Override
    public Page<SysDataRoleVo> selectVoListPageWithoutSuper(SysDataRoleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysDataRole> lqw = buildQueryWrapper(bo);
        lqw.ne(SysDataRole::getDataroleId,1);
        Page<SysDataRoleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return result;
    }


    /**
     * 根据用户ID获取角色选择框列表
     *
     * @param userId 用户ID
     * @return 选中角色ID列表
     */
    @Override
    public List<Long> selectRoleListByUserId(Long userId) {
        List<SysDataRoleVo> list = baseMapper.selectRolesByUserId(userId);
        return StreamUtils.toList(list, SysDataRoleVo::getDataroleId);
    }


    private LambdaQueryWrapper<SysDataRole> buildQueryWrapper(SysDataRoleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysDataRole> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getRoleName()), SysDataRole::getRoleName, bo.getRoleName());
        lqw.eq(StringUtils.isNotBlank(bo.getRoleKey()), SysDataRole::getRoleKey, bo.getRoleKey());
        lqw.eq(bo.getRoleSort() != null, SysDataRole::getRoleSort, bo.getRoleSort());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), SysDataRole::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增数据权限角色信息
     *
     * @param bo 数据权限角色信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysDataRoleBo bo) {
        SysDataRole add = MapstructUtils.convert(bo, SysDataRole.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setDataroleId(add.getDataroleId());
        }
        return flag;
    }

    /**
     * 修改数据权限角色信息
     *
     * @param bo 数据权限角色信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysDataRoleBo bo) {
        SysDataRole update = MapstructUtils.convert(bo, SysDataRole.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysDataRole entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除数据权限角色信息信息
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
