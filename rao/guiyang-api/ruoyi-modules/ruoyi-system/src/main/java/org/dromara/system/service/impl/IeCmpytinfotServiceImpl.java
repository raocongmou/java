package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.IeCmpytinfot;
import org.dromara.system.domain.bo.IeCmpytinfotBo;
import org.dromara.system.domain.bo.SysTenantBo;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.mapper.IeCmpytinfotMapper;
import org.dromara.system.service.IIeCmpytinfotService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 公司联系信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-09
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeCmpytinfotServiceImpl implements IIeCmpytinfotService {

    private final IeCmpytinfotMapper baseMapper;

    @Override
    public Long getContinfoid(){
        QueryWrapper<IeCmpytinfot> qw = new QueryWrapper<>();
        qw.eq("control","Y");
        qw.select("continfoid");
        IeCmpytinfot ieCmpytinfot = baseMapper.selectOne(qw);
        return ieCmpytinfot.getContinfoid();

    }

    /**
     * 查询公司联系信息
     *
     * @param continfoid 主键
     * @return 公司联系信息
     */
    @Override
    public IeCmpytinfotVo queryById(Long continfoid){
        return baseMapper.selectVoById(continfoid);
    }

    /**
     * 分页查询公司联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公司联系信息分页列表
     */
    @Override
    public TableDataInfo<IeCmpytinfotVo> queryPageList(IeCmpytinfotBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeCmpytinfot> lqw = buildQueryWrapper(bo);
        lqw.eq(IeCmpytinfot::getContinfotype,1);
        Page<IeCmpytinfotVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeCmpytinfotVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公司联系信息列表
     *
     * @param bo 查询条件
     * @return 公司联系信息列表
     */
    @Override
    public List<IeCmpytinfotVo> queryList(IeCmpytinfotBo bo) {
        LambdaQueryWrapper<IeCmpytinfot> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeCmpytinfot> buildQueryWrapper(IeCmpytinfotBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeCmpytinfot> lqw = Wrappers.lambdaQuery();
        lqw.like(StrUtil.isNotBlank(bo.getConame()), IeCmpytinfot::getConame, bo.getConame());
        lqw.like(StrUtil.isNotBlank(bo.getCocode()), IeCmpytinfot::getCocode,bo.getCocode());
        lqw.like(StrUtil.isNotBlank(bo.getTaxno()), IeCmpytinfot::getTaxno,bo.getTaxno());
        lqw.eq(StrUtil.isNotBlank(bo.getConamejc()),IeCmpytinfot::getConamejc,bo.getConamejc());
        return lqw;
    }

    /**
     * 新增公司联系信息
     *
     * @param bo 公司联系信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeCmpytinfotBo bo) {
        IeCmpytinfot add = MapstructUtils.convert(bo, IeCmpytinfot.class);
        validEntityBeforeSave(add);
        add.setContinfotype(1);
        add.setSbflag(1L);
        add.setFlag(0L);
        add.setFlag1(0L);
        add.setFlag2(0L);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setContinfoid(add.getContinfoid());
        }
        return flag;
    }

    /**
     * 修改公司联系信息
     *
     * @param bo 公司联系信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeCmpytinfotBo bo) {
        IeCmpytinfot update = MapstructUtils.convert(bo, IeCmpytinfot.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeCmpytinfot entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公司联系信息信息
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

    @Override
    public IeCmpytinfotVo queryBybo(IeCmpytinfotBo bo) {
        LambdaQueryWrapper<IeCmpytinfot> lqw = this.buildQueryWrapper(bo);

        IeCmpytinfot one = baseMapper.selectOne(lqw);
        CommTools.clearStrBlankone(one);
        return BeanUtil.toBean(one,IeCmpytinfotVo.class);

    }

    @Override
    public Map<String, String> queryNameByCoNameJc(Collection<String> coNameJcS) {
        if (CollectionUtils.isEmpty(coNameJcS)) {
            return Map.of();
        }

        LambdaQueryWrapper<IeCmpytinfot> wrapper = Wrappers.lambdaQuery();
        wrapper.in(IeCmpytinfot::getConamejc, coNameJcS);
        wrapper.select(IeCmpytinfot::getConamejc, IeCmpytinfot::getConame);
        return baseMapper.selectVoList(wrapper).stream().collect(Collectors.toMap(IeCmpytinfotVo::getConamejc, IeCmpytinfotVo::getConame,
            (existing, replacement) -> existing));
    }

    @Override
    public IeCmpytinfotVo queryCoNameByCoNameJc(String CoNameJc) {
        LambdaQueryWrapper<IeCmpytinfot> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(IeCmpytinfot::getConamejc, CoNameJc);
        wrapper.select(IeCmpytinfot::getConame, IeCmpytinfot::getConamejc);
        return baseMapper.selectVoOne(wrapper);
    }

    /**
     * 检查是否公司联系信息是否被绑定
     * @param bo
     * @return  有记录则返回true， 没有返回 false
     */
    @Override
    public boolean checkCmpytinfotBind(SysTenantBo bo) {
        LambdaQueryWrapper<IeCmpytinfot> wrapper = Wrappers.lambdaQuery();
        wrapper.ne(IeCmpytinfot::getContinfoid, bo.getContinfoid());
        wrapper.eq(IeCmpytinfot::getTenantId, bo.getTenantId());
        Long count =  TenantHelper.ignore(() -> {
            return baseMapper.selectCount(wrapper);
        });

        return count > 0 ? true : false;
    }

    /**
     * 根据租户ID获取公司联系信息
     * @param tenantId
     * @return
     */
    @Override
    public IeCmpytinfotVo getInfoByTenantId(String tenantId) {
        LambdaQueryWrapper<IeCmpytinfot> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(IeCmpytinfot::getTenantId, tenantId);
        IeCmpytinfot ieCmpytinfot = baseMapper.selectOne(wrapper, false);
        IeCmpytinfotVo bean = BeanUtil.toBean(ieCmpytinfot, IeCmpytinfotVo.class);
        return bean;
    }

    /**
     * 解绑租户
     * @param tenantId
     */
    @Override
    @DS("kingbase")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void unbindTenantId(String tenantId) {
        TenantHelper.ignore(()->{
            LambdaUpdateWrapper<IeCmpytinfot> lua = Wrappers.lambdaUpdate(IeCmpytinfot.class);
            lua.set(IeCmpytinfot::getTenantId, null).eq(IeCmpytinfot::getTenantId, tenantId);
            Db.update(lua);
        });

    }

    /**
     * 根据租户获取信息
     * @param tenantId
     * @return
     */
    @Override
    public IeCmpytinfotVo queryByTenantId(String tenantId) {
        LambdaQueryWrapper<IeCmpytinfot> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(IeCmpytinfot::getTenantId, tenantId);
        IeCmpytinfotVo ieCmpytinfot = baseMapper.selectVoOne(wrapper, false);
        return ieCmpytinfot;
    }


}
