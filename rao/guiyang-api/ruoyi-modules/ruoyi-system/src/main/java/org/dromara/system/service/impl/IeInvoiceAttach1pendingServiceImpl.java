package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.IeInvoiceAttach1;
import org.dromara.system.domain.IeInvoices1pending;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.dromara.system.domain.vo.IeInvoiceAttach1Vo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeInvoiceAttach1pendingBo;
import org.dromara.system.domain.vo.IeInvoiceAttach1pendingVo;
import org.dromara.system.domain.IeInvoiceAttach1pending;
import org.dromara.system.mapper.IeInvoiceAttach1pendingMapper;
import org.dromara.system.service.IIeInvoiceAttach1pendingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 单据打印Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-01
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvoiceAttach1pendingServiceImpl extends ServiceImpl<IeInvoiceAttach1pendingMapper, IeInvoiceAttach1pending> implements IIeInvoiceAttach1pendingService {

    private final IeInvoiceAttach1pendingMapper baseMapper;

    /**
     * 查询单据打印
     *
     * @param attchid 主键
     * @return 单据打印
     */
    @Override
    public IeInvoiceAttach1pendingVo queryById(Long attchid){
        return baseMapper.selectVoById(attchid);
    }

    /**
     * 分页查询单据打印列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单据打印分页列表
     */
    @Override
    public TableDataInfo<IeInvoiceAttach1pendingVo> queryPageList(IeInvoiceAttach1pendingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoiceAttach1pending> lqw = buildQueryWrapper(bo);
        Page<IeInvoiceAttach1pendingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInvoiceAttach1pendingVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的单据打印列表
     *
     * @param bo 查询条件
     * @return 单据打印列表
     */
    @Override
    public List<IeInvoiceAttach1pendingVo> queryList(IeInvoiceAttach1pendingBo bo) {

        LambdaQueryWrapper<IeInvoiceAttach1pending> lqw = buildQueryWrapper(bo);
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isNotBlank(tenantId)){
            lqw.apply("inv1.tenant_id = {0}", tenantId);
        }else{
            throw new ServiceException("无法获取租户信息");
        }
        List<IeInvoiceAttach1pendingVo> ieInvoiceAttach1Vos = baseMapper.selectVoListWithObjname(lqw);
        CommTools.clearStrBlank(ieInvoiceAttach1Vos);
        return ieInvoiceAttach1Vos;
    }

    private LambdaQueryWrapper<IeInvoiceAttach1pending> buildQueryWrapper(IeInvoiceAttach1pendingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvoiceAttach1pending> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getAttchid() != null, IeInvoiceAttach1pending::getAttchid, bo.getAttchid());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IeInvoiceAttach1pending::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), IeInvoiceAttach1pending::getObjectno, bo.getObjectno());
        lqw.eq(StringUtils.isNotBlank(bo.getRefdocno()), IeInvoiceAttach1pending::getRefdocno, bo.getRefdocno());
        lqw.eq(bo.getDocdate() != null, IeInvoiceAttach1pending::getDocdate, bo.getDocdate());
        lqw.eq(bo.getUniqueid() != null, IeInvoiceAttach1pending::getUniqueid, bo.getUniqueid());
        return lqw;
    }

    /**
     * 新增单据打印
     *
     * @param bo 单据打印
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoiceAttach1pendingBo bo) {
        IeInvoiceAttach1pending add = MapstructUtils.convert(bo, IeInvoiceAttach1pending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setAttchid(add.getAttchid());
        }
        return flag;
    }

    /**
     * 修改单据打印
     *
     * @param bo 单据打印
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoiceAttach1pendingBo bo) {
        IeInvoiceAttach1pending update = MapstructUtils.convert(bo, IeInvoiceAttach1pending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoiceAttach1pending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单据打印信息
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
     * @param IeInvoiceAttach1pendingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeInvoiceAttach1pendingBo> IeInvoiceAttach1pendingBos) {
        List<IeInvoiceAttach1pending> IeInvoiceAttach1pendings = BeanUtil.copyToList(IeInvoiceAttach1pendingBos, IeInvoiceAttach1pending.class);
        return baseMapper.insertBatch(IeInvoiceAttach1pendings);
    }


    @Override
    public void edit(JSONObject param, IeInvoicespendingBo ieInvoicesBo) {
        //插入票据打印信息
        List<IeInvoiceAttach1pendingBo> ieInvoiceAttach1bos_insert = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("insertRecords"), IeInvoiceAttach1pendingBo.class);
        if(CollUtil.isNotEmpty(ieInvoiceAttach1bos_insert)){
            CollUtil.map(ieInvoiceAttach1bos_insert, obj -> {
                obj.setInvoiceno(ieInvoicesBo.getInvoiceNo());
                obj.setUniqueid(ieInvoicesBo.getInvsid());
                if(ObjectUtil.isEmpty(obj.getObjText())){
                    obj.setObjText("");
                }
                return obj;
            }, false);
            this.insertBatch(ieInvoiceAttach1bos_insert);
        }


        //删除票据打印信息

        List<IeInvoiceAttach1pendingBo> ieInvoiceAttach1bos_del = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("removeRecords"), IeInvoiceAttach1pendingBo.class);
        if(CollUtil.isNotEmpty(ieInvoiceAttach1bos_del)){
            this.deleteWithValidByIds(CollUtil.getFieldValues(ieInvoiceAttach1bos_del, "attchid", Long.class),true);
        }




        //更新票据打印信息
        List<IeInvoiceAttach1pendingBo> ieInvoiceAttach1bos_update = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("updateRecords"), IeInvoiceAttach1pendingBo.class);
        if(CollUtil.isNotEmpty(ieInvoiceAttach1bos_update)){
            ArrayList<IeInvoiceAttach1pending> ieInvoiceAttach1s = (ArrayList<IeInvoiceAttach1pending>) BeanUtil.copyToList(ieInvoiceAttach1bos_update, IeInvoiceAttach1pending.class);
            this.updateList(ieInvoiceAttach1s);
        }

    }
    @Override
    public void updateList(ArrayList<IeInvoiceAttach1pending> ieInvoiceAttach1s) {
//        List<IeInvoiceAttach1> ieInvoiceAttach1clone = BeanUtil.copyToList(ieInvoiceAttach1s, IeInvoiceAttach1.class);
        CollUtil.map(ieInvoiceAttach1s, obj->{
            obj.setUniqueid(null);
            return obj;
        },false);
        baseMapper.updateBatchById(ieInvoiceAttach1s);
    }


    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoiceAttach1pending> qw = new QueryWrapper<>();
        qw.in("invoiceno", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }

    @Override
    public List<IeInvoiceAttach1pending> getInvoiceAttach1ByInvoiceNo(String invoiceNo) {
        LambdaQueryWrapper<IeInvoiceAttach1pending> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInvoiceAttach1pending::getInvoiceno, invoiceNo);
        return baseMapper.selectList(lqw);
    }
}
