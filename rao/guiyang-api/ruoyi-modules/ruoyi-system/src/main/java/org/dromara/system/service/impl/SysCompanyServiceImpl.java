package org.dromara.system.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysCompanyBo;
import org.dromara.system.domain.vo.SysCompanyVo;
import org.dromara.system.domain.SysCompany;
import org.dromara.system.mapper.SysCompanyMapper;
import org.dromara.system.service.ISysCompanyService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公司Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-24
 */
@RequiredArgsConstructor
@Service
public class SysCompanyServiceImpl implements ISysCompanyService {

    private final SysCompanyMapper baseMapper;

    /**
     * 查询公司
     *
     * @param companyId 主键
     * @return 公司
     */
    @Override
    public SysCompanyVo queryById(Long companyId){
        return baseMapper.selectVoById(companyId);
    }

    /**
     * 分页查询公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公司分页列表
     */
    @Override
    public TableDataInfo<SysCompanyVo> queryPageList(SysCompanyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysCompany> lqw = buildQueryWrapper(bo);
        Page<SysCompanyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公司列表
     *
     * @param bo 查询条件
     * @return 公司列表
     */
    @Override
    public List<SysCompanyVo> queryList(SysCompanyBo bo) {
        LambdaQueryWrapper<SysCompany> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysCompany> buildQueryWrapper(SysCompanyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysCompany> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyTitle()), SysCompany::getCompanyTitle, bo.getCompanyTitle());
        return lqw;
    }

    /**
     * 新增公司
     *
     * @param bo 公司
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysCompanyBo bo) {
        SysCompany add = MapstructUtils.convert(bo, SysCompany.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCompanyId(add.getCompanyId());
        }
        return flag;
    }

    /**
     * 修改公司
     *
     * @param bo 公司
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysCompanyBo bo) {
        SysCompany update = MapstructUtils.convert(bo, SysCompany.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysCompany entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公司信息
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
}
