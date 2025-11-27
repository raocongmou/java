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
import org.dromara.system.domain.bo.IeVendorsQxbItemLogBo;
import org.dromara.system.domain.vo.IeVendorsQxbItemLogVo;
import org.dromara.system.domain.IeVendorsQxbItemLog;
import org.dromara.system.mapper.IeVendorsQxbItemLogMapper;
import org.dromara.system.service.IIeVendorsQxbItemLogService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 变更记录子Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-27
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsQxbItemLogServiceImpl extends ServiceImpl<IeVendorsQxbItemLogMapper, IeVendorsQxbItemLog> implements IIeVendorsQxbItemLogService {

    private final IeVendorsQxbItemLogMapper baseMapper;

    /**
     * 查询变更记录子
     *
     * @param logid 主键
     * @return 变更记录子
     */
    @Override
    public IeVendorsQxbItemLogVo queryById(Long logid){
        IeVendorsQxbItemLogVo ieVendorsQxbItemLogVo = baseMapper.selectVoById(logid);
        CommTools.clearStrBlankone(ieVendorsQxbItemLogVo);
        return ieVendorsQxbItemLogVo;
    }

    /**
     * 分页查询变更记录子列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 变更记录子分页列表
     */
    @Override
    public TableDataInfo<IeVendorsQxbItemLogVo> queryPageList(IeVendorsQxbItemLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsQxbItemLog> lqw = buildQueryWrapper(bo);
        Page<IeVendorsQxbItemLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsQxbItemLogVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的变更记录子列表
     *
     * @param bo 查询条件
     * @return 变更记录子列表
     */
    @Override
    public List<IeVendorsQxbItemLogVo> queryList(IeVendorsQxbItemLogBo bo) {
        LambdaQueryWrapper<IeVendorsQxbItemLog> lqw = buildQueryWrapper(bo);
        List<IeVendorsQxbItemLogVo> ieVendorsQxbItemLogVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(ieVendorsQxbItemLogVos);
        return ieVendorsQxbItemLogVos;
    }

    private LambdaQueryWrapper<IeVendorsQxbItemLog> buildQueryWrapper(IeVendorsQxbItemLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsQxbItemLog> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getLogid() != null, IeVendorsQxbItemLog::getLogid, bo.getLogid());
        lqw.eq(bo.getEid() != null, IeVendorsQxbItemLog::getEid, bo.getEid());
        lqw.like(StringUtils.isNotBlank(bo.getName()), IeVendorsQxbItemLog::getName, bo.getName());
        lqw.eq(bo.getChangeDate() != null, IeVendorsQxbItemLog::getChangeDate, bo.getChangeDate());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), IeVendorsQxbItemLog::getChangeType, bo.getChangeType());
        lqw.like(StringUtils.isNotBlank(bo.getChangeTablename()), IeVendorsQxbItemLog::getChangeTablename, bo.getChangeTablename());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeField()), IeVendorsQxbItemLog::getChangeField, bo.getChangeField());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeBefore()), IeVendorsQxbItemLog::getChangeBefore, bo.getChangeBefore());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeAfter()), IeVendorsQxbItemLog::getChangeAfter, bo.getChangeAfter());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeId()), IeVendorsQxbItemLog::getChangeId, bo.getChangeId());

        return lqw;
    }

    /**
     * 新增变更记录子
     *
     * @param bo 变更记录子
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsQxbItemLogBo bo) {
        IeVendorsQxbItemLog add = MapstructUtils.convert(bo, IeVendorsQxbItemLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLogid(add.getLogid());
        }
        return flag;
    }

    /**
     * 修改变更记录子
     *
     * @param bo 变更记录子
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsQxbItemLogBo bo) {
        IeVendorsQxbItemLog update = MapstructUtils.convert(bo, IeVendorsQxbItemLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsQxbItemLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除变更记录子信息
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
     * @param IeVendorsQxbItemLogBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsQxbItemLogBo> IeVendorsQxbItemLogBos) {
        List<IeVendorsQxbItemLog> IeVendorsQxbItemLogs = MapstructUtils.convert(IeVendorsQxbItemLogBos, IeVendorsQxbItemLog.class);
        return baseMapper.saveBatchCom(IeVendorsQxbItemLogs);
    }
}
