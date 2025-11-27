package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import io.seata.common.util.CollectionUtils;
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
import org.dromara.system.domain.bo.IeVendorsDevelopBo;
import org.dromara.system.domain.vo.IeVendorsDevelopVo;
import org.dromara.system.domain.IeVendorsDevelop;
import org.dromara.system.mapper.IeVendorsDevelopMapper;
import org.dromara.system.service.IIeVendorsDevelopService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 启信宝对外投资Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-03
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorsDevelopServiceImpl extends ServiceImpl<IeVendorsDevelopMapper, IeVendorsDevelop> implements IIeVendorsDevelopService {

    private final IeVendorsDevelopMapper baseMapper;

    /**
     * 查询启信宝对外投资
     *
     * @param infoid 主键
     * @return 启信宝对外投资
     */
    @Override
    public IeVendorsDevelopVo queryById(Long infoid){
        IeVendorsDevelopVo ieVendorsDevelopVo = baseMapper.selectVoById(infoid);

        return ieVendorsDevelopVo;
    }

    /**
     * 分页查询启信宝对外投资列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝对外投资分页列表
     */
    @Override
    public TableDataInfo<IeVendorsDevelopVo> queryPageList(IeVendorsDevelopBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeVendorsDevelop> lqw = buildQueryWrapper(bo);
        Page<IeVendorsDevelopVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeVendorsDevelopVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的启信宝对外投资列表
     *
     * @param bo 查询条件
     * @return 启信宝对外投资列表
     */
    @Override
    public List<IeVendorsDevelopVo> queryList(IeVendorsDevelopBo bo) {
        LambdaQueryWrapper<IeVendorsDevelop> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorsDevelop> buildQueryWrapper(IeVendorsDevelopBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorsDevelop> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getInfoid() != null, IeVendorsDevelop::getInfoid, bo.getInfoid());
        lqw.eq(StringUtils.isNotBlank(bo.getEid()), IeVendorsDevelop::getEid, bo.getEid());
//        lqw.in(CollectionUtils.isNotEmpty(bo.getChangeTablenames()), IeVendorsDevelop::getChangeTablename, bo.getChangeTablenames());
        lqw.eq(StringUtils.isNotEmpty(bo.getChangeTablename()), IeVendorsDevelop::getChangeTablename, bo.getChangeTablename());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), IeVendorsDevelop::getChangeType, bo.getChangeType());
        lqw.eq(bo.getInsertDate() != null, IeVendorsDevelop::getInsertDate, bo.getInsertDate());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), IeVendorsDevelop::getOrderno, bo.getOrderno());
        lqw.like(StringUtils.isNotBlank(bo.getOrdername()), IeVendorsDevelop::getOrdername, bo.getOrdername());
        lqw.eq(bo.getStartDate() != null, IeVendorsDevelop::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, IeVendorsDevelop::getEndDate, bo.getEndDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDepartment()), IeVendorsDevelop::getDepartment, bo.getDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), IeVendorsDevelop::getContent, bo.getContent());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), IeVendorsDevelop::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), IeVendorsDevelop::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getRole()), IeVendorsDevelop::getRole, bo.getRole());
        lqw.like(StringUtils.isNotBlank(bo.getAreaName()), IeVendorsDevelop::getAreaName, bo.getAreaName());
        lqw.eq(bo.getDate1() != null, IeVendorsDevelop::getDate1, bo.getDate1());
        return lqw;
    }

    /**
     * 新增启信宝对外投资
     *
     * @param bo 启信宝对外投资
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorsDevelopBo bo) {
        IeVendorsDevelop add = MapstructUtils.convert(bo, IeVendorsDevelop.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInfoid(add.getInfoid());
        }
        return flag;
    }

    /**
     * 修改启信宝对外投资
     *
     * @param bo 启信宝对外投资
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorsDevelopBo bo) {
        IeVendorsDevelop update = MapstructUtils.convert(bo, IeVendorsDevelop.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorsDevelop entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除启信宝对外投资信息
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
     * @param IeVendorsDevelopBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorsDevelopBo> IeVendorsDevelopBos) {
        List<IeVendorsDevelop> IeVendorsDevelops = MapstructUtils.convert(IeVendorsDevelopBos, IeVendorsDevelop.class);
        return baseMapper.saveBatchCom(IeVendorsDevelops);
    }
}
