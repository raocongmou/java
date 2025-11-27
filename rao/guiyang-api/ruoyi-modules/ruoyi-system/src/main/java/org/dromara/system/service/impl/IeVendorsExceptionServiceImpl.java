package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import io.seata.common.util.CollectionUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IeVendorsDevelop;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeVendorsExceptionBo;
import org.dromara.system.domain.vo.IeVendorsExceptionVo;
import org.dromara.system.domain.IeVendorsException;
import org.dromara.system.mapper.IeVendorsExceptionMapper;
import org.dromara.system.service.IIeVendorsExceptionService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 启信宝融资情况Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-03
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsExceptionServiceImpl extends ServiceImpl<IeVendorsExceptionMapper, IeVendorsException> implements IIeVendorsExceptionService {

    private final IeVendorsExceptionMapper baseMapper;

    /**
     * 查询启信宝融资情况
     *
     * @param infoid 主键
     * @return 启信宝融资情况
     */
    @Override
    public IeVendorsExceptionVo queryById(Long infoid){
        return baseMapper.selectVoById(infoid);
    }

    /**
     * 分页查询启信宝融资情况列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝融资情况分页列表
     */
    @Override
    public TableDataInfo<IeVendorsExceptionVo> queryPageList(IeVendorsExceptionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsException> lqw = buildQueryWrapper(bo);
        Page<IeVendorsExceptionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsExceptionVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的启信宝融资情况列表
     *
     * @param bo 查询条件
     * @return 启信宝融资情况列表
     */
    @Override
    public List<IeVendorsExceptionVo> queryList(IeVendorsExceptionBo bo) {
        LambdaQueryWrapper<IeVendorsException> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsException> buildQueryWrapper(IeVendorsExceptionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsException> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getInfoid() != null, IeVendorsException::getInfoid, bo.getInfoid());
//        lqw.in(CollectionUtils.isNotEmpty(bo.getChangeTablenames()), IeVendorsException::getChangeTablename, bo.getChangeTablenames());
        lqw.eq(StringUtils.isNotEmpty(bo.getChangeTablename()), IeVendorsException::getChangeTablename, bo.getChangeTablename());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), IeVendorsException::getChangeType, bo.getChangeType());
        lqw.eq(StringUtils.isNotBlank(bo.getEid()), IeVendorsException::getEid, bo.getEid());
        lqw.eq(StringUtils.isNotBlank(bo.getNumber()), IeVendorsException::getNumber, bo.getNumber());
        lqw.eq(bo.getInfoDate() != null, IeVendorsException::getInfoDate, bo.getInfoDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAmount()), IeVendorsException::getAmount, bo.getAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), IeVendorsException::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getCourt()), IeVendorsException::getCourt, bo.getCourt());
        lqw.eq(StringUtils.isNotBlank(bo.getCaseCause()), IeVendorsException::getCaseCause, bo.getCaseCause());
        lqw.eq(bo.getHearingDate() != null, IeVendorsException::getHearingDate, bo.getHearingDate());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), IeVendorsException::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getResult()), IeVendorsException::getResult, bo.getResult());
        lqw.eq(StringUtils.isNotBlank(bo.getTags()), IeVendorsException::getTags, bo.getTags());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), IeVendorsException::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getPeople()), IeVendorsException::getPeople, bo.getPeople());
        lqw.eq(StringUtils.isNotBlank(bo.getPeople01()), IeVendorsException::getPeople01, bo.getPeople01());
        lqw.eq(StringUtils.isNotBlank(bo.getRole()), IeVendorsException::getRole, bo.getRole());
        lqw.eq(StringUtils.isNotBlank(bo.getInReason()), IeVendorsException::getInReason, bo.getInReason());
        lqw.eq(bo.getInDate() != null, IeVendorsException::getInDate, bo.getInDate());
        lqw.eq(StringUtils.isNotBlank(bo.getOutReason()), IeVendorsException::getOutReason, bo.getOutReason());
        lqw.eq(bo.getOutDate() != null, IeVendorsException::getOutDate, bo.getOutDate());
        lqw.eq(bo.getReadflag() != null, IeVendorsException::getReadflag, bo.getReadflag());
        lqw.eq(bo.getReaddate() != null, IeVendorsException::getReaddate, bo.getReaddate());
        lqw.eq(bo.getReadman() != null, IeVendorsException::getReadman, bo.getReadman());
        return lqw;
    }

    /**
     * 新增启信宝融资情况
     *
     * @param bo 启信宝融资情况
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsExceptionBo bo) {
        IeVendorsException add = MapstructUtils.convert(bo, IeVendorsException.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInfoid(add.getInfoid());
        }
        return flag;
    }

    /**
     * 修改启信宝融资情况
     *
     * @param bo 启信宝融资情况
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsExceptionBo bo) {
        IeVendorsException update = MapstructUtils.convert(bo, IeVendorsException.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsException entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除启信宝融资情况信息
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
     * @param IeVendorsExceptionBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsExceptionBo> IeVendorsExceptionBos) {
        List<IeVendorsException> IeVendorsExceptions = MapstructUtils.convert(IeVendorsExceptionBos, IeVendorsException.class);
        return baseMapper.saveBatchCom(IeVendorsExceptions);
    }
}
