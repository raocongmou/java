package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysUserDataroleBo;
import org.dromara.system.domain.vo.SysUserDataroleVo;
import org.dromara.system.domain.SysUserDatarole;
import org.dromara.system.mapper.SysUserDataroleMapper;
import org.dromara.system.service.ISysUserDataroleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户和数据角色关联Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-17
 */
@RequiredArgsConstructor
@Service
public class SysUserDataroleServiceImpl extends ServiceImpl<SysUserDataroleMapper,SysUserDatarole> implements ISysUserDataroleService {

    private final SysUserDataroleMapper baseMapper;

    /**
     * 查询用户和数据角色关联
     *
     * @param userId 主键
     * @return 用户和数据角色关联
     */
    @Override
    public SysUserDataroleVo queryById(Long userId){
        return baseMapper.selectVoById(userId);
    }

    /**
     * 分页查询用户和数据角色关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户和数据角色关联分页列表
     */
    @Override
    public TableDataInfo<SysUserDataroleVo> queryPageList(SysUserDataroleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysUserDatarole> lqw = buildQueryWrapper(bo);
        Page<SysUserDataroleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户和数据角色关联列表
     *
     * @param bo 查询条件
     * @return 用户和数据角色关联列表
     */
    @Override
    public List<SysUserDataroleVo> queryList(SysUserDataroleBo bo) {
        LambdaQueryWrapper<SysUserDatarole> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysUserDatarole> buildQueryWrapper(SysUserDataroleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysUserDatarole> lqw = Wrappers.lambdaQuery();

        lqw.eq(bo.getUserId() != null, SysUserDatarole::getUserId, bo.getUserId());
        lqw.eq(bo.getDataroleId() != null, SysUserDatarole::getDataroleId, bo.getDataroleId());

        return lqw;
    }

    /**
     * 新增用户和数据角色关联
     *
     * @param bo 用户和数据角色关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysUserDataroleBo bo) {
        SysUserDatarole add = MapstructUtils.convert(bo, SysUserDatarole.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setUserId(add.getUserId());
        }
        return flag;
    }

    /**
     * 修改用户和数据角色关联
     *
     * @param bo 用户和数据角色关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysUserDataroleBo bo) {
        SysUserDatarole update = MapstructUtils.convert(bo, SysUserDatarole.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysUserDatarole entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户和数据角色关联信息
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
