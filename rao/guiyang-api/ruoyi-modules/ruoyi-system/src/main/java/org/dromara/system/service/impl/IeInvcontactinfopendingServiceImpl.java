package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IeInvcontactinfo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeInvcontactinfopendingBo;
import org.dromara.system.domain.vo.IeInvcontactinfopendingVo;
import org.dromara.system.domain.IeInvcontactinfopending;
import org.dromara.system.mapper.IeInvcontactinfopendingMapper;
import org.dromara.system.service.IIeInvcontactinfopendingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.*;

/**
 * 单证受理联系信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-01
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvcontactinfopendingServiceImpl extends ServiceImpl<IeInvcontactinfopendingMapper, IeInvcontactinfopending> implements IIeInvcontactinfopendingService {

    private final IeInvcontactinfopendingMapper baseMapper;

    /**
     * 查询单证受理联系信息
     *
     * @param ContactInfoID 主键
     * @return 单证受理联系信息
     */
    @Override
    public IeInvcontactinfopendingVo queryById(Long ContactInfoID){
        return baseMapper.selectVoById(ContactInfoID);
    }

    /**
     * 分页查询单证受理联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理联系信息分页列表
     */
    @Override
    public TableDataInfo<IeInvcontactinfopendingVo> queryPageList(IeInvcontactinfopendingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvcontactinfopending> lqw = buildQueryWrapper(bo);
        Page<IeInvcontactinfopendingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInvcontactinfopendingVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的单证受理联系信息列表
     *
     * @param bo 查询条件
     * @return 单证受理联系信息列表
     */
    @Override
    public List<IeInvcontactinfopendingVo> queryList(IeInvcontactinfopendingBo bo) {
        LambdaQueryWrapper<IeInvcontactinfopending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvcontactinfopending> buildQueryWrapper(IeInvcontactinfopendingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvcontactinfopending> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增单证受理联系信息
     *
     * @param bo 单证受理联系信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvcontactinfopendingBo bo) {
        IeInvcontactinfopending add = MapstructUtils.convert(bo, IeInvcontactinfopending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setContactInfoID(add.getContactInfoID());
        }
        return flag;
    }

    /**
     * 修改单证受理联系信息
     *
     * @param bo 单证受理联系信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvcontactinfopendingBo bo) {
        IeInvcontactinfopending update = MapstructUtils.convert(bo, IeInvcontactinfopending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvcontactinfopending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单证受理联系信息信息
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
     * @param IeInvcontactinfopendingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeInvcontactinfopendingBo> IeInvcontactinfopendingBos) {
        List<IeInvcontactinfopending> IeInvcontactinfopendings = BeanUtil.copyToList(IeInvcontactinfopendingBos, IeInvcontactinfopending.class);
//        return baseMapper.saveBatchCom(IeInvcontactinfopendings);
        return baseMapper.insertBatch(IeInvcontactinfopendings);
    }

    @Override
    public void updateList(ArrayList<IeInvcontactinfopending> ieInvcontactinfos) {
        List<IeInvcontactinfopending> ieInvcontactinfosclone = BeanUtil.copyToList(ieInvcontactinfos, IeInvcontactinfopending.class);
        CollUtil.map(ieInvcontactinfosclone, obj->{
            obj.setUniqueid(null);
            return obj;
        },false);
        baseMapper.updateBatchById(ieInvcontactinfosclone);
    }


    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvcontactinfopending> qw = new QueryWrapper<>();
        qw.in("InvoiceNo", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }

    @Override
    public Map<String, IeInvcontactinfopending> getContactinfos(String invoiceNo) {
        LambdaQueryWrapper<IeInvcontactinfopending> invcontactinfoLaw = Wrappers.lambdaQuery(IeInvcontactinfopending.class);
        invcontactinfoLaw.eq(IeInvcontactinfopending::getInvoiceNo, invoiceNo);

        List<IeInvcontactinfopending> res = baseMapper.selectList(invcontactinfoLaw);
        Map<String, IeInvcontactinfopending> identityMap = CollStreamUtil.toIdentityMap(res, IeInvcontactinfopending::getControla);

        return identityMap;
    }

    @Override
    public HashMap<String, Object> getInvContactInfoByInvoiceNo(String InvoiceNo) {
        LambdaQueryWrapper<IeInvcontactinfopending> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInvcontactinfopending::getInvoiceNo, InvoiceNo);
        List<IeInvcontactinfopending> ieInvcontactinfos = baseMapper.selectList(lqw);
        CommTools.clearStrBlank(ieInvcontactinfos);
        List<IeInvcontactinfopendingVo> ieInvcontactinfoVos = BeanUtil.copyToList(ieInvcontactinfos, IeInvcontactinfopendingVo.class);

        HashMap<String, Object> objectObjectHashMap = MapUtil.newHashMap();
        CollUtil.map(ieInvcontactinfoVos, obj->{
            if (obj.getControla().equals("B")){
                objectObjectHashMap.put("B",obj);
            }else if (obj.getControla().equals("C")){
                objectObjectHashMap.put("C",obj);
            }
            return obj;
        },false);
//        IeInvcontactinfoVo oneByField = CollUtil.findOneByField(ieInvcontactinfoVos, "Controla", "B");
        return objectObjectHashMap;
    }

    @Override
    public HashMap<String, Object> getInvContactInfoByUniqueid(Integer invsid) {
        LambdaQueryWrapper<IeInvcontactinfopending> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInvcontactinfopending::getUniqueid, invsid);
        List<IeInvcontactinfopending> ieInvcontactinfos = baseMapper.selectList(lqw);
        CommTools.clearStrBlank(ieInvcontactinfos);
        List<IeInvcontactinfopendingVo> ieInvcontactinfoVos = BeanUtil.copyToList(ieInvcontactinfos, IeInvcontactinfopendingVo.class);

        HashMap<String, Object> objectObjectHashMap = MapUtil.newHashMap();
        CollUtil.map(ieInvcontactinfoVos, obj->{
            if (obj.getControla().equals("B")){
                objectObjectHashMap.put("B",obj);
            }else if (obj.getControla().equals("C")){
                objectObjectHashMap.put("C",obj);
            }
            return obj;
        },false);
        return objectObjectHashMap;
    }

}
