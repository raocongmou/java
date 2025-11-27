package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.PubCityxNew;
import org.dromara.system.domain.PubStatexNew;
import org.dromara.system.domain.bo.PubCityxNewBo;
import org.dromara.system.domain.bo.PubStatexNewBo;
import org.dromara.system.domain.vo.PubCityxNewVo;
import org.dromara.system.mapper.PubCityxNewMapper;
import org.dromara.system.service.IPubCityxNewService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内市名称Service业务层处理
 *
 * @author Xsx
 * @date 2025-06-26
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubCityxNewServiceImpl extends ServiceImpl<PubCityxNewMapper, PubCityxNew> implements IPubCityxNewService {

    private final PubCityxNewMapper baseMapper;

    /**
     * 查询国内市名称
     *
     * @param CityID 主键
     * @return 国内市名称
     */
    @Override
    public PubCityxNewVo queryById(Long CityID){
        return baseMapper.selectVoById(CityID);
    }

    /**
     * 分页查询国内市名称列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内市名称分页列表
     */
    @Override
    public TableDataInfo<PubCityxNewVo> queryPageList(PubCityxNewBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubCityxNew> lqw = buildQueryWrapper(bo);
        Page<PubCityxNewVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<PubCityxNewVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内市名称列表
     *
     * @param bo 查询条件
     * @return 国内市名称列表
     */
    @Override
    public List<PubCityxNewVo> queryList(PubCityxNewBo bo) {
        LambdaQueryWrapper<PubCityxNew> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubCityxNew> buildQueryWrapper(PubCityxNewBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubCityxNew> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getCityID() != null, PubCityxNew::getCityID, bo.getCityID());
        lqw.like(StringUtils.isNotBlank(bo.getCityName()), PubCityxNew::getCityName, bo.getCityName());
        lqw.eq(bo.getStateID() != null, PubCityxNew::getStateID, bo.getStateID());
        return lqw;
    }

    /**
     * 新增国内市名称
     *
     * @param bo 国内市名称
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubCityxNewBo bo) {
        PubCityxNew add = MapstructUtils.convert(bo, PubCityxNew.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCityID(add.getCityID());
        }
        return flag;
    }

    /**
     * 修改国内市名称
     *
     * @param bo 国内市名称
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubCityxNewBo bo) {
        PubCityxNew update = MapstructUtils.convert(bo, PubCityxNew.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubCityxNew entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内市名称信息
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
     * @param PubCityxNewBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubCityxNewBo> PubCityxNewBos) {
        List<PubCityxNew> PubCityxNews = BeanUtil.copyToList(PubCityxNewBos, PubCityxNew.class);
        return baseMapper.saveBatchCom(PubCityxNews);
    }


    /**
     * 根据省的名字获取市列表
     * @param statexbo
     * @param cityxNewBo
     * @return
     */
    @Override
    public List<PubCityxNewVo> queryListByStatename(PubStatexNewBo statexbo, PubCityxNewBo cityxNewBo) {

        if(statexbo.getStateName() ==  null){
            throw new ServiceException("请输入省名称");
        }

        //先根据省名称拿到id
        LambdaQueryWrapper<PubStatexNew> lawstate = Wrappers.lambdaQuery(PubStatexNew.class);
        lawstate.eq(PubStatexNew::getStateName, statexbo.getStateName());
        PubStatexNew stateone = Db.getOne(lawstate);

        cityxNewBo.setStateID(stateone.getStateID());
        LambdaQueryWrapper<PubCityxNew> lawcity = this.buildQueryWrapper(cityxNewBo);
        return baseMapper.selectVoList(lawcity);
    }
}
