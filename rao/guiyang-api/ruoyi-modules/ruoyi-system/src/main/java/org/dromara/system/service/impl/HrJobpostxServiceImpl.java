package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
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
import org.dromara.system.domain.bo.HrJobpostxBo;
import org.dromara.system.domain.vo.HrJobpostxVo;
import org.dromara.system.domain.HrJobpostx;
import org.dromara.system.mapper.HrJobpostxMapper;
import org.dromara.system.service.IHrJobpostxService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-10
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HrJobpostxServiceImpl extends ServiceImpl<HrJobpostxMapper, HrJobpostx> implements IHrJobpostxService {

    private final HrJobpostxMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param JobPostID 主键
     * @return 【请填写功能名称】
     */
    @Override
    public HrJobpostxVo queryById(Long JobPostID){
        return baseMapper.selectVoById(JobPostID);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<HrJobpostxVo> queryPageList(HrJobpostxBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HrJobpostx> lqw = buildQueryWrapper(bo);
        Page<HrJobpostxVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HrJobpostxVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<HrJobpostxVo> queryList(HrJobpostxBo bo) {
        LambdaQueryWrapper<HrJobpostx> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HrJobpostx> buildQueryWrapper(HrJobpostxBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HrJobpostx> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HrJobpostxBo bo) {
        HrJobpostx add = MapstructUtils.convert(bo, HrJobpostx.class);
        validEntityBeforeSave(add);
        return baseMapper.insert(add) > 0;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HrJobpostxBo bo) {
        HrJobpostx update = MapstructUtils.convert(bo, HrJobpostx.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HrJobpostx entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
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
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HrJobpostxBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HrJobpostxBo> HrJobpostxBos) {
        List<HrJobpostx> HrJobpostxs = BeanUtil.copyToList(HrJobpostxBos, HrJobpostx.class);
        return baseMapper.saveBatchCom(HrJobpostxs);
    }
}
