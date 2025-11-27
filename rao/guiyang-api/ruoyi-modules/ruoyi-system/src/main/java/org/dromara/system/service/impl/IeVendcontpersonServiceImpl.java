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
import org.dromara.system.domain.bo.IeVendcontpersonBo;
import org.dromara.system.domain.vo.IeVendcontpersonVo;
import org.dromara.system.domain.IeVendcontperson;
import org.dromara.system.mapper.IeVendcontpersonMapper;
import org.dromara.system.service.IIeVendcontpersonService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 国内公司联系人Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-07
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendcontpersonServiceImpl extends ServiceImpl<IeVendcontpersonMapper, IeVendcontperson> implements IIeVendcontpersonService {

    private final IeVendcontpersonMapper baseMapper;

    /**
     * 查询国内公司联系人
     *
     * @param VendorConperId 主键
     * @return 国内公司联系人
     */
    @Override
    public IeVendcontpersonVo queryById(Long VendorConperId){
        return baseMapper.selectVoById(VendorConperId);
    }

    /**
     * 分页查询国内公司联系人列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内公司联系人分页列表
     */
    @Override
    public TableDataInfo<IeVendcontpersonVo> queryPageList(IeVendcontpersonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendcontperson> lqw = buildQueryWrapper(bo);
        Page<IeVendcontpersonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendcontpersonVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内公司联系人列表
     *
     * @param bo 查询条件
     * @return 国内公司联系人列表
     */
    @Override
    public List<IeVendcontpersonVo> queryList(IeVendcontpersonBo bo) {
        LambdaQueryWrapper<IeVendcontperson> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendcontperson> buildQueryWrapper(IeVendcontpersonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendcontperson> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getVendorNo()), IeVendcontperson::getVendorNo, bo.getVendorNo());
        lqw.like(StringUtils.isNotBlank(bo.getName()), IeVendcontperson::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), IeVendcontperson::getAddr, bo.getAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IeVendcontperson::getPhone, bo.getPhone());
        return lqw;
    }

    /**
     * 新增国内公司联系人
     *
     * @param bo 国内公司联系人
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendcontpersonBo bo) {
        IeVendcontperson add = MapstructUtils.convert(bo, IeVendcontperson.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setVendorConperId(add.getVendorConperId());
        }
        return flag;
    }

    /**
     * 修改国内公司联系人
     *
     * @param bo 国内公司联系人
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendcontpersonBo bo) {
        IeVendcontperson update = MapstructUtils.convert(bo, IeVendcontperson.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendcontperson entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内公司联系人信息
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
     * @param IeVendcontpersonBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendcontpersonBo> IeVendcontpersonBos) {
        List<IeVendcontperson> IeVendcontpersons = MapstructUtils.convert(IeVendcontpersonBos, IeVendcontperson.class);
        return baseMapper.insertBatch(IeVendcontpersons);
    }


    public boolean updateBatch(List<IeVendcontpersonBo> IeVendcontpersonBos){
        List<IeVendcontperson> IeVendcontpersons = MapstructUtils.convert(IeVendcontpersonBos, IeVendcontperson.class);
        return baseMapper.updateBatch(IeVendcontpersons);
    }
}
