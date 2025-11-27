package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.DataPermissionsOnlyuserBo;
import org.dromara.system.domain.vo.DataPermissionsOnlyuserVo;
import org.dromara.system.domain.DataPermissionsOnlyuser;
import org.dromara.system.mapper.DataPermissionsOnlyuserMapper;
import org.dromara.system.service.IDataPermissionsOnlyuserService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 数据权限最终转换Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-26
 */
@RequiredArgsConstructor
@Service
public class DataPermissionsOnlyuserServiceImpl extends ServiceImpl<DataPermissionsOnlyuserMapper, DataPermissionsOnlyuser> implements IDataPermissionsOnlyuserService {

    private final DataPermissionsOnlyuserMapper baseMapper;

    /**
     * 查询数据权限最终转换
     *
     * @param permissionsuId 主键
     * @return 数据权限最终转换
     */
    @Override
    public DataPermissionsOnlyuserVo queryById(Long permissionsuId){
        return baseMapper.selectVoById(permissionsuId);
    }

    /**
     * 倒查主键
     *
     * @return
     */
    @Override
    public DataPermissionsOnlyuser queryByweiyi(DataPermissionsOnlyuser dpu){
        LambdaQueryWrapper<DataPermissionsOnlyuser> lamm = new LambdaQueryWrapper<>();
        lamm.eq(DataPermissionsOnlyuser::getUserId,dpu.getUserId());
        lamm.eq(DataPermissionsOnlyuser::getCompanyId,dpu.getCompanyId());
        lamm.eq(DataPermissionsOnlyuser::getDeptId,dpu.getDeptId());
        lamm.eq(DataPermissionsOnlyuser::getProjectId,dpu.getProjectId());
        lamm.eq(DataPermissionsOnlyuser::getDataobject,dpu.getDataobject());

        return this.getOne(lamm);

    }

    /**
     * 分页查询数据权限最终转换列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据权限最终转换分页列表
     */
    @Override
    public TableDataInfo<DataPermissionsOnlyuserVo> queryPageList(DataPermissionsOnlyuserBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DataPermissionsOnlyuser> lqw = buildQueryWrapper(bo);
        Page<DataPermissionsOnlyuserVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的数据权限最终转换列表
     *
     * @param bo 查询条件
     * @return 数据权限最终转换列表
     */
    @Override
    public List<DataPermissionsOnlyuserVo> queryList(DataPermissionsOnlyuserBo bo) {
        LambdaQueryWrapper<DataPermissionsOnlyuser> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DataPermissionsOnlyuser> buildQueryWrapper(DataPermissionsOnlyuserBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DataPermissionsOnlyuser> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, DataPermissionsOnlyuser::getUserId, bo.getUserId());
        lqw.eq(bo.getCompanyId() != null, DataPermissionsOnlyuser::getCompanyId, bo.getCompanyId());
        lqw.eq(bo.getProjectId() != null, DataPermissionsOnlyuser::getProjectId, bo.getProjectId());
        lqw.eq(bo.getDeptId() != null, DataPermissionsOnlyuser::getDeptId, bo.getDeptId());
        return lqw;
    }

    /**
     * 新增数据权限最终转换
     *
     * @param bo 数据权限最终转换
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(DataPermissionsOnlyuserBo bo) {
        DataPermissionsOnlyuser add = MapstructUtils.convert(bo, DataPermissionsOnlyuser.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPermissionsuId(add.getPermissionsuId());
        }
        return flag;
    }

    /**
     * 修改数据权限最终转换
     *
     * @param bo 数据权限最终转换
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(DataPermissionsOnlyuserBo bo) {
        DataPermissionsOnlyuser update = MapstructUtils.convert(bo, DataPermissionsOnlyuser.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DataPermissionsOnlyuser entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除数据权限最终转换信息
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
    public void insertByListAndIgnore(ArrayList<DataPermissionsOnlyuser> dpus) {
        baseMapper.insertByListAndIgnore(dpus.stream().toList());
    }


}
