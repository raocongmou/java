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
import org.dromara.system.domain.bo.TMiddlegroundDataobjsBo;
import org.dromara.system.domain.vo.TMiddlegroundDataobjsVo;
import org.dromara.system.domain.TMiddlegroundDataobjs;
import org.dromara.system.mapper.TMiddlegroundDataobjsMapper;
import org.dromara.system.service.ITMiddlegroundDataobjsService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 控制台基础数据分类Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-06
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class TMiddlegroundDataobjsServiceImpl extends ServiceImpl<TMiddlegroundDataobjsMapper, TMiddlegroundDataobjs> implements ITMiddlegroundDataobjsService {

    private final TMiddlegroundDataobjsMapper baseMapper;

    /**
     * 查询控制台基础数据分类
     *
     * @param pkid 主键
     * @return 控制台基础数据分类
     */
    @Override
    public TMiddlegroundDataobjsVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询控制台基础数据分类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 控制台基础数据分类分页列表
     */
    @Override
    public TableDataInfo<TMiddlegroundDataobjsVo> queryPageList(TMiddlegroundDataobjsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TMiddlegroundDataobjs> lqw = buildQueryWrapper(bo);
        Page<TMiddlegroundDataobjsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<TMiddlegroundDataobjsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的控制台基础数据分类列表
     *
     * @param bo 查询条件
     * @return 控制台基础数据分类列表
     */
    @Override
    public List<TMiddlegroundDataobjsVo> queryList(TMiddlegroundDataobjsBo bo) {
        LambdaQueryWrapper<TMiddlegroundDataobjs> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TMiddlegroundDataobjs> buildQueryWrapper(TMiddlegroundDataobjsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TMiddlegroundDataobjs> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, TMiddlegroundDataobjs::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getDataobj()), TMiddlegroundDataobjs::getDataobj, bo.getDataobj());
        lqw.like(StringUtils.isNotBlank(bo.getDataobjname()), TMiddlegroundDataobjs::getDataobjname, bo.getDataobjname());
        lqw.eq(bo.getScopeflag() != null, TMiddlegroundDataobjs::getScopeflag, bo.getScopeflag());
        lqw.eq(StringUtils.isNotBlank(bo.getDataobjdesc()), TMiddlegroundDataobjs::getDataobjdesc, bo.getDataobjdesc());
        return lqw;
    }

    /**
     * 新增控制台基础数据分类
     *
     * @param bo 控制台基础数据分类
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TMiddlegroundDataobjsBo bo) {
        TMiddlegroundDataobjs add = MapstructUtils.convert(bo, TMiddlegroundDataobjs.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改控制台基础数据分类
     *
     * @param bo 控制台基础数据分类
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TMiddlegroundDataobjsBo bo) {
        TMiddlegroundDataobjs update = MapstructUtils.convert(bo, TMiddlegroundDataobjs.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TMiddlegroundDataobjs entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除控制台基础数据分类信息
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
     * @param TMiddlegroundDataobjsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<TMiddlegroundDataobjsBo> TMiddlegroundDataobjsBos) {
        List<TMiddlegroundDataobjs> TMiddlegroundDataobjss = BeanUtil.copyToList(TMiddlegroundDataobjsBos, TMiddlegroundDataobjs.class);
        return baseMapper.saveBatchCom(TMiddlegroundDataobjss);
    }
}
