package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IeVendorsException;
import org.dromara.system.domain.IeVendorsQxbItemLog;
import org.dromara.system.mapper.IeVendorsExceptionMapper;
import org.dromara.system.mapper.IeVendorsQxbItemLogMapper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeVendorsQxbLogBo;
import org.dromara.system.domain.vo.IeVendorsQxbLogVo;
import org.dromara.system.domain.IeVendorsQxbLog;
import org.dromara.system.mapper.IeVendorsQxbLogMapper;
import org.dromara.system.service.IIeVendorsQxbLogService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 变更记录Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-27
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsQxbLogServiceImpl extends ServiceImpl<IeVendorsQxbLogMapper, IeVendorsQxbLog> implements IIeVendorsQxbLogService {

    private final IeVendorsQxbLogMapper baseMapper;

    private final IeVendorsQxbItemLogMapper itemLogMapper;


    private final IeVendorsExceptionMapper ieVendorsExceptionMapper;


    /**
     * 查询变更记录
     *
     * @param logid 主键
     * @return 变更记录
     */
    @Override
    public IeVendorsQxbLogVo queryById(Long logid){
        return baseMapper.selectVoById(logid);
    }

    /**
     * 分页查询变更记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 变更记录分页列表
     */
    @Override
    public TableDataInfo<IeVendorsQxbLogVo> queryPageList(IeVendorsQxbLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsQxbLog> lqw = buildQueryWrapper(bo);
        Page<IeVendorsQxbLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsQxbLogVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的变更记录列表
     *
     * @param bo 查询条件
     * @return 变更记录列表
     */
    @Override
    public List<IeVendorsQxbLogVo> queryList(IeVendorsQxbLogBo bo) {
        LambdaQueryWrapper<IeVendorsQxbLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsQxbLog> buildQueryWrapper(IeVendorsQxbLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsQxbLog> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getLogid() != null, IeVendorsQxbLog::getLogid, bo.getLogid());
        lqw.eq(StringUtils.isNotBlank(bo.getEid()), IeVendorsQxbLog::getEid, bo.getEid());
        lqw.like(StringUtils.isNotBlank(bo.getName()), IeVendorsQxbLog::getName, bo.getName());
        lqw.eq(bo.getChangeDate() != null, IeVendorsQxbLog::getChangeDate, bo.getChangeDate());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), IeVendorsQxbLog::getChangeType, bo.getChangeType());
        lqw.like(StringUtils.isNotBlank(bo.getChangeTablename()), IeVendorsQxbLog::getChangeTablename, bo.getChangeTablename());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeFields()), IeVendorsQxbLog::getChangeFields, bo.getChangeFields());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeBefore()), IeVendorsQxbLog::getChangeBefore, bo.getChangeBefore());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeAfter()), IeVendorsQxbLog::getChangeAfter, bo.getChangeAfter());
        lqw.eq(bo.getInsertDate() != null, IeVendorsQxbLog::getInsertDate, bo.getInsertDate());
        lqw.eq(bo.getReadflag() != null, IeVendorsQxbLog::getReadflag, bo.getReadflag());
        lqw.eq(bo.getReaddate() != null, IeVendorsQxbLog::getReaddate, bo.getReaddate());
        lqw.eq(bo.getReadman() != null, IeVendorsQxbLog::getReadman, bo.getReadman());
        return lqw;
    }

    /**
     * 新增变更记录
     *
     * @param bo 变更记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsQxbLogBo bo) {
        IeVendorsQxbLog add = MapstructUtils.convert(bo, IeVendorsQxbLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setLogid(add.getLogid());
        }
        return flag;
    }

    /**
     * 修改变更记录
     *
     * @param bo 变更记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsQxbLogBo bo) {
        IeVendorsQxbLog update = MapstructUtils.convert(bo, IeVendorsQxbLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsQxbLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除变更记录信息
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
     * @param IeVendorsQxbLogBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsQxbLogBo> IeVendorsQxbLogBos) {
        List<IeVendorsQxbLog> IeVendorsQxbLogs = MapstructUtils.convert(IeVendorsQxbLogBos, IeVendorsQxbLog.class);
        return baseMapper.saveBatchCom(IeVendorsQxbLogs);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int readChange(String eid, Long readMan) {
        IeVendorsQxbLog update = new IeVendorsQxbLog();
        update.setReadflag(1L);
        update.setReadman(readMan);
        update.setReaddate(new Date());
        Wrapper<IeVendorsQxbLog> updateWrapper = new UpdateWrapper<IeVendorsQxbLog>().eq("eid", eid);

        IeVendorsQxbItemLog itemUpdate = new IeVendorsQxbItemLog();
        itemUpdate.setReadflag(1L);
        Wrapper<IeVendorsQxbItemLog> itemUpdateWrapper = new UpdateWrapper<IeVendorsQxbItemLog>().eq("eid", eid);
        itemLogMapper.update(itemUpdate,itemUpdateWrapper);


        IeVendorsException exception =  new IeVendorsException();
        exception.setReadflag(1L);
        exception.setReadman(readMan);
        exception.setReaddate(new Date());
        Wrapper<IeVendorsException> exceptionUpdateWrapper = new UpdateWrapper<IeVendorsException>().eq("eid", eid);

        ieVendorsExceptionMapper.update(exception, exceptionUpdateWrapper);

        //todo 还需更新负面清单表的已阅标识字段

        return baseMapper.update(update,updateWrapper);
    }

    @Override
    public Boolean hasReadDatas(String eid) {
        LambdaQueryWrapper<IeVendorsQxbLog> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeVendorsQxbLog::getEid, eid);
        lqw.eq(IeVendorsQxbLog::getReadflag, 0L);
        Long  qxblogCount = baseMapper.selectCount(lqw);

        LambdaQueryWrapper<IeVendorsQxbItemLog> lqw2 = Wrappers.lambdaQuery();
        lqw2.eq(IeVendorsQxbItemLog::getEid, eid);
        lqw2.eq(IeVendorsQxbItemLog::getReadflag, 0L);
        Long  qxbitemCount  = itemLogMapper.selectCount(lqw2);

        return qxblogCount>0 || qxbitemCount>0;
    }
}
