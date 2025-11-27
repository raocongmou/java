package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeSysRiskBasedata;
import org.dromara.system.domain.bo.IeSysRiskBasedataBo;
import org.dromara.system.domain.vo.IeSysRiskBasedataVo;
import org.dromara.system.mapper.IeSysRiskBasedataMapper;
import org.dromara.system.service.IIeSysRiskBasedataService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 风险表Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-14
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeSysRiskBasedataServiceImpl extends ServiceImpl<IeSysRiskBasedataMapper, IeSysRiskBasedata> implements IIeSysRiskBasedataService {

    private final IeSysRiskBasedataMapper baseMapper;

    /**
     * 查询风险表
     *
     * @param pkid 主键
     * @return 风险表
     */
    @Override
    public IeSysRiskBasedataVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询风险表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险表分页列表
     */
    @Override
    public TableDataInfo<IeSysRiskBasedataVo> queryPageList(IeSysRiskBasedataBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeSysRiskBasedata> lqw = buildQueryWrapper(bo);
        Page<IeSysRiskBasedataVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeSysRiskBasedataVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风险表列表
     *
     * @param bo 查询条件
     * @return 风险表列表
     */
    @Override
    public List<IeSysRiskBasedataVo> queryList(IeSysRiskBasedataBo bo) {
        LambdaQueryWrapper<IeSysRiskBasedata> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeSysRiskBasedata> buildQueryWrapper(IeSysRiskBasedataBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeSysRiskBasedata> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeSysRiskBasedata::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getReftype()), IeSysRiskBasedata::getReftype, bo.getReftype());
        return lqw;
    }

    /**
     * 新增风险表
     *
     * @param bo 风险表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeSysRiskBasedataBo bo) {
        IeSysRiskBasedata add = MapstructUtils.convert(bo, IeSysRiskBasedata.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改风险表
     *
     * @param bo 风险表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeSysRiskBasedataBo bo) {
        IeSysRiskBasedata update = MapstructUtils.convert(bo, IeSysRiskBasedata.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeSysRiskBasedata entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风险表信息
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
     * @param IeSysRiskBasedataBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeSysRiskBasedataBo> IeSysRiskBasedataBos) {
        List<IeSysRiskBasedata> IeSysRiskBasedatas = BeanUtil.copyToList(IeSysRiskBasedataBos, IeSysRiskBasedata.class);
        return baseMapper.saveBatchCom(IeSysRiskBasedatas);
    }
}
