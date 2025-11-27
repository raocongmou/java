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
import org.dromara.system.domain.bo.IeProducttaxrateBo;
import org.dromara.system.domain.vo.IeProducttaxrateVo;
import org.dromara.system.domain.IeProducttaxrate;
import org.dromara.system.mapper.IeProducttaxrateMapper;
import org.dromara.system.service.IIeProducttaxrateService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品库税率表Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-13
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeProducttaxrateServiceImpl extends ServiceImpl<IeProducttaxrateMapper, IeProducttaxrate> implements IIeProducttaxrateService {

    private final IeProducttaxrateMapper baseMapper;

    /**
     * 查询商品库税率表
     *
     * @param pdtrid 主键
     * @return 商品库税率表
     */
    @Override
    public IeProducttaxrateVo queryById(Long pdtrid){
        return baseMapper.selectVoById(pdtrid);
    }

    /**
     * 分页查询商品库税率表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品库税率表分页列表
     */
    @Override
    public TableDataInfo<IeProducttaxrateVo> queryPageList(IeProducttaxrateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeProducttaxrate> lqw = buildQueryWrapper(bo);
        Page<IeProducttaxrateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeProducttaxrateVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品库税率表列表
     *
     * @param bo 查询条件
     * @return 商品库税率表列表
     */
    @Override
    public List<IeProducttaxrateVo> queryList(IeProducttaxrateBo bo) {
        LambdaQueryWrapper<IeProducttaxrate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeProducttaxrate> buildQueryWrapper(IeProducttaxrateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeProducttaxrate> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPdtrid() != null, IeProducttaxrate::getPdtrid, bo.getPdtrid());
        lqw.eq(bo.getPdtid() != null, IeProducttaxrate::getPdtid, bo.getPdtid());
        lqw.eq(bo.getDtra() != null, IeProducttaxrate::getDtra, bo.getDtra());
        lqw.eq(bo.getDtrc() != null, IeProducttaxrate::getDtrc, bo.getDtrc());
        lqw.eq(bo.getAtr() != null, IeProducttaxrate::getAtr, bo.getAtr());
        lqw.eq(bo.getTrc() != null, IeProducttaxrate::getTrc, bo.getTrc());
        lqw.eq(bo.getTrcst() != null, IeProducttaxrate::getTrcst, bo.getTrcst());
        return lqw;
    }

    /**
     * 新增商品库税率表
     *
     * @param bo 商品库税率表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeProducttaxrateBo bo) {
        IeProducttaxrate add = MapstructUtils.convert(bo, IeProducttaxrate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPdtrid(add.getPdtrid());
        }
        return flag;
    }

    /**
     * 修改商品库税率表
     *
     * @param bo 商品库税率表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeProducttaxrateBo bo) {
        IeProducttaxrate update = MapstructUtils.convert(bo, IeProducttaxrate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeProducttaxrate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品库税率表信息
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
     * @param IeProducttaxrateBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeProducttaxrateBo> IeProducttaxrateBos) {
        List<IeProducttaxrate> IeProducttaxrates = BeanUtil.copyToList(IeProducttaxrateBos, IeProducttaxrate.class);
        return baseMapper.saveBatchCom(IeProducttaxrates);
    }
}
