package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.SysUser;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.WebCategoryBo;
import org.dromara.system.domain.vo.WebCategoryVo;
import org.dromara.system.domain.WebCategory;
import org.dromara.system.mapper.WebCategoryMapper;
import org.dromara.system.service.IWebCategoryService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 产品分类Service业务层处理
 *
 * @author Xsx
 * @date 2025-10-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class WebCategoryServiceImpl extends ServiceImpl<WebCategoryMapper, WebCategory> implements IWebCategoryService {

    private final WebCategoryMapper baseMapper;

    /**
     * 查询产品分类
     *
     * @param categoryId 主键
     * @return 产品分类
     */
    @Override
    public WebCategoryVo queryById(Long categoryId){
        return baseMapper.selectVoById(categoryId);
    }

    /**
     * 分页查询产品分类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 产品分类分页列表
     */
    @Override
    public TableDataInfo<WebCategoryVo> queryPageList(WebCategoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WebCategory> lqw = buildQueryWrapper(bo);
        Page<WebCategoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<WebCategoryVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的产品分类列表
     *
     * @param bo 查询条件
     * @return 产品分类列表
     */
    @Override
    public List<WebCategoryVo> queryList(WebCategoryBo bo) {
        LambdaQueryWrapper<WebCategory> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<WebCategory> buildQueryWrapper(WebCategoryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WebCategory> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getCategoryId() != null, WebCategory::getCategoryId, bo.getCategoryId());
        lqw.like(StringUtils.isNotBlank(bo.getCategoryName()), WebCategory::getCategoryName, bo.getCategoryName());
        lqw.eq(bo.getCreateTime() != null, WebCategory::getCreateTime, bo.getCreateTime());
        return lqw;
    }

    /**
     * 新增产品分类
     *
     * @param bo 产品分类
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(WebCategoryBo bo) {
        WebCategory add = MapstructUtils.convert(bo, WebCategory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCategoryId(add.getCategoryId());
        }
        return flag;
    }

    /**
     * 修改产品分类
     *
     * @param bo 产品分类
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(WebCategoryBo bo) {
        WebCategory update = MapstructUtils.convert(bo, WebCategory.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(WebCategory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除产品分类信息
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
     * @param WebCategoryBos
     * @return
    */
    @Override
    public boolean insertBatch(List<WebCategoryBo> WebCategoryBos) {
        List<WebCategory> WebCategorys = BeanUtil.copyToList(WebCategoryBos, WebCategory.class);
        return baseMapper.saveBatchCom(WebCategorys);
    }

    /**
     * 修改状态
     * @param categoryId
     * @param status
     * @return
     */
    @Override
    public int updateStatus(Long categoryId, Integer status) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<WebCategory>()
                .set(WebCategory::getStatus, status)
                .eq(WebCategory::getCategoryId, categoryId));
    }

    /**
     * 修改状态
     * @param bo
     * @return
     */

}
