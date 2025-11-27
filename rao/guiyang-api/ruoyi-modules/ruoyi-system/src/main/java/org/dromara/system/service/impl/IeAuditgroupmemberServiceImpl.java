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
import org.dromara.system.domain.bo.IeAuditgroupmemberBo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.IeAuditgroupmember;
import org.dromara.system.mapper.IeAuditgroupmemberMapper;
import org.dromara.system.service.IIeAuditgroupmemberService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 审批组详情Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-04
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeAuditgroupmemberServiceImpl extends ServiceImpl<IeAuditgroupmemberMapper, IeAuditgroupmember> implements IIeAuditgroupmemberService {

    private final IeAuditgroupmemberMapper baseMapper;

    /**
     * 查询审批组详情
     *
     * @param pkid 主键
     * @return 审批组详情
     */
    @Override
    public IeAuditgroupmemberVo queryById(Long pkid){
        return baseMapper.selectVById(pkid);
    }

    /**
     * 分页查询审批组详情列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批组详情分页列表
     */
    @Override
    public TableDataInfo<IeAuditgroupmemberVo> queryPageList(IeAuditgroupmemberBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeAuditgroupmember> lqw = buildQueryWrapper(bo);
        Page<IeAuditgroupmemberVo> result = baseMapper.selectVoPagep(pageQuery.build(), lqw);
        List<IeAuditgroupmemberVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的审批组详情列表
     *
     * @param bo 查询条件
     * @return 审批组详情列表
     */
    @Override
    public List<IeAuditgroupmemberVo> queryList(IeAuditgroupmemberBo bo) {
        LambdaQueryWrapper<IeAuditgroupmember> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeAuditgroupmember> buildQueryWrapper(IeAuditgroupmemberBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeAuditgroupmember> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeAuditgroupmember::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditgroupno()), IeAuditgroupmember::getAuditgroupno, bo.getAuditgroupno());
        lqw.eq(bo.getDeptid() != null, IeAuditgroupmember::getDeptid, bo.getDeptid());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), IeAuditgroupmember::getObjectno, bo.getObjectno());
        lqw.eq(bo.getAuditclass() != null, IeAuditgroupmember::getAuditclass, bo.getAuditclass());
        lqw.eq(bo.getAudittype() != null, IeAuditgroupmember::getAudittype, bo.getAudittype());
        lqw.eq(bo.getEmployeeid() != null, IeAuditgroupmember::getEmployeeid, bo.getEmployeeid());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditcomm()), IeAuditgroupmember::getAuditcomm, bo.getAuditcomm());
        lqw.eq(bo.getDeptid1() != null, IeAuditgroupmember::getDeptid1, bo.getDeptid1());
        lqw.eq(StringUtils.isNotBlank(bo.getContral()), IeAuditgroupmember::getContral, bo.getContral());
        return lqw;
    }

    /**
     * 新增审批组详情
     *
     * @param bo 审批组详情
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeAuditgroupmemberBo bo) {
        IeAuditgroupmember add = MapstructUtils.convert(bo, IeAuditgroupmember.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改审批组详情
     *
     * @param bo 审批组详情
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeAuditgroupmemberBo bo) {
        IeAuditgroupmember update = MapstructUtils.convert(bo, IeAuditgroupmember.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeAuditgroupmember entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除审批组详情信息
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
     * @param IeAuditgroupmemberBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeAuditgroupmemberBo> IeAuditgroupmemberBos) {
        List<IeAuditgroupmember> IeAuditgroupmembers = BeanUtil.copyToList(IeAuditgroupmemberBos, IeAuditgroupmember.class);
        return baseMapper.saveBatchCom(IeAuditgroupmembers);
    }

    @Override
    public IeAuditgroupmemberVo queryVById(Long pkid) {
        return null;
    }
}
