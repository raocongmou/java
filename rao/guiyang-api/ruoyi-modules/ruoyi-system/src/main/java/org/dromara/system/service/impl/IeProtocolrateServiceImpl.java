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
import org.dromara.system.domain.bo.IeProtocolrateBo;
import org.dromara.system.domain.vo.IeProtocolrateVo;
import org.dromara.system.domain.IeProtocolrate;
import org.dromara.system.mapper.IeProtocolrateMapper;
import org.dromara.system.service.IIeProtocolrateService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 出口协议明细表Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-25
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeProtocolrateServiceImpl extends ServiceImpl<IeProtocolrateMapper, IeProtocolrate> implements IIeProtocolrateService {

    private final IeProtocolrateMapper baseMapper;

    /**
     * 查询出口协议明细表
     *
     * @param ProRateid 主键
     * @return 出口协议明细表
     */
    @Override
    public IeProtocolrateVo queryById(Long ProRateid){
        return baseMapper.selectVoById(ProRateid);
    }

    /**
     * 分页查询出口协议明细表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口协议明细表分页列表
     */
    @Override
    public TableDataInfo<IeProtocolrateVo> queryPageList(IeProtocolrateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeProtocolrate> lqw = buildQueryWrapper(bo);
        Page<IeProtocolrateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeProtocolrateVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口协议明细表列表
     *
     * @param bo 查询条件
     * @return 出口协议明细表列表
     */
    @Override
    public List<IeProtocolrateVo> queryList(IeProtocolrateBo bo) {
        LambdaQueryWrapper<IeProtocolrate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeProtocolrate> buildQueryWrapper(IeProtocolrateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeProtocolrate> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getDTRA() != null, IeProtocolrate::getDTRA, bo.getDTRA());
        lqw.eq(bo.getOtherRate() != null, IeProtocolrate::getOtherRate, bo.getOtherRate());
        lqw.eq(bo.getAtr() != null, IeProtocolrate::getAtr, bo.getAtr());
        return lqw;
    }

    /**
     * 新增出口协议明细表
     *
     * @param bo 出口协议明细表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeProtocolrateBo bo) {
        IeProtocolrate add = MapstructUtils.convert(bo, IeProtocolrate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setProRateid(add.getProRateid());
        }
        return flag;
    }

    /**
     * 修改出口协议明细表
     *
     * @param bo 出口协议明细表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeProtocolrateBo bo) {
        IeProtocolrate update = MapstructUtils.convert(bo, IeProtocolrate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeProtocolrate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口协议明细表信息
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
     * @param IeProtocolrateBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeProtocolrateBo> IeProtocolrateBos) {
        List<IeProtocolrate> IeProtocolrates = BeanUtil.copyToList(IeProtocolrateBos, IeProtocolrate.class);
        return baseMapper.saveBatchCom(IeProtocolrates);
    }
}
