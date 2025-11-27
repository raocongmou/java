package org.dromara.system.service.impl;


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
import org.dromara.system.domain.IeStandarddoc;
import org.dromara.system.domain.bo.IeStandarddocBo;
import org.dromara.system.domain.vo.IeStandarddocVo;
import org.dromara.system.mapper.IeStandarddocMapper;
import org.dromara.system.service.IIeStandarddocService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 单据编号表Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeStandarddocServiceImpl extends ServiceImpl<IeStandarddocMapper, IeStandarddoc> implements IIeStandarddocService {

    private final IeStandarddocMapper baseMapper;

    /**
     * 查询单据编号表
     *
     * @param ObjectNo 主键
     * @return 单据编号表
     */
    @Override
    public IeStandarddocVo queryById(String ObjectNo){
        return baseMapper.selectVoById(ObjectNo);
    }

    /**
     * 分页查询单据编号表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单据编号表分页列表
     */
    @Override
    public TableDataInfo<IeStandarddocVo> queryPageList(IeStandarddocBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeStandarddoc> lqw = buildQueryWrapper(bo);
        Page<IeStandarddocVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeStandarddocVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的单据编号表列表
     *
     * @param bo 查询条件
     * @return 单据编号表列表
     */
    @Override
    public List<IeStandarddocVo> queryList(IeStandarddocBo bo) {
        LambdaQueryWrapper<IeStandarddoc> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeStandarddoc> buildQueryWrapper(IeStandarddocBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeStandarddoc> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getObjectNo()), IeStandarddoc::getObjectNo, bo.getObjectNo());
        lqw.like(StringUtils.isNotBlank(bo.getObjNameE()), IeStandarddoc::getObjNameE, bo.getObjNameE());
        lqw.like(StringUtils.isNotBlank(bo.getObjNameC()), IeStandarddoc::getObjNameC, bo.getObjNameC());
        lqw.eq(StringUtils.isNotBlank(bo.getDataCtrl()), IeStandarddoc::getDataCtrl, bo.getDataCtrl());

        lqw.like(StringUtils.isNotBlank(bo.getTitleName()), IeStandarddoc::getTitleName, bo.getTitleName());

        return lqw;
    }

    /**
     * 新增单据编号表
     *
     * @param bo 单据编号表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeStandarddocBo bo) {
        IeStandarddoc add = MapstructUtils.convert(bo, IeStandarddoc.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setObjectNo(add.getObjectNo());
        }
        return flag;
    }

    /**
     * 修改单据编号表
     *
     * @param bo 单据编号表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeStandarddocBo bo) {
        IeStandarddoc update = MapstructUtils.convert(bo, IeStandarddoc.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeStandarddoc entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单据编号表信息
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

    @Override
    public List<IeStandarddocVo> listForgongxiang(IeStandarddocBo bo, PageQuery pageQuery) {
        List<IeStandarddocVo> ieStandarddocVos = this.queryList(bo);
        return ieStandarddocVos;
    }


    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeStandarddocBos
     * @return
    */
//    @Override
//    public boolean insertBatch(List<IeStandarddocBo> IeStandarddocBos) {
//        List<IeStandarddoc> IeStandarddocs = BeanUtil.copyToList(IeStandarddocBos, IeStandarddoc.class);
//        return baseMapper.saveBatchCom(IeStandarddocs);
//    }
}
