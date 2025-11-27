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
import org.dromara.system.domain.bo.SysCusHsCodeItemsBo;
import org.dromara.system.domain.vo.SysCusHsCodeItemsVo;
import org.dromara.system.domain.SysCusHsCodeItems;
import org.dromara.system.mapper.SysCusHsCodeItemsMapper;
import org.dromara.system.service.ISysCusHsCodeItemsService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 海关编码申报要素Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-12
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class SysCusHsCodeItemsServiceImpl extends ServiceImpl<SysCusHsCodeItemsMapper, SysCusHsCodeItems> implements ISysCusHsCodeItemsService {

    private final SysCusHsCodeItemsMapper baseMapper;

    /**
     * 查询海关编码申报要素
     *
     * @param pkid 主键
     * @return 海关编码申报要素
     */
    @Override
    public SysCusHsCodeItemsVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询海关编码申报要素列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关编码申报要素分页列表
     */
    @Override
    public TableDataInfo<SysCusHsCodeItemsVo> queryPageList(SysCusHsCodeItemsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysCusHsCodeItems> lqw = buildQueryWrapper(bo);
        Page<SysCusHsCodeItemsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<SysCusHsCodeItemsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的海关编码申报要素列表
     *
     * @param bo 查询条件
     * @return 海关编码申报要素列表
     */
    @Override
    public List<SysCusHsCodeItemsVo> queryList(SysCusHsCodeItemsBo bo) {
        LambdaQueryWrapper<SysCusHsCodeItems> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysCusHsCodeItems> buildQueryWrapper(SysCusHsCodeItemsBo bo) {
        LambdaQueryWrapper<SysCusHsCodeItems> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, SysCusHsCodeItems::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getHscode()), SysCusHsCodeItems::getHscode, bo.getHscode());
        lqw.eq(StringUtils.isNotBlank(bo.getElementCode()), SysCusHsCodeItems::getElementCode, bo.getElementCode());
        lqw.eq(bo.getItemid() != null, SysCusHsCodeItems::getItemid, bo.getItemid());
        lqw.eq(StringUtils.isNotBlank(bo.getItem()), SysCusHsCodeItems::getItem, bo.getItem());
        lqw.eq(bo.getFlag() != null, SysCusHsCodeItems::getFlag, bo.getFlag());
        lqw.eq(bo.getNeed() != null, SysCusHsCodeItems::getNeed, bo.getNeed());
        return lqw;
    }

    /**
     * 新增海关编码申报要素
     *
     * @param bo 海关编码申报要素
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysCusHsCodeItemsBo bo) {
        SysCusHsCodeItems add = MapstructUtils.convert(bo, SysCusHsCodeItems.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改海关编码申报要素
     *
     * @param bo 海关编码申报要素
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysCusHsCodeItemsBo bo) {
        SysCusHsCodeItems update = MapstructUtils.convert(bo, SysCusHsCodeItems.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysCusHsCodeItems entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除海关编码申报要素信息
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
     * @param SysCusHsCodeItemsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<SysCusHsCodeItemsBo> SysCusHsCodeItemsBos) {
        List<SysCusHsCodeItems> SysCusHsCodeItemss = BeanUtil.copyToList(SysCusHsCodeItemsBos, SysCusHsCodeItems.class);
        return baseMapper.saveBatchCom(SysCusHsCodeItemss);
    }
}
