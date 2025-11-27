package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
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
import org.dromara.system.domain.HrDepartmentx;
import org.dromara.system.domain.IeAuditgroupmember;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeAuditgroupBo;
import org.dromara.system.domain.vo.IeAuditgroupVo;
import org.dromara.system.domain.IeAuditgroup;
import org.dromara.system.mapper.IeAuditgroupMapper;
import org.dromara.system.service.IIeAuditgroupService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 审批组Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-04
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeAuditgroupServiceImpl extends ServiceImpl<IeAuditgroupMapper, IeAuditgroup> implements IIeAuditgroupService {

    private final IeAuditgroupMapper baseMapper;
    @Autowired
    private HrDepartmentxServiceImpl hrDepartmentxService;
    /**
     * 查询审批组
     *
     * @param AuditGroupID 主键
     * @return 审批组
     */
    @Override
    public IeAuditgroupVo queryById(Long AuditGroupID){
        IeAuditgroupVo ieAuditgroupVo = baseMapper.selectVoById(AuditGroupID);
        //查询部门名称
        HrDepartmentx dept = hrDepartmentxService.getById(ieAuditgroupVo.getDeptID());
        ieAuditgroupVo.setDeptName(dept.getDeptname());
        return ieAuditgroupVo;
    }

    /**
     * 分页查询审批组列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批组分页列表
     */
    @Override
    public TableDataInfo<IeAuditgroupVo> queryPageList(IeAuditgroupBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeAuditgroup> lqw = buildQueryWrapper(bo);
        Page<IeAuditgroupVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeAuditgroupVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的审批组列表
     *
     * @param bo 查询条件
     * @return 审批组列表
     */
    @Override
    public List<IeAuditgroupVo> queryList(IeAuditgroupBo bo) {
        LambdaQueryWrapper<IeAuditgroup> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeAuditgroup> buildQueryWrapper(IeAuditgroupBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeAuditgroup> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getAuditGroupID() != null, IeAuditgroup::getAuditGroupID, bo.getAuditGroupID());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditGroupNo()), IeAuditgroup::getAuditGroupNo, bo.getAuditGroupNo());
        lqw.eq(bo.getDeptID() != null, IeAuditgroup::getDeptID, bo.getDeptID());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectNo()), IeAuditgroup::getObjectNo, bo.getObjectNo());
        lqw.eq(bo.getAuditClass() != null, IeAuditgroup::getAuditClass, bo.getAuditClass());
        lqw.eq(StringUtils.isNotBlank(bo.getContral()), IeAuditgroup::getContral, bo.getContral());
        lqw.eq(bo.getAudittype() != null, IeAuditgroup::getAudittype, bo.getAudittype());
        lqw.eq(bo.getConditionFlag() != null, IeAuditgroup::getConditionFlag, bo.getConditionFlag());
        return lqw;
    }

    /**
     * 新增审批组
     *
     * @param bo 审批组
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeAuditgroupBo bo) {
        IeAuditgroup add = MapstructUtils.convert(bo, IeAuditgroup.class);
        HashMap<String, Object> pgetauditgroupno = baseMapper.pgetauditgroupno();
        add.setAuditGroupNo(Convert.toStr(pgetauditgroupno.get("AuditGroupNo")));
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setAuditGroupID(add.getAuditGroupID());
        }
        return flag;
    }

    /**
     * 修改审批组
     *
     * @param bo 审批组
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeAuditgroupBo bo) {
        IeAuditgroup update = MapstructUtils.convert(bo, IeAuditgroup.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeAuditgroup entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除审批组信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
            //检查ids不能为空
            if(CollUtil.isEmpty(ids)){
                throw new ServiceException("请选择需要删除的审批组");
            }
        }
        //同时删除ie_auditgroupmember 表中的内容
        String format = StrUtil.format("SELECT ag.AuditGroupNo FROM IE_AuditGroup ag WHERE ag.AuditGroupID IN ({})", Convert.toStrArray(ids));
        LambdaUpdateWrapper<IeAuditgroupmember> luwmember = Wrappers.lambdaUpdate(IeAuditgroupmember.class);
        luwmember.inSql(IeAuditgroupmember::getAuditgroupno, format);
        Db.remove(luwmember);
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeAuditgroupBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeAuditgroupBo> IeAuditgroupBos) {
        List<IeAuditgroup> IeAuditgroups = BeanUtil.copyToList(IeAuditgroupBos, IeAuditgroup.class);
        return baseMapper.saveBatchCom(IeAuditgroups);
    }

    @Override
    public IeAuditgroupVo getAuditGroupOne(IeAuditgroupBo bo) {
        LambdaQueryWrapper<IeAuditgroup> lwq = buildQueryWrapper(bo);
        IeAuditgroupVo ieAuditgroupVo = baseMapper.selectVoOne(lwq, false);
        return ieAuditgroupVo;
    }


}
