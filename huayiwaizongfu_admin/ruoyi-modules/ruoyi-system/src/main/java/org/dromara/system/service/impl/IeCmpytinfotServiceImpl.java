package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeCmpytinfot;
import org.dromara.system.domain.bo.IeCmpytinfotBo;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.mapper.IeCmpytinfotMapper;
import org.dromara.system.service.IIeCmpytinfotService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 公司联系信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-09
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeCmpytinfotServiceImpl implements IIeCmpytinfotService {

    private final IeCmpytinfotMapper baseMapper;

    @Override
    public Long getContinfoid(){
        QueryWrapper<IeCmpytinfot> qw = new QueryWrapper<>();
        qw.eq("control","Y");
        qw.select("continfoid");
        IeCmpytinfot ieCmpytinfot = baseMapper.selectOne(qw);
        return ieCmpytinfot.getContinfoid();

    }

    /**
     * 查询公司联系信息
     *
     * @param continfoid 主键
     * @return 公司联系信息
     */
    @Override
    public IeCmpytinfotVo queryById(Long continfoid){
        return baseMapper.selectVoById(continfoid);
    }

    /**
     * 分页查询公司联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公司联系信息分页列表
     */
    @Override
    public TableDataInfo<IeCmpytinfotVo> queryPageList(IeCmpytinfotBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeCmpytinfot> lqw = buildQueryWrapper(bo);
        lqw.eq(IeCmpytinfot::getContinfotype,1);
        Page<IeCmpytinfotVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeCmpytinfotVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公司联系信息列表
     *
     * @param bo 查询条件
     * @return 公司联系信息列表
     */
    @Override
    public List<IeCmpytinfotVo> queryList(IeCmpytinfotBo bo) {
        LambdaQueryWrapper<IeCmpytinfot> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeCmpytinfot> buildQueryWrapper(IeCmpytinfotBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeCmpytinfot> lqw = Wrappers.lambdaQuery();
        lqw.like(StrUtil.isNotBlank(bo.getConame()), IeCmpytinfot::getConame, bo.getConame());
        lqw.like(StrUtil.isNotBlank(bo.getCocode()), IeCmpytinfot::getCocode,bo.getCocode());
        lqw.like(StrUtil.isNotBlank(bo.getTaxno()), IeCmpytinfot::getTaxno,bo.getTaxno());
        lqw.eq(StrUtil.isNotBlank(bo.getConamejc()),IeCmpytinfot::getConamejc,bo.getConamejc());
        return lqw;
    }

    /**
     * 新增公司联系信息
     *
     * @param bo 公司联系信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeCmpytinfotBo bo) {
        IeCmpytinfot add = MapstructUtils.convert(bo, IeCmpytinfot.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setContinfoid(add.getContinfoid());
        }
        return flag;
    }

    /**
     * 修改公司联系信息
     *
     * @param bo 公司联系信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeCmpytinfotBo bo) {
        IeCmpytinfot update = MapstructUtils.convert(bo, IeCmpytinfot.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeCmpytinfot entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公司联系信息信息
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

    @Override
    public IeCmpytinfotVo queryBybo(IeCmpytinfotBo bo) {
        LambdaQueryWrapper<IeCmpytinfot> lqw = this.buildQueryWrapper(bo);

        IeCmpytinfot one = baseMapper.selectOne(lqw);
        CommTools.clearStrBlankone(one);
        return BeanUtil.toBean(one,IeCmpytinfotVo.class);

    }
}
