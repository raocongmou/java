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
import org.dromara.system.domain.bo.UserDeptBo;
import org.dromara.system.domain.vo.UserDeptVo;
import org.dromara.system.domain.UserDept;
import org.dromara.system.mapper.UserDeptMapper;
import org.dromara.system.service.IUserDeptService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 部门用户关联Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-24
 */
@RequiredArgsConstructor
@Service
public class UserDeptServiceImpl implements IUserDeptService {

    private final UserDeptMapper baseMapper;

    /**
     * 查询部门用户关联
     *
     * @param userId 主键
     * @return 部门用户关联
     */
    @Override
    public UserDeptVo queryById(Long userId){
        return baseMapper.selectVoById(userId);
    }

    /**
     * 分页查询部门用户关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 部门用户关联分页列表
     */
    @Override
    public TableDataInfo<UserDeptVo> queryPageList(UserDeptBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UserDept> lqw = buildQueryWrapper(bo);
        Page<UserDeptVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的部门用户关联列表
     *
     * @param bo 查询条件
     * @return 部门用户关联列表
     */
    @Override
    public List<UserDeptVo> queryList(UserDeptBo bo) {
        LambdaQueryWrapper<UserDept> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UserDept> buildQueryWrapper(UserDeptBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UserDept> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, UserDept::getUserId, bo.getUserId());
        lqw.eq(bo.getDeptId() != null, UserDept::getDeptId, bo.getDeptId());
        return lqw;
    }

    /**
     * 新增部门用户关联
     *
     * @param bo 部门用户关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UserDeptBo bo) {
        UserDept add = MapstructUtils.convert(bo, UserDept.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setUserId(add.getUserId());
        }
        return flag;
    }

    /**
     * 修改部门用户关联
     *
     * @param bo 部门用户关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UserDeptBo bo) {
        UserDept update = MapstructUtils.convert(bo, UserDept.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UserDept entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除部门用户关联信息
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
