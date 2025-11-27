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
import org.dromara.system.domain.PubCityx;
import org.dromara.system.domain.bo.PubCityxBo;
import org.dromara.system.domain.vo.PubCityxVo;
import org.dromara.system.mapper.PubCityxMapper;
import org.dromara.system.service.IPubCityxService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 城市信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubCityxServiceImpl extends ServiceImpl<PubCityxMapper, PubCityx> implements IPubCityxService {

    private final PubCityxMapper baseMapper;

    /**
     * 查询城市信息
     *
     * @param CityID 主键
     * @return 城市信息
     */
    @Override
    public PubCityxVo queryById(Long CityID){
        return baseMapper.selectVoById(CityID);
    }

    /**
     * 分页查询城市信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 城市信息分页列表
     */
    @Override
    public TableDataInfo<PubCityxVo> queryPageList(PubCityxBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubCityx> lqw = buildQueryWrapper(bo);
        Page<PubCityxVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<PubCityxVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的城市信息列表
     *
     * @param bo 查询条件
     * @return 城市信息列表
     */
    @Override
    public List<PubCityxVo> queryList(PubCityxBo bo) {
        LambdaQueryWrapper<PubCityx> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubCityx> buildQueryWrapper(PubCityxBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubCityx> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getCityName()), PubCityx::getCityName, bo.getCityName());
        lqw.like(StringUtils.isNotBlank(bo.getCitynameE()), PubCityx::getCitynameE, bo.getCitynameE());
        lqw.eq(bo.getStateID() != null, PubCityx::getStateID, bo.getStateID());
        lqw.eq(bo.getCountryID() != null, PubCityx::getCountryID, bo.getCountryID());
        lqw.eq(bo.getContinentID() != null, PubCityx::getContinentID, bo.getContinentID());
        lqw.like(StringUtils.isNotBlank(bo.getCityCode1()), PubCityx::getCityCode1, bo.getCityCode1());
        lqw.like(StringUtils.isNotBlank(bo.getCityCode2()), PubCityx::getCityCode2, bo.getCityCode2());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), PubCityx::getRemark, bo.getRemark());
        return lqw;
    }

    /**
     * 新增城市信息
     *
     * @param bo 城市信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubCityxBo bo) {
        PubCityx add = MapstructUtils.convert(bo, PubCityx.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCityID(add.getCityID());
        }
        return flag;
    }

    /**
     * 修改城市信息
     *
     * @param bo 城市信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubCityxBo bo) {
        PubCityx update = MapstructUtils.convert(bo, PubCityx.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubCityx entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除城市信息信息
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
     * @param PubCityxBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubCityxBo> PubCityxBos) {
        List<PubCityx> PubCityxs = BeanUtil.copyToList(PubCityxBos, PubCityx.class);
        return baseMapper.saveBatchCom(PubCityxs);
    }
}
