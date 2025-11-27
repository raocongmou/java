package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IePaymentfiles;
import org.dromara.system.domain.bo.IePaymentfilesBo;
import org.dromara.system.domain.vo.IePaymentfilesVo;
import org.dromara.system.mapper.IePaymentfilesMapper;
import org.dromara.system.service.IIePaymentfilesService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 付款单附件Service业务层处理
 *
 * @author Xsx
 * @date 2024-11-30
 */
@RequiredArgsConstructor
@Service
public class IePaymentfilesServiceImpl implements IIePaymentfilesService {

    private final IePaymentfilesMapper baseMapper;

    /**
     * 查询付款单附件
     *
     * @param id 主键
     * @return 付款单附件
     */
    @Override
    public IePaymentfilesVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询付款单附件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 付款单附件分页列表
     */
    @Override
    public TableDataInfo<IePaymentfilesVo> queryPageList(IePaymentfilesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePaymentfiles> lqw = buildQueryWrapper(bo);
        Page<IePaymentfilesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的付款单附件列表
     *
     * @param bo 查询条件
     * @return 付款单附件列表
     */
    @Override
    public List<IePaymentfilesVo> queryList(IePaymentfilesBo bo) {
        LambdaQueryWrapper<IePaymentfiles> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IePaymentfiles> buildQueryWrapper(IePaymentfilesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePaymentfiles> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getDocentry() != null, IePaymentfiles::getDocentry, bo.getDocentry());
        lqw.eq(bo.getOssid() != null, IePaymentfiles::getOssid, bo.getOssid());
        lqw.eq(StringUtils.isNotBlank(bo.getFileurl()), IePaymentfiles::getFileurl, bo.getFileurl());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), IePaymentfiles::getTitle, bo.getTitle());
        return lqw;
    }

    /**
     * 新增付款单附件
     *
     * @param bo 付款单附件
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePaymentfilesBo bo) {
        IePaymentfiles add = MapstructUtils.convert(bo, IePaymentfiles.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改付款单附件
     *
     * @param bo 付款单附件
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePaymentfilesBo bo) {
        IePaymentfiles update = MapstructUtils.convert(bo, IePaymentfiles.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePaymentfiles entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除付款单附件信息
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
}
