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
import org.dromara.system.domain.PubCountryx;
import org.dromara.system.domain.bo.PubCountryxBo;
import org.dromara.system.domain.vo.PubCountryxVo;
import org.dromara.system.mapper.PubCountryxMapper;
import org.dromara.system.service.IPubCountryxService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国家地区Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubCountryxServiceImpl extends ServiceImpl<PubCountryxMapper, PubCountryx> implements IPubCountryxService {

    private final PubCountryxMapper baseMapper;

    /**
     * 查询国家地区
     *
     * @param CountryID 主键
     * @return 国家地区
     */
    @Override
    public PubCountryxVo queryById(Long CountryID){
        return baseMapper.selectVoById(CountryID);
    }

    /**
     * 分页查询国家地区列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国家地区分页列表
     */
    @Override
    public TableDataInfo<PubCountryxVo> queryPageList(PubCountryxBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubCountryx> lqw = buildQueryWrapper(bo);
        Page<PubCountryxVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<PubCountryxVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国家地区列表
     *
     * @param bo 查询条件
     * @return 国家地区列表
     */
    @Override
    public List<PubCountryxVo> queryList(PubCountryxBo bo) {
        LambdaQueryWrapper<PubCountryx> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubCountryx> buildQueryWrapper(PubCountryxBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubCountryx> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getCountryID() != null, PubCountryx::getCountryID, bo.getCountryID());
        lqw.like(StringUtils.isNotBlank(bo.getCountryName()), PubCountryx::getCountryName, bo.getCountryName());
        lqw.like(StringUtils.isNotBlank(bo.getCountrynameE()), PubCountryx::getCountrynameE, bo.getCountrynameE());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrycodeE()), PubCountryx::getCountrycodeE, bo.getCountrycodeE());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrycodeC()), PubCountryx::getCountrycodeC, bo.getCountrycodeC());
        lqw.eq(StringUtils.isNotBlank(bo.getCustomNo()), PubCountryx::getCustomNo, bo.getCustomNo());
        return lqw;
    }

    /**
     * 新增国家地区
     *
     * @param bo 国家地区
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubCountryxBo bo) {
        PubCountryx add = MapstructUtils.convert(bo, PubCountryx.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCountryID(add.getCountryID());
        }
        return flag;
    }

    /**
     * 修改国家地区
     *
     * @param bo 国家地区
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubCountryxBo bo) {
        PubCountryx update = MapstructUtils.convert(bo, PubCountryx.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubCountryx entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国家地区信息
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
     * @param PubCountryxBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubCountryxBo> PubCountryxBos) {
        List<PubCountryx> PubCountryxs = BeanUtil.copyToList(PubCountryxBos, PubCountryx.class);
        return baseMapper.saveBatchCom(PubCountryxs);
    }
}
