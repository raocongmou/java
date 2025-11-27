package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.HrEntrustinfo;
import org.dromara.system.domain.bo.HrEntrustinfoBo;
import org.dromara.system.domain.vo.HrEntrustinfoVo;
import org.dromara.system.mapper.HrEntrustinfoMapper;
import org.dromara.system.service.IHrEntrustinfoService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 合作方基本信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-06-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class HrEntrustinfoServiceImpl extends ServiceImpl<HrEntrustinfoMapper, HrEntrustinfo> implements IHrEntrustinfoService {

    private final HrEntrustinfoMapper baseMapper;

    /**
     * 查询合作方基本信息
     *
     * @param sid 主键
     * @return 合作方基本信息
     */
    @Override
    public HrEntrustinfoVo queryById(Long sid){
        return baseMapper.selectVoById(sid);
    }

    /**
     * 分页查询合作方基本信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 合作方基本信息分页列表
     */
    @Override
    public TableDataInfo<HrEntrustinfoVo> queryPageList(HrEntrustinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HrEntrustinfo> lqw = buildQueryWrapper(bo);
        Page<HrEntrustinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HrEntrustinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的合作方基本信息列表
     *
     * @param bo 查询条件
     * @return 合作方基本信息列表
     */
    @Override
    public List<HrEntrustinfoVo> queryList(HrEntrustinfoBo bo) {
        LambdaQueryWrapper<HrEntrustinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HrEntrustinfo> buildQueryWrapper(HrEntrustinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HrEntrustinfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getSid() != null, HrEntrustinfo::getSid, bo.getSid());
        lqw.eq(bo.getEmployeeid() != null, HrEntrustinfo::getEmployeeid, bo.getEmployeeid());
        lqw.eq(StringUtils.isNotBlank(bo.getLegalman()), HrEntrustinfo::getLegalman, bo.getLegalman());
        lqw.eq(bo.getRegisteredcap() != null, HrEntrustinfo::getRegisteredcap, bo.getRegisteredcap());
        lqw.eq(bo.getStartdate() != null, HrEntrustinfo::getStartdate, bo.getStartdate());
        lqw.eq(StringUtils.isNotBlank(bo.getContactc1()), HrEntrustinfo::getContactc1, bo.getContactc1());
        lqw.eq(StringUtils.isNotBlank(bo.getContactc2()), HrEntrustinfo::getContactc2, bo.getContactc2());
        lqw.eq(StringUtils.isNotBlank(bo.getContactc3()), HrEntrustinfo::getContactc3, bo.getContactc3());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone1()), HrEntrustinfo::getPhone1, bo.getPhone1());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone2()), HrEntrustinfo::getPhone2, bo.getPhone2());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone3()), HrEntrustinfo::getPhone3, bo.getPhone3());
        lqw.eq(StringUtils.isNotBlank(bo.getBp1()), HrEntrustinfo::getBp1, bo.getBp1());
        lqw.eq(StringUtils.isNotBlank(bo.getBp2()), HrEntrustinfo::getBp2, bo.getBp2());
        lqw.eq(StringUtils.isNotBlank(bo.getBp3()), HrEntrustinfo::getBp3, bo.getBp3());
        return lqw;
    }

    /**
     * 新增合作方基本信息
     *
     * @param bo 合作方基本信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HrEntrustinfoBo bo) {
        HrEntrustinfo add = MapstructUtils.convert(bo, HrEntrustinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setSid(add.getSid());
        }
        return flag;
    }

    /**
     * 修改合作方基本信息
     *
     * @param bo 合作方基本信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HrEntrustinfoBo bo) {
        HrEntrustinfo update = MapstructUtils.convert(bo, HrEntrustinfo.class);
        validEntityBeforeSave(update);
        boolean hasValidFields = hasNonNullFieldsExceptSid(update);
        if (hasValidFields){
            return baseMapper.updateById(update) > 0;
        }else{
            return true;
        }

    }


    private boolean hasNonNullFieldsExceptSid(Object obj) {
        if (obj == null) {
            return false;
        }

        Field[] fields = obj.getClass().getDeclaredFields();
        for (Field field : fields) {
            // 跳过sid字段和静态字段
            if ("sid".equals(field.getName()) || java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                continue;
            }

            field.setAccessible(true);
            try {
                Object value = field.get(obj);
                // 如果发现非空字段，返回true
                if (value != null) {
                    return true;
                }
            } catch (IllegalAccessException e) {
                // 忽略访问异常
            }
        }

        // 所有字段都为空
        return false;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HrEntrustinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除合作方基本信息信息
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
     * @param HrEntrustinfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HrEntrustinfoBo> HrEntrustinfoBos) {
        List<HrEntrustinfo> HrEntrustinfos = BeanUtil.copyToList(HrEntrustinfoBos, HrEntrustinfo.class);
        return baseMapper.saveBatchCom(HrEntrustinfos);
    }

    /**
     * 根据员工ID查询合作方基础信息
     * @param employeeID
     * @return
     */
    @Override
    public HrEntrustinfoVo getinfoByEmployeeID(Long employeeID) {
        HrEntrustinfoVo vo = baseMapper.selectVoOne(new QueryWrapper<HrEntrustinfo>().eq("employeeid", employeeID));
        CommTools.clearStrBlankone(vo);
        return vo;
    }
}
