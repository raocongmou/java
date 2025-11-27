package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import org.dromara.common.core.exception.ServiceException;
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
import org.dromara.system.domain.bo.TMiddlegroundConfigBo;
import org.dromara.system.domain.vo.TMiddlegroundConfigVo;
import org.dromara.system.domain.TMiddlegroundConfig;
import org.dromara.system.mapper.TMiddlegroundConfigMapper;
import org.dromara.system.service.ITMiddlegroundConfigService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 控制台数据权限设置Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-06
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class TMiddlegroundConfigServiceImpl extends ServiceImpl<TMiddlegroundConfigMapper, TMiddlegroundConfig> implements ITMiddlegroundConfigService {

    private final TMiddlegroundConfigMapper baseMapper;

    /**
     * 查询控制台数据权限设置
     *
     * @param pkid 主键
     * @return 控制台数据权限设置
     */
    @Override
    public TMiddlegroundConfigVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询控制台数据权限设置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 控制台数据权限设置分页列表
     */
    @Override
    public TableDataInfo<TMiddlegroundConfigVo> queryPageList(TMiddlegroundConfigBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TMiddlegroundConfig> lqw = buildQueryWrapper(bo);
        Page<TMiddlegroundConfigVo> result = baseMapper.selectVoPageV(pageQuery.build(), lqw);
        List<TMiddlegroundConfigVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的控制台数据权限设置列表
     *
     * @param bo 查询条件
     * @return 控制台数据权限设置列表
     */
    @Override
    public List<TMiddlegroundConfigVo> queryList(TMiddlegroundConfigBo bo) {
        LambdaQueryWrapper<TMiddlegroundConfig> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TMiddlegroundConfig> buildQueryWrapper(TMiddlegroundConfigBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TMiddlegroundConfig> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, TMiddlegroundConfig::getPkid, bo.getPkid());
        lqw.eq(bo.getEmpid() != null, TMiddlegroundConfig::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getDataobj()), TMiddlegroundConfig::getDataobj, bo.getDataobj());
        lqw.eq(bo.getVisible() != null, TMiddlegroundConfig::getVisible, bo.getVisible());
        lqw.eq(StringUtils.isNotBlank(bo.getScope()), TMiddlegroundConfig::getScope, bo.getScope());
        return lqw;
    }

    /**
     * 新增控制台数据权限设置
     *
     * @param bo 控制台数据权限设置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TMiddlegroundConfigBo bo) {
        TMiddlegroundConfig add = MapstructUtils.convert(bo, TMiddlegroundConfig.class);
        //判断数据对象是否已经存在
        LambdaQueryWrapper<TMiddlegroundConfig> lqw = new LambdaQueryWrapper<>();
        lqw.eq(TMiddlegroundConfig::getDataobj, bo.getDataobj());
        lqw.eq(TMiddlegroundConfig::getEmpid, bo.getEmpid());
        if (count(lqw) > 0) {
            throw new ServiceException("数据对象已经存在");
        }

        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改控制台数据权限设置
     *
     * @param bo 控制台数据权限设置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TMiddlegroundConfigBo bo) {
        TMiddlegroundConfig update = MapstructUtils.convert(bo, TMiddlegroundConfig.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TMiddlegroundConfig entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除控制台数据权限设置信息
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
     * @param TMiddlegroundConfigBos
     * @return
    */
    @Override
    public boolean insertBatch(List<TMiddlegroundConfigBo> TMiddlegroundConfigBos) {
        List<TMiddlegroundConfig> TMiddlegroundConfigs = BeanUtil.copyToList(TMiddlegroundConfigBos, TMiddlegroundConfig.class);
        return baseMapper.saveBatchCom(TMiddlegroundConfigs);
    }
}
