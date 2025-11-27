package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IaDepartmentx;
import org.dromara.system.domain.bo.IaDepartmentxBo;
import org.dromara.system.domain.vo.IaDepartmentxVo;
import org.dromara.system.domain.vo.OrganizationVo;
import org.dromara.system.enums.NumberEnum;
import org.dromara.system.mapper.IaDepartmentxMapper;
import org.dromara.system.service.IIaDepartmentxService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-10
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IaDepartmentxServiceImpl extends ServiceImpl<IaDepartmentxMapper, IaDepartmentx> implements IIaDepartmentxService {

    private final IaDepartmentxMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param DeptID 主键
     * @return 【请填写功能名称】
     */
    @Override
    public IaDepartmentxVo queryById(Long DeptID){
        return baseMapper.selectVoById(DeptID);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<IaDepartmentxVo> queryPageList(IaDepartmentxBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IaDepartmentx> lqw = buildQueryWrapper(bo);
        Page<IaDepartmentxVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IaDepartmentxVo> listre = result.getRecords();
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
    public List<IaDepartmentxVo> queryList(IaDepartmentxBo bo) {
        LambdaQueryWrapper<IaDepartmentx> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IaDepartmentx> buildQueryWrapper(IaDepartmentxBo bo) {
//        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IaDepartmentx> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getDeptName()), IaDepartmentx::getDeptName, bo.getDeptName());
        lqw.eq(StringUtils.isNotBlank(bo.getDeptnameE()), IaDepartmentx::getDeptnameE, bo.getDeptnameE());
        lqw.eq(StringUtils.isNotBlank(bo.getDeptNameAbbr()), IaDepartmentx::getDeptNameAbbr, bo.getDeptNameAbbr());
        lqw.eq(StringUtils.isNotBlank(bo.getDeptnameabbrE()), IaDepartmentx::getDeptnameabbrE, bo.getDeptnameabbrE());
        lqw.eq(StringUtils.isNotBlank(bo.getDeptno()), IaDepartmentx::getDeptno, bo.getDeptno());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), IaDepartmentx::getDescription, bo.getDescription());
        lqw.eq(ObjectUtil.isNotEmpty(bo.getDeptLevel()), IaDepartmentx::getDeptLevel, bo.getDeptLevel());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IaDepartmentxBo bo) {
        IaDepartmentx add = MapstructUtils.convert(bo, IaDepartmentx.class);
        validEntityBeforeSave(add);

//        add.setDeptID(IdUtil.getSnowflakeNextId());
        add.setDept0ID(Long.valueOf(NumberEnum.ZERO.getCode()));
        add.setDeptNameAbbr(bo.getDeptName());
        add.setDeptLevel(Long.valueOf(NumberEnum.ONE.getCode()));
        add.setFlag(Long.valueOf(NumberEnum.ZERO.getCode()));
        add.setKaohjc("N");
        add.setFlag1(Long.valueOf(NumberEnum.ZERO.getCode()));
        add.setFlag2(Long.valueOf(NumberEnum.ZERO.getCode()));
        add.setFlag3(Long.valueOf(NumberEnum.ZERO.getCode()));

        baseMapper.insert(add);
        return true;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IaDepartmentxBo bo) {
        IaDepartmentx update = MapstructUtils.convert(bo, IaDepartmentx.class);
        validEntityBeforeUpdate(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 修改前的数据校验
     * @param update
     */
    private void validEntityBeforeUpdate(IaDepartmentx update) {
        LambdaQueryWrapper<IaDepartmentx> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(IaDepartmentx::getDeptName, update.getDeptName());
        wrapper.ne(IaDepartmentx::getDeptID, update.getDeptID());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BaseException("部门名称已存在");
        }

        // 校验部门编码是否重复
        wrapper.clear();
        wrapper.eq(IaDepartmentx::getDeptno, update.getDeptno());
        wrapper.ne(IaDepartmentx::getDeptID, update.getDeptID());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BaseException("部门编码已存在");
        }
    }


    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IaDepartmentx entity){
        LambdaQueryWrapper<IaDepartmentx> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(IaDepartmentx::getDeptName, entity.getDeptName());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BaseException("部门名称已存在");
        }

        wrapper.clear();
        wrapper.eq(IaDepartmentx::getDeptno, entity.getDeptno());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BaseException("部门编码已存在");
        }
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
        baseMapper.deleteByIds(ids);
        return true;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IaDepartmentxBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IaDepartmentxBo> IaDepartmentxBos) {
        List<IaDepartmentx> IaDepartmentxs = BeanUtil.copyToList(IaDepartmentxBos, IaDepartmentx.class);
        return baseMapper.saveBatchCom(IaDepartmentxs);
    }

    @Override
    public List<OrganizationVo> tree(IaDepartmentxBo bo) {
        List<OrganizationVo> tree = baseMapper.tree(buildQueryWrapper(bo));

        tree.sort(Comparator.comparing(OrganizationVo::getDeptNo));
        //tree.sort(Comparator.comparing(OrganizationVo::getCreateTime).reversed());
        tree.sort(Comparator.comparing(OrganizationVo::getEmployeeNo, Comparator.nullsLast(String::compareTo)));

        return tree;
    }
}
