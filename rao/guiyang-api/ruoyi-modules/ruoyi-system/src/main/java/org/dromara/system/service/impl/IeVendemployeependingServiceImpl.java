package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IeTable3x;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeVendemployeependingBo;
import org.dromara.system.domain.vo.IeVendemployeependingVo;
import org.dromara.system.domain.IeVendemployeepending;
import org.dromara.system.mapper.IeVendemployeependingMapper;
import org.dromara.system.service.IIeVendemployeependingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 商品准入合作方信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-18
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendemployeependingServiceImpl extends ServiceImpl<IeVendemployeependingMapper, IeVendemployeepending> implements IIeVendemployeependingService {

    private final IeVendemployeependingMapper baseMapper;

    /**
     * 查询商品准入合作方信息
     *
     * @param vendorno 主键
     * @return 商品准入合作方信息
     */
    @Override
    public IeVendemployeependingVo queryById(String vendorno){
        return baseMapper.selectVoById(vendorno);
    }

    /**
     * 分页查询商品准入合作方信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入合作方信息分页列表
     */
    @Override
    public TableDataInfo<IeVendemployeependingVo> queryPageList(IeVendemployeependingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendemployeepending> lqw = buildQueryWrapper(bo);
        Page<IeVendemployeependingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendemployeependingVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品准入合作方信息列表
     *
     * @param bo 查询条件
     * @return 商品准入合作方信息列表
     */
    @Override
    public List<IeVendemployeependingVo> queryList(IeVendemployeependingBo bo) {
        LambdaQueryWrapper<IeVendemployeepending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendemployeepending> buildQueryWrapper(IeVendemployeependingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendemployeepending> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getVendorno()), IeVendemployeepending::getVendorno, bo.getVendorno());
        lqw.eq(bo.getEmployeeid() != null, IeVendemployeepending::getEmployeeid, bo.getEmployeeid());
        return lqw;
    }

    /**
     * 新增商品准入合作方信息
     *
     * @param bo 商品准入合作方信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendemployeependingBo bo) {
        IeVendemployeepending add = MapstructUtils.convert(bo, IeVendemployeepending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setVendorno(add.getVendorno());
        }
        return flag;
    }

    /**
     * 修改商品准入合作方信息
     *
     * @param bo 商品准入合作方信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendemployeependingBo bo) {
        IeVendemployeepending update = MapstructUtils.convert(bo, IeVendemployeepending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendemployeepending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品准入合作方信息信息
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
     * @param IeVendemployeependingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendemployeependingBo> IeVendemployeependingBos) {
        List<IeVendemployeepending> IeVendemployeependings = BeanUtil.copyToList(IeVendemployeependingBos, IeVendemployeepending.class);
//        return baseMapper.saveBatchCom(IeVendemployeependings);
        return baseMapper.insertBatch(IeVendemployeependings);
    }

    @Override
    public void deleteByVendorno(String vendorno) {
        LambdaUpdateWrapper<IeVendemployeepending> lqw = Wrappers.lambdaUpdate(IeVendemployeepending.class);
        lqw.eq(IeVendemployeepending::getVendorno, vendorno);
        baseMapper.delete(lqw);
    }

    @Override
    public void deleteByVendornoList(Collection<String> ids) {
        baseMapper.delete(new LambdaQueryWrapper<IeVendemployeepending>().in(IeVendemployeepending::getVendorno, ids));
    }

    @Override
    public List<IeVendemployeependingVo> queryListEx(IeVendemployeependingBo bo) {
        LambdaQueryWrapper<IeVendemployeepending> lqw = buildQueryWrapper(bo);
        List<IeVendemployeependingVo> res = baseMapper.queryListEx(lqw);
        return res;
    }


}
