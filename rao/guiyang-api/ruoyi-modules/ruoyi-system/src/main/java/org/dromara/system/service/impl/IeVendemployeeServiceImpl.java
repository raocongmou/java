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
import org.dromara.system.domain.bo.IeVendemployeeBo;
import org.dromara.system.domain.vo.IeVendemployeeVo;
import org.dromara.system.domain.IeVendemployee;
import org.dromara.system.mapper.IeVendemployeeMapper;
import org.dromara.system.service.IIeVendemployeeService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 国内公司业务员Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-07
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendemployeeServiceImpl extends ServiceImpl<IeVendemployeeMapper, IeVendemployee> implements IIeVendemployeeService {

    private final IeVendemployeeMapper baseMapper;

    /**
     * 查询国内公司业务员
     *
     * @param vendorno 主键
     * @return 国内公司业务员
     */
    @Override
    public IeVendemployeeVo queryById(String vendorno){
        return baseMapper.selectVoById(vendorno);
    }

    /**
     * 分页查询国内公司业务员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内公司业务员分页列表
     */
    @Override
    public TableDataInfo<IeVendemployeeVo> queryPageList(IeVendemployeeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendemployee> lqw = buildQueryWrapper(bo);
        Page<IeVendemployeeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendemployeeVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内公司业务员列表
     *
     * @param bo 查询条件
     * @return 国内公司业务员列表
     */
    @Override
    public List<IeVendemployeeVo> queryList(IeVendemployeeBo bo) {
        LambdaQueryWrapper<IeVendemployee> lqw = buildQueryWrapper(bo);
        return baseMapper.selectIeVendemployeeVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendemployee> buildQueryWrapper(IeVendemployeeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendemployee> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getVendorno()), IeVendemployee::getVendorno, bo.getVendorno());
        lqw.eq(bo.getEmployeeid() != null, IeVendemployee::getEmployeeid, bo.getEmployeeid());
        return lqw;
    }

    /**
     * 新增国内公司业务员
     *
     * @param bo 国内公司业务员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendemployeeBo bo) {
        IeVendemployee add = MapstructUtils.convert(bo, IeVendemployee.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setVendorno(add.getVendorno());
        }
        return flag;
    }

    /**
     * 修改国内公司业务员
     *
     * @param bo 国内公司业务员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendemployeeBo bo) {
        IeVendemployee update = MapstructUtils.convert(bo, IeVendemployee.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendemployee entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内公司业务员信息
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
     * @param IeVendemployeeBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendemployeeBo> IeVendemployeeBos) {
        List<IeVendemployee> IeVendemployees = MapstructUtils.convert(IeVendemployeeBos, IeVendemployee.class);
        return baseMapper.saveBatchCom(IeVendemployees);
    }

    @Override
    public void deleteByVendorno(String vendorno) {
        baseMapper.deleteByVendorno(vendorno);
    }
}
