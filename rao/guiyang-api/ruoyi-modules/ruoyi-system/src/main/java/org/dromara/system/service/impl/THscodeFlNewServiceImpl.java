package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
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
import org.dromara.system.domain.bo.THscodeFlNewBo;
import org.dromara.system.domain.vo.THscodeFlNewVo;
import org.dromara.system.domain.THscodeFlNew;
import org.dromara.system.mapper.THscodeFlNewMapper;
import org.dromara.system.service.ITHscodeFlNewService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品大类Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-25
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class THscodeFlNewServiceImpl extends ServiceImpl<THscodeFlNewMapper, THscodeFlNew> implements ITHscodeFlNewService {

    private final THscodeFlNewMapper baseMapper;

    /**
     * 查询商品大类
     *
     * @param type 主键
     * @return 商品大类
     */
    @Override
    public THscodeFlNewVo queryById(String type){
        return baseMapper.selectVoById(type);
    }

    /**
     * 分页查询商品大类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品大类分页列表
     */
    @Override
    public TableDataInfo<THscodeFlNewVo> queryPageList(THscodeFlNewBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<THscodeFlNew> lqw = buildQueryWrapper(bo);
        Page<THscodeFlNewVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<THscodeFlNewVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品大类列表
     *
     * @param bo 查询条件
     * @return 商品大类列表
     */
    @Override
    public List<THscodeFlNewVo> queryList(THscodeFlNewBo bo) {
        LambdaQueryWrapper<THscodeFlNew> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<THscodeFlNew> buildQueryWrapper(THscodeFlNewBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<THscodeFlNew> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getType()), THscodeFlNew::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getHscode()), THscodeFlNew::getHscode, bo.getHscode());
        lqw.like(StringUtils.isNotBlank(bo.getName()), THscodeFlNew::getName, bo.getName());
        lqw.eq(bo.getPkid() != null, THscodeFlNew::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), THscodeFlNew::getCode, bo.getCode());
        return lqw;
    }

    /**
     * 新增商品大类
     *
     * @param bo 商品大类
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(THscodeFlNewBo bo) {
        THscodeFlNew add = MapstructUtils.convert(bo, THscodeFlNew.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setType(add.getType());
        }
        return flag;
    }

    /**
     * 修改商品大类
     *
     * @param bo 商品大类
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(THscodeFlNewBo bo) {
        THscodeFlNew update = MapstructUtils.convert(bo, THscodeFlNew.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(THscodeFlNew entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品大类信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param THscodeFlNewBos
     * @return
    */
    @Override
    public boolean insertBatch(List<THscodeFlNewBo> THscodeFlNewBos) {
        List<THscodeFlNew> THscodeFlNews = BeanUtil.copyToList(THscodeFlNewBos, THscodeFlNew.class);
        return baseMapper.saveBatchCom(THscodeFlNews);
    }

    @Override
    public THscodeFlNewVo getOne(String hscode) {
        LambdaQueryWrapper<THscodeFlNew> lambdaQueryWrapper = Wrappers.lambdaQuery(THscodeFlNew.class);
        lambdaQueryWrapper.eq(THscodeFlNew::getHscode, hscode);
        THscodeFlNewVo one = BeanUtil.toBean(Db.getOne(lambdaQueryWrapper),THscodeFlNewVo.class);
        return one;
    }

    /**
     * 查询商品大类列表 ,只返回type和code两列数据，去重
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<THscodeFlNewVo> queryPageListonlycode(THscodeFlNewBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<THscodeFlNew> lqw = buildQueryWrapper(bo);
        lqw.select(THscodeFlNew::getType,THscodeFlNew::getCode);
        lqw.groupBy(THscodeFlNew::getType,THscodeFlNew::getCode);
        lqw.orderByAsc(THscodeFlNew::getCode);
        Page<THscodeFlNewVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<THscodeFlNewVo> listre = result.getRecords();
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }
}
