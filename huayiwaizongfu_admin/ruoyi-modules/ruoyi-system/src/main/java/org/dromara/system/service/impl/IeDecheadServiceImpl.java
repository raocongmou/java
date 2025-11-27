package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeDechead;
import org.dromara.system.domain.bo.IeDecheadBo;
import org.dromara.system.domain.vo.IeDecheadVo;
import org.dromara.system.mapper.IeDecheadMapper;
import org.dromara.system.service.IIeDecheadService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 进出口报关单Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-14
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeDecheadServiceImpl extends ServiceImpl<IeDecheadMapper, IeDechead> implements IIeDecheadService {

    private final IeDecheadMapper baseMapper;

    /**
     * 查询进出口报关单
     *
     * @param pkid 主键
     * @return 进出口报关单
     */
    @Override
    public IeDecheadVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询进出口报关单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进出口报关单分页列表
     */
    @Override
    public TableDataInfo<IeDecheadVo> queryPageList(IeDecheadBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeDechead> lqw = buildQueryWrapper(bo);
        Page<IeDecheadVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeDecheadVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的进出口报关单列表
     *
     * @param bo 查询条件
     * @return 进出口报关单列表
     */
    @Override
    public List<IeDecheadVo> queryList(IeDecheadBo bo) {
        LambdaQueryWrapper<IeDechead> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeDechead> buildQueryWrapper(IeDecheadBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeDechead> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeDechead::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getEntryId()), IeDechead::getEntryId, bo.getEntryId());
        lqw.eq(StringUtils.isNotBlank(bo.getConsno()), IeDechead::getConsno, bo.getConsno());
        lqw.like(StringUtils.isNotBlank(bo.getConsName()), IeDechead::getConsName, bo.getConsName());
        lqw.eq(StringUtils.isNotBlank(bo.getProtocolno()), IeDechead::getProtocolno, bo.getProtocolno());
        lqw.eq(bo.getEmployeeid() != null, IeDechead::getEmployeeid, bo.getEmployeeid());
        lqw.eq(bo.getDeptid() != null, IeDechead::getDeptid, bo.getDeptid());
        lqw.eq(bo.getEmpid() != null, IeDechead::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IeDechead::getInvoiceno, bo.getInvoiceno());
        lqw.eq(bo.getInvid() != null, IeDechead::getInvid, bo.getInvid());
        lqw.eq(bo.getExchrate() != null, IeDechead::getExchrate, bo.getExchrate());
        lqw.eq(StringUtils.isNotBlank(bo.getDocstatus()), IeDechead::getDocstatus, bo.getDocstatus());
        lqw.eq(StringUtils.isNotBlank(bo.getNoteS()), IeDechead::getNoteS, bo.getNoteS());
        lqw.eq(bo.getInvoicedate() != null, IeDechead::getInvoicedate, bo.getInvoicedate());
        lqw.eq(StringUtils.isNotBlank(bo.getSealno()), IeDechead::getSealno, bo.getSealno());
        lqw.eq(bo.getMatchflag() != null, IeDechead::getMatchflag, bo.getMatchflag());
        lqw.eq(bo.getMatchdate() != null, IeDechead::getMatchdate, bo.getMatchdate());
        lqw.eq(bo.getConfirm() != null, IeDechead::getConfirm, bo.getConfirm());
        lqw.eq(bo.getConfirmid() != null, IeDechead::getConfirmid, bo.getConfirmid());
        lqw.eq(bo.getConfirmdate() != null, IeDechead::getConfirmdate, bo.getConfirmdate());
        lqw.eq(bo.getRelaseid() != null, IeDechead::getRelaseid, bo.getRelaseid());
        lqw.eq(bo.getRelasedate() != null, IeDechead::getRelasedate, bo.getRelasedate());
        lqw.eq(bo.getStatusflag() != null, IeDechead::getStatusflag, bo.getStatusflag());
        lqw.eq(bo.getHxflag() != null, IeDechead::getHxflag, bo.getHxflag());
        lqw.eq(bo.getRzflag() != null, IeDechead::getRzflag, bo.getRzflag());
        lqw.eq(bo.getTaxflag() != null, IeDechead::getTaxflag, bo.getTaxflag());
        lqw.eq(bo.getSbflag() != null, IeDechead::getSbflag, bo.getSbflag());
        lqw.eq(bo.getCrdate() != null, IeDechead::getCrdate, bo.getCrdate());
        return lqw;
    }

    /**
     * 新增进出口报关单
     *
     * @param bo 进出口报关单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeDecheadBo bo) {
        IeDechead add = MapstructUtils.convert(bo, IeDechead.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改进出口报关单
     *
     * @param bo 进出口报关单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeDecheadBo bo) {
        IeDechead update = MapstructUtils.convert(bo, IeDechead.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeDechead entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除进出口报关单信息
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
     * @param IeDecheadBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeDecheadBo> IeDecheadBos) {
        List<IeDechead> IeDecheads = BeanUtil.copyToList(IeDecheadBos, IeDechead.class);
        return baseMapper.saveBatchCom(IeDecheads);
    }
}
