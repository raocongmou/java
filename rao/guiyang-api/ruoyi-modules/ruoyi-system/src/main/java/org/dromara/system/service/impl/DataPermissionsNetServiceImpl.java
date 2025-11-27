package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.DataPermissionsNetBo;
import org.dromara.system.domain.vo.DataPermissionsNetVo;
import org.dromara.system.domain.DataPermissionsNet;
import org.dromara.system.mapper.DataPermissionsNetMapper;
import org.dromara.system.service.IDataPermissionsNetService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * data_permissions和data_permissions_onlyuser的id关联Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-26
 */
@RequiredArgsConstructor
@Service
public class DataPermissionsNetServiceImpl extends ServiceImpl<DataPermissionsNetMapper,DataPermissionsNet> implements IDataPermissionsNetService {

    private final DataPermissionsNetMapper baseMapper;

    /**
     * 查询data_permissions和data_permissions_onlyuser的id关联
     *
     * @param pkid 主键
     * @return data_permissions和data_permissions_onlyuser的id关联
     */
    @Override
    public DataPermissionsNetVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询data_permissions和data_permissions_onlyuser的id关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return data_permissions和data_permissions_onlyuser的id关联分页列表
     */
    @Override
    public TableDataInfo<DataPermissionsNetVo> queryPageList(DataPermissionsNetBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DataPermissionsNet> lqw = buildQueryWrapper(bo);
        Page<DataPermissionsNetVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的data_permissions和data_permissions_onlyuser的id关联列表
     *
     * @param bo 查询条件
     * @return data_permissions和data_permissions_onlyuser的id关联列表
     */
    @Override
    public List<DataPermissionsNetVo> queryList(DataPermissionsNetBo bo) {
        LambdaQueryWrapper<DataPermissionsNet> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DataPermissionsNet> buildQueryWrapper(DataPermissionsNetBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DataPermissionsNet> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPermissionsuId() != null, DataPermissionsNet::getPermissionsuId, bo.getPermissionsuId());
        lqw.eq(bo.getPermissionsId() != null, DataPermissionsNet::getPermissionsId, bo.getPermissionsId());
        return lqw;
    }

    /**
     * 新增data_permissions和data_permissions_onlyuser的id关联
     *
     * @param bo data_permissions和data_permissions_onlyuser的id关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(DataPermissionsNetBo bo) {
        DataPermissionsNet add = MapstructUtils.convert(bo, DataPermissionsNet.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改data_permissions和data_permissions_onlyuser的id关联
     *
     * @param bo data_permissions和data_permissions_onlyuser的id关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(DataPermissionsNetBo bo) {
        DataPermissionsNet update = MapstructUtils.convert(bo, DataPermissionsNet.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DataPermissionsNet entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除data_permissions和data_permissions_onlyuser的id关联信息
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
    public void insertByListAndReplace(List<DataPermissionsNet> arraysnet) {
        baseMapper.insertByListAndReplace(arraysnet);
    }


}
