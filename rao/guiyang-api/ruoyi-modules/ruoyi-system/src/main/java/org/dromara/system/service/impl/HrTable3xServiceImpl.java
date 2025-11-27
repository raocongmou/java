package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Dict;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HrJobpostx;
import org.dromara.system.domain.vo.SysDictDataVo;
import org.dromara.system.mapper.HrJobpostxMapper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HrTable3xBo;
import org.dromara.system.domain.vo.HrTable3xVo;
import org.dromara.system.domain.HrTable3x;
import org.dromara.system.mapper.HrTable3xMapper;
import org.dromara.system.service.IHrTable3xService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.service.IHrJobpostxService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户属性Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-26
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HrTable3xServiceImpl extends ServiceImpl<HrTable3xMapper, HrTable3x> implements IHrTable3xService {

    private final HrTable3xMapper baseMapper;
    private final HrJobpostxMapper hrJobpostxMapper;

    /**
     * 查询用户属性
     *
     * @param RefID 主键
     * @return 用户属性
     */
    @Override
    public HrTable3xVo queryById(Long RefID){
        return baseMapper.selectVoById(RefID);
    }

    /**
     * 分页查询用户属性列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户属性分页列表
     */
    @Override
    public TableDataInfo<HrTable3xVo> queryPageList(HrTable3xBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HrTable3x> lqw = buildQueryWrapper(bo);
        Page<HrTable3xVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HrTable3xVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户属性列表
     *
     * @param bo 查询条件
     * @return 用户属性列表
     */
    @Override
    public List<HrTable3xVo> queryList(HrTable3xBo bo) {
        LambdaQueryWrapper<HrTable3x> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HrTable3x> buildQueryWrapper(HrTable3xBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HrTable3x> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getRefObj()), HrTable3x::getRefObj, bo.getRefObj());
        lqw.eq(StringUtils.isNotBlank(bo.getRefValueCode()), HrTable3x::getRefValueCode, bo.getRefValueCode());
        lqw.eq(StringUtils.isNotBlank(bo.getRefvalueE()), HrTable3x::getRefvalueE, bo.getRefvalueE());
        lqw.eq(StringUtils.isNotBlank(bo.getRefValue()), HrTable3x::getRefValue, bo.getRefValue());
        lqw.eq(bo.getUsed() != null, HrTable3x::getUsed, bo.getUsed());
        return lqw;
    }

    /**
     * 新增用户属性
     *
     * @param bo 用户属性
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HrTable3xBo bo) {
        HrTable3x add = MapstructUtils.convert(bo, HrTable3x.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setRefID(add.getRefID());
        }
        return flag;
    }

    /**
     * 修改用户属性
     *
     * @param bo 用户属性
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HrTable3xBo bo) {
        HrTable3x update = MapstructUtils.convert(bo, HrTable3x.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HrTable3x entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户属性信息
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
     * @param HrTable3xBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HrTable3xBo> HrTable3xBos) {
        List<HrTable3x> HrTable3xs = BeanUtil.copyToList(HrTable3xBos, HrTable3x.class);
        return baseMapper.saveBatchCom(HrTable3xs);
    }

    @Override
    public List<SysDictDataVo> queryPageListByType(String dictType) {
        HrTable3xBo hrTable3xBo = new HrTable3xBo();
        hrTable3xBo.setRefObj(dictType);
        LambdaQueryWrapper<HrTable3x> lqw = this.buildQueryWrapper(hrTable3xBo);
        List<HrTable3xVo> hrTable3xVos = baseMapper.selectVoList(lqw);

        List<SysDictDataVo> sysDictDataVos =new ArrayList<>();
        CollectionUtil.forEach(hrTable3xVos, (item, index) -> {
            SysDictDataVo sysDictDataVo = new SysDictDataVo();
            sysDictDataVo.setDictLabel(item.getRefValue());
            sysDictDataVo.setDictValue(item.getRefValueCode());
            sysDictDataVos.add(sysDictDataVo);
        });
        CommTools.clearStrBlank(sysDictDataVos);
        return sysDictDataVos;
    }

    /**
     * 获取岗位信息
     * @return
     */
    @Override
    public List<Dict> getJobPostX() {
//        LambdaQueryWrapper<HrJobpostx> law = Wrappers.lambdaQuery(HrJobpostx.class);
//        law.eq(HrJobpostx::getFlag, 0);
        List<HrJobpostx> hrJobpostxs = hrJobpostxMapper.selectList();
        List<Dict> re = hrJobpostxs.stream().map(item -> {
            Dict dict = Dict.create();
            dict.set("value", item.getJobPostID());
            dict.set("label", item.getJobPostName());
            return dict;
        }).toList();

        return re;
    }
}
