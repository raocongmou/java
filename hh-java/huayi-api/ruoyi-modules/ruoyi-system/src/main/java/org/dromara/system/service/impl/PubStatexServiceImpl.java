package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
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
import org.dromara.system.domain.PubStatex;
import org.dromara.system.domain.bo.PubStatexBo;
import org.dromara.system.domain.vo.PubStatexVo;
import org.dromara.system.mapper.PubStatexMapper;
import org.dromara.system.service.IPubStatexService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 公共州/省Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubStatexServiceImpl extends ServiceImpl<PubStatexMapper, PubStatex> implements IPubStatexService {

    private final PubStatexMapper baseMapper;

    /**
     * 查询公共州/省
     *
     * @param StateID 主键
     * @return 公共州/省
     */
    @Override
    public PubStatexVo queryById(Long StateID){
        return baseMapper.selectVoById(StateID);
    }

    /**
     * 分页查询公共州/省列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共州/省分页列表
     */
    @Override
    public TableDataInfo<PubStatexVo> queryPageList(PubStatexBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubStatex> lqw = buildQueryWrapper(bo);
        Page<PubStatexVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<PubStatexVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公共州/省列表
     *
     * @param bo 查询条件
     * @return 公共州/省列表
     */
    @Override
    public List<PubStatexVo> queryList(PubStatexBo bo) {
        LambdaQueryWrapper<PubStatex> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubStatex> buildQueryWrapper(PubStatexBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubStatex> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getStateID() != null, PubStatex::getStateID, bo.getStateID());
        lqw.like(StringUtils.isNotBlank(bo.getStateName()), PubStatex::getStateName, bo.getStateName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatenameE()), PubStatex::getStatenameE, bo.getStatenameE());
        lqw.eq(bo.getCountryID() != null, PubStatex::getCountryID, bo.getCountryID());
        lqw.eq(bo.getContinentID() != null, PubStatex::getContinentID, bo.getContinentID());
        lqw.eq(StringUtils.isNotBlank(bo.getStatecode()), PubStatex::getStatecode, bo.getStatecode());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), PubStatex::getRemark, bo.getRemark());
        if(ObjectUtil.isNotEmpty(params.get("CountryIDs"))){
            lqw.in(PubStatex::getCountryID, Convert.toList(params.get("CountryIDs")));
            lqw.ne(PubStatex::getStatecode, "");
            lqw.eq(PubStatex::getContinentID, 1);
        }
        return lqw;
    }

    /**
     * 新增公共州/省
     *
     * @param bo 公共州/省
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubStatexBo bo) {
        PubStatex add = MapstructUtils.convert(bo, PubStatex.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setStateID(add.getStateID());
        }
        return flag;
    }

    /**
     * 修改公共州/省
     *
     * @param bo 公共州/省
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubStatexBo bo) {
        PubStatex update = MapstructUtils.convert(bo, PubStatex.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubStatex entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公共州/省信息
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
     * @param PubStatexBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubStatexBo> PubStatexBos) {
        List<PubStatex> PubStatexs = BeanUtil.copyToList(PubStatexBos, PubStatex.class);
        return baseMapper.saveBatchCom(PubStatexs);
    }
}
