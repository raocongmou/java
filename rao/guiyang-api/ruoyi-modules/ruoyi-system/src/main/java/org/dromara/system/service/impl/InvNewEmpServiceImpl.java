package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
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
import org.dromara.common.tenant.helper.TenantHelper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.InvNewEmpBo;
import org.dromara.system.domain.vo.InvNewEmpVo;
import org.dromara.system.domain.InvNewEmp;
import org.dromara.system.mapper.InvNewEmpMapper;
import org.dromara.system.service.IInvNewEmpService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 新增客户Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-28
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class InvNewEmpServiceImpl extends ServiceImpl<InvNewEmpMapper, InvNewEmp> implements IInvNewEmpService {

    private final InvNewEmpMapper baseMapper;

    /**
     * 查询新增客户
     *
     * @param id 主键
     * @return 新增客户
     */
    @Override
    public InvNewEmpVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询新增客户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 新增客户分页列表
     */
    @Override
    public TableDataInfo<InvNewEmpVo> queryPageList(InvNewEmpBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<InvNewEmp> lqw = buildQueryWrapper(bo);
        Page<InvNewEmpVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<InvNewEmpVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的新增客户列表
     *
     * @param bo 查询条件
     * @return 新增客户列表
     */
    @Override
    public List<InvNewEmpVo> queryList(InvNewEmpBo bo) {
        LambdaQueryWrapper<InvNewEmp> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<InvNewEmp> buildQueryWrapper(InvNewEmpBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<InvNewEmp> lqw = Wrappers.lambdaQuery();

        return lqw;
    }

    /**
     * 新增新增客户
     *
     * @param bo 新增客户
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(InvNewEmpBo bo) {
        InvNewEmp add = MapstructUtils.convert(bo, InvNewEmp.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改新增客户
     *
     * @param bo 新增客户
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(InvNewEmpBo bo) {
        InvNewEmp update = MapstructUtils.convert(bo, InvNewEmp.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(InvNewEmp entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除新增客户信息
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
     * @param InvNewEmpBos
     * @return
    */
    @Override
    public boolean insertBatch(List<InvNewEmpBo> InvNewEmpBos) {
        List<InvNewEmp> InvNewEmps = BeanUtil.copyToList(InvNewEmpBos, InvNewEmp.class);
        return baseMapper.insertBatch(InvNewEmps);
    }

    /**
     * 查询新增客户列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<InvNewEmpVo> queryNewEmpPageList(InvNewEmpBo bo, PageQuery pageQuery) {
        String empdate = bo.getEmpdate();
        if (StrUtil.isBlank(empdate)){
            //等于当月
            empdate = DateUtil.format(new Date(), "yyyyMM");
        }
        Page<InvNewEmpVo> result = baseMapper.queryNewEmpPageList(pageQuery.build(),empdate);
        return TableDataInfo.build(result);
    }

    /**
     * 获取报关信息
     * @param bo
     * @return
     */
    @Override
    public TableDataInfo<JSONObject> queryBaoguan(JSONObject bo,PageQuery pageQuery) {
        String empdate = bo.getStr("empdate");
        if (StrUtil.isBlank(empdate)){
            //等于当月
            empdate = DateUtil.format(new Date(), "yyyyMM");
        }
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isBlank(tenantId)){
            throw new ServiceException("无法获取租户信息");
        }
        Page<JSONObject> result = baseMapper.queryBaoguan(pageQuery.build(),empdate,tenantId);
        return TableDataInfo.build(result);
    }
}
