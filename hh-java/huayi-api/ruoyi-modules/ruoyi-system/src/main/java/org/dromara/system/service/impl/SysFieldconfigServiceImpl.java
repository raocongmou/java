package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.SysFieldconfig;
import org.dromara.system.domain.bo.SysFieldconfigBo;
import org.dromara.system.domain.vo.SysFieldconfigVo;
import org.dromara.system.mapper.SysFieldconfigMapper;
import org.dromara.system.service.ISysFieldconfigService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 自定义列字段配置Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-14
 */
@RequiredArgsConstructor
@Service
public class SysFieldconfigServiceImpl implements ISysFieldconfigService {

    private final SysFieldconfigMapper baseMapper;

    /**
     * 查询自定义列字段配置
     *
     * @param id 主键
     * @return 自定义列字段配置
     */
    @Override
    public SysFieldconfigVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询自定义列字段配置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 自定义列字段配置分页列表
     */
    @Override
    public TableDataInfo<SysFieldconfigVo> queryPageList(SysFieldconfigBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysFieldconfig> lqw = buildQueryWrapper(bo);
        Page<SysFieldconfigVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的自定义列字段配置列表
     *
     * @param bo 查询条件
     * @return 自定义列字段配置列表
     */
    @Override
    public List<SysFieldconfigVo> queryList(SysFieldconfigBo bo) {
        LambdaQueryWrapper<SysFieldconfig> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysFieldconfig> buildQueryWrapper(SysFieldconfigBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysFieldconfig> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getStorekey()), SysFieldconfig::getStorekey, bo.getStorekey());
        lqw.eq(StringUtils.isNotBlank(bo.getStoredata()), SysFieldconfig::getStoredata, bo.getStoredata());
        lqw.eq(bo.getCreateBy()>0 && bo.getCreateBy() !=null, SysFieldconfig::getCreateBy, bo.getCreateBy());
        return lqw;
    }

    /**
     * 新增自定义列字段配置
     *
     * @param bo 自定义列字段配置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysFieldconfigBo bo) {
        SysFieldconfig add = MapstructUtils.convert(bo, SysFieldconfig.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改自定义列字段配置
     *
     * @param bo 自定义列字段配置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysFieldconfigBo bo) {
        SysFieldconfig update = MapstructUtils.convert(bo, SysFieldconfig.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysFieldconfig entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除自定义列字段配置信息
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
     * 删除信息
     * @param createbyid 创建人
     * @param storekey  自定义的缓存名
     * @return
     */
    @Override
    public int deletecColumnConfig(Long createbyid, String storekey){
        QueryWrapper<SysFieldconfig> wrapper = new QueryWrapper<>();
        wrapper.eq("create_by",createbyid).eq("storekey",storekey);
        return baseMapper.delete(wrapper);
    }
}
