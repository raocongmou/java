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
import org.dromara.system.domain.bo.RolelimitColumnBo;
import org.dromara.system.domain.vo.RolelimitColumnVo;
import org.dromara.system.domain.RolelimitColumn;
import org.dromara.system.mapper.RolelimitColumnMapper;
import org.dromara.system.service.IRolelimitColumnService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 角色数据字段权限Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-16
 */
@RequiredArgsConstructor
@Service
public class RolelimitColumnServiceImpl implements IRolelimitColumnService {

    private final RolelimitColumnMapper baseMapper;

    /**
     * 查询角色数据字段权限
     *
     * @param rolecolumnId 主键
     * @return 角色数据字段权限
     */
    @Override
    public RolelimitColumnVo queryById(Long rolecolumnId){
        return baseMapper.selectVoById(rolecolumnId);
    }

    /**
     * 分页查询角色数据字段权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 角色数据字段权限分页列表
     */
    @Override
    public TableDataInfo<RolelimitColumnVo> queryPageList(RolelimitColumnBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<RolelimitColumn> lqw = buildQueryWrapper(bo);
        Page<RolelimitColumnVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的角色数据字段权限列表
     *
     * @param bo 查询条件
     * @return 角色数据字段权限列表
     */
    @Override
    public List<RolelimitColumnVo> queryList(RolelimitColumnBo bo) {
        LambdaQueryWrapper<RolelimitColumn> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<RolelimitColumn> buildQueryWrapper(RolelimitColumnBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<RolelimitColumn> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getRoletableId() != null, RolelimitColumn::getRoletableId, bo.getRoletableId());
        lqw.like(StringUtils.isNotBlank(bo.getColumnName()), RolelimitColumn::getColumnName, bo.getColumnName());
        lqw.eq(StringUtils.isNotBlank(bo.getColumnComment()), RolelimitColumn::getColumnComment, bo.getColumnComment());
        lqw.eq(StringUtils.isNotBlank(bo.getColumnType()), RolelimitColumn::getColumnType, bo.getColumnType());
        lqw.eq(bo.getSort() != null, RolelimitColumn::getSort, bo.getSort());
        return lqw;
    }

    /**
     * 新增角色数据字段权限
     *
     * @param bo 角色数据字段权限
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(RolelimitColumnBo bo) {
        RolelimitColumn add = MapstructUtils.convert(bo, RolelimitColumn.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setRolecolumnId(add.getRolecolumnId());
        }
        return flag;
    }

    /**
     * 修改角色数据字段权限
     *
     * @param bo 角色数据字段权限
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(RolelimitColumnBo bo) {
        RolelimitColumn update = MapstructUtils.convert(bo, RolelimitColumn.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(RolelimitColumn entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除角色数据字段权限信息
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
