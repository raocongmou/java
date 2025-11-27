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
import org.dromara.system.domain.bo.IeBankspendingBo;
import org.dromara.system.domain.vo.IeBankspendingVo;
import org.dromara.system.domain.IeBankspending;
import org.dromara.system.mapper.IeBankspendingMapper;
import org.dromara.system.service.IIeBankspendingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品准入多银行信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-18
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeBankspendingServiceImpl extends ServiceImpl<IeBankspendingMapper, IeBankspending> implements IIeBankspendingService {

    private final IeBankspendingMapper baseMapper;

    /**
     * 查询商品准入多银行信息
     *
     * @param BandNo 主键
     * @return 商品准入多银行信息
     */
    @Override
    public IeBankspendingVo queryById(Long BandNo){
        return baseMapper.selectVoById(BandNo);
    }

    /**
     * 分页查询商品准入多银行信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入多银行信息分页列表
     */
    @Override
    public TableDataInfo<IeBankspendingVo> queryPageList(IeBankspendingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeBankspending> lqw = buildQueryWrapper(bo);
        Page<IeBankspendingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeBankspendingVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品准入多银行信息列表
     *
     * @param bo 查询条件
     * @return 商品准入多银行信息列表
     */
    @Override
    public List<IeBankspendingVo> queryList(IeBankspendingBo bo) {
        LambdaQueryWrapper<IeBankspending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeBankspending> buildQueryWrapper(IeBankspendingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeBankspending> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getBandNo() != null, IeBankspending::getBandNo, bo.getBandNo());
        return lqw;
    }

    /**
     * 新增商品准入多银行信息
     *
     * @param bo 商品准入多银行信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeBankspendingBo bo) {
        IeBankspending add = MapstructUtils.convert(bo, IeBankspending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setBandNo(add.getBandNo());
        }
        return flag;
    }

    /**
     * 修改商品准入多银行信息
     *
     * @param bo 商品准入多银行信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeBankspendingBo bo) {
        IeBankspending update = MapstructUtils.convert(bo, IeBankspending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeBankspending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品准入多银行信息信息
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
     * @param IeBankspendingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeBankspendingBo> IeBankspendingBos) {
        List<IeBankspending> IeBankspendings = BeanUtil.copyToList(IeBankspendingBos, IeBankspending.class);
        return baseMapper.saveBatchCom(IeBankspendings);
    }
}
