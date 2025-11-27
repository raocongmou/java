package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import org.dromara.common.core.utils.MapstructUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeVendcontpersonpendingBo;
import org.dromara.system.domain.vo.IeVendcontpersonpendingVo;
import org.dromara.system.domain.IeVendcontpersonpending;
import org.dromara.system.mapper.IeVendcontpersonpendingMapper;
import org.dromara.system.service.IIeVendcontpersonpendingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品准入联系信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-18
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendcontpersonpendingServiceImpl extends ServiceImpl<IeVendcontpersonpendingMapper, IeVendcontpersonpending> implements IIeVendcontpersonpendingService {

    private final IeVendcontpersonpendingMapper baseMapper;

    /**
     * 查询商品准入联系信息
     *
     * @param VendorConperId 主键
     * @return 商品准入联系信息
     */
    @Override
    public IeVendcontpersonpendingVo queryById(Long VendorConperId){
        return baseMapper.selectVoById(VendorConperId);
    }

    /**
     * 分页查询商品准入联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入联系信息分页列表
     */
    @Override
    public TableDataInfo<IeVendcontpersonpendingVo> queryPageList(IeVendcontpersonpendingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendcontpersonpending> lqw = buildQueryWrapper(bo);
        Page<IeVendcontpersonpendingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendcontpersonpendingVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品准入联系信息列表
     *
     * @param bo 查询条件
     * @return 商品准入联系信息列表
     */
    @Override
    public List<IeVendcontpersonpendingVo> queryList(IeVendcontpersonpendingBo bo) {
        LambdaQueryWrapper<IeVendcontpersonpending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendcontpersonpending> buildQueryWrapper(IeVendcontpersonpendingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendcontpersonpending> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getVendorConperId() != null, IeVendcontpersonpending::getVendorConperId, bo.getVendorConperId());
        lqw.eq(bo.getVendorNo() != null, IeVendcontpersonpending::getVendorNo, bo.getVendorNo());
        return lqw;
    }

    /**
     * 新增商品准入联系信息
     *
     * @param bo 商品准入联系信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendcontpersonpendingBo bo) {
        IeVendcontpersonpending add = MapstructUtils.convert(bo, IeVendcontpersonpending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setVendorConperId(add.getVendorConperId());
        }
        return flag;
    }

    /**
     * 修改商品准入联系信息
     *
     * @param bo 商品准入联系信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendcontpersonpendingBo bo) {
        IeVendcontpersonpending update = MapstructUtils.convert(bo, IeVendcontpersonpending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendcontpersonpending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品准入联系信息信息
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
     * @param IeVendcontpersonpendingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendcontpersonpendingBo> IeVendcontpersonpendingBos) {
        List<IeVendcontpersonpending> IeVendcontpersonpendings = BeanUtil.copyToList(IeVendcontpersonpendingBos, IeVendcontpersonpending.class);
        return baseMapper.insertBatch(IeVendcontpersonpendings);
//        return baseMapper.saveBatchCom(IeVendcontpersonpendings);
    }

    @Override
    public boolean updateBatch(List<IeVendcontpersonpendingBo> updateContpersonList) {
        List<IeVendcontpersonpending> IeVendcontpersons = MapstructUtils.convert(updateContpersonList, IeVendcontpersonpending.class);

        return baseMapper.updateBatchById(IeVendcontpersons);
    }

    @Override
    public void deleteByVendornoList(Collection<String> ids) {
        baseMapper.delete(new LambdaQueryWrapper<IeVendcontpersonpending>().in(IeVendcontpersonpending::getVendorNo,ids));
    }
}
