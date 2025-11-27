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
import org.dromara.system.domain.bo.HhywImpnoticinfoBo;
import org.dromara.system.domain.vo.HhywImpnoticinfoVo;
import org.dromara.system.domain.HhywImpnoticinfo;
import org.dromara.system.mapper.HhywImpnoticinfoMapper;
import org.dromara.system.service.IHhywImpnoticinfoService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 联系信息明细表Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-26
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywImpnoticinfoServiceImpl extends ServiceImpl<HhywImpnoticinfoMapper, HhywImpnoticinfo> implements IHhywImpnoticinfoService {

    private final HhywImpnoticinfoMapper baseMapper;

    /**
     * 查询联系信息明细表
     *
     * @param pkid 主键
     * @return 联系信息明细表
     */
    @Override
    public HhywImpnoticinfoVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询联系信息明细表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 联系信息明细表分页列表
     */
    @Override
    public TableDataInfo<HhywImpnoticinfoVo> queryPageList(HhywImpnoticinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpnoticinfo> lqw = buildQueryWrapper(bo);
        Page<HhywImpnoticinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpnoticinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的联系信息明细表列表
     *
     * @param bo 查询条件
     * @return 联系信息明细表列表
     */
    @Override
    public List<HhywImpnoticinfoVo> queryList(HhywImpnoticinfoBo bo) {
        LambdaQueryWrapper<HhywImpnoticinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpnoticinfo> buildQueryWrapper(HhywImpnoticinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpnoticinfo> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getConame()), HhywImpnoticinfo::getConame, bo.getConame());
        lqw.eq(StringUtils.isNotBlank(bo.getCoaddr()), HhywImpnoticinfo::getCoaddr, bo.getCoaddr());
        lqw.eq(StringUtils.isNotBlank(bo.getCountry()), HhywImpnoticinfo::getCountry, bo.getCountry());
        lqw.eq(StringUtils.isNotBlank(bo.getState()), HhywImpnoticinfo::getState, bo.getState());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), HhywImpnoticinfo::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getContact()), HhywImpnoticinfo::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), HhywImpnoticinfo::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), HhywImpnoticinfo::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getZipcode()), HhywImpnoticinfo::getZipcode, bo.getZipcode());
        lqw.eq(bo.getPkid() != null, HhywImpnoticinfo::getPkid, bo.getPkid());
        lqw.eq(bo.getContinfoid() != null, HhywImpnoticinfo::getContinfoid, bo.getContinfoid());
        lqw.eq(StringUtils.isNotBlank(bo.getControla()), HhywImpnoticinfo::getControla, bo.getControla());
        return lqw;
    }

    /**
     * 新增联系信息明细表
     *
     * @param bo 联系信息明细表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpnoticinfoBo bo) {
        HhywImpnoticinfo add = MapstructUtils.convert(bo, HhywImpnoticinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改联系信息明细表
     *
     * @param bo 联系信息明细表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpnoticinfoBo bo) {
        HhywImpnoticinfo update = MapstructUtils.convert(bo, HhywImpnoticinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpnoticinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除联系信息明细表信息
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
     * @param HhywImpnoticinfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpnoticinfoBo> HhywImpnoticinfoBos) {
        List<HhywImpnoticinfo> HhywImpnoticinfos = BeanUtil.copyToList(HhywImpnoticinfoBos, HhywImpnoticinfo.class);
        return baseMapper.saveBatchCom(HhywImpnoticinfos);
    }
}
