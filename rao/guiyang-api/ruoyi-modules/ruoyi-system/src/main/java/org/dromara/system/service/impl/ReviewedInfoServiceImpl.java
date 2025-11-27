package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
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
import org.dromara.system.domain.bo.ReviewedInfoBo;
import org.dromara.system.domain.vo.ReviewedInfoVo;
import org.dromara.system.domain.ReviewedInfo;
import org.dromara.system.mapper.ReviewedInfoMapper;
import org.dromara.system.service.IReviewedInfoService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户待审批记录Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-15
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class ReviewedInfoServiceImpl extends ServiceImpl<ReviewedInfoMapper, ReviewedInfo> implements IReviewedInfoService {

    private final ReviewedInfoMapper baseMapper;

    /**
     * 查询用户待审批记录
     *
     * @param pkid 主键
     * @return 用户待审批记录
     */
    @Override
    public ReviewedInfoVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询用户待审批记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户待审批记录分页列表
     */
    @Override
    public TableDataInfo<ReviewedInfoVo> queryPageList(ReviewedInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ReviewedInfo> lqw = buildQueryWrapper(bo);
        Page<ReviewedInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<ReviewedInfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户待审批记录列表
     *
     * @param bo 查询条件
     * @return 用户待审批记录列表
     */
    @Override
    public List<ReviewedInfoVo> queryList(ReviewedInfoBo bo) {
        LambdaQueryWrapper<ReviewedInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ReviewedInfo> buildQueryWrapper(ReviewedInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ReviewedInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, ReviewedInfo::getPkid, bo.getPkid());
        lqw.eq(bo.getCreatetime() != null, ReviewedInfo::getCreatetime, bo.getCreatetime());
        lqw.eq(bo.getEmpid() != null, ReviewedInfo::getEmpid, bo.getEmpid());
        lqw.eq(bo.getRuid() != null, ReviewedInfo::getRuid, bo.getRuid());
        return lqw;
    }

    /**
     * 新增用户待审批记录
     *
     * @param bo 用户待审批记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ReviewedInfoBo bo) {
        ReviewedInfo add = MapstructUtils.convert(bo, ReviewedInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改用户待审批记录
     *
     * @param bo 用户待审批记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ReviewedInfoBo bo) {
        ReviewedInfo update = MapstructUtils.convert(bo, ReviewedInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ReviewedInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户待审批记录信息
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
     * @param ReviewedInfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<ReviewedInfoBo> ReviewedInfoBos) {
        List<ReviewedInfo> ReviewedInfos = BeanUtil.copyToList(ReviewedInfoBos, ReviewedInfo.class);
        return baseMapper.saveBatchCom(ReviewedInfos);
    }
}
