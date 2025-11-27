package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeInvoiceAttach1;
import org.dromara.system.domain.bo.IeInvoiceAttach1Bo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeInvoiceAttach1Vo;
import org.dromara.system.mapper.IeInvoiceAttach1Mapper;
import org.dromara.system.service.IIeInvoiceAttach1Service;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 单证单据打印Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-08
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeInvoiceAttach1ServiceImpl implements IIeInvoiceAttach1Service {

    private final IeInvoiceAttach1Mapper baseMapper;

    /**
     * 查询单证单据打印
     *
     * @param attchid 主键
     * @return 单证单据打印
     */
    @Override
    public IeInvoiceAttach1Vo queryById(Long attchid){
        return baseMapper.selectVoById(attchid);
    }

    /**
     * 分页查询单证单据打印列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证单据打印分页列表
     */
    @Override
    public TableDataInfo<IeInvoiceAttach1Vo> queryPageList(IeInvoiceAttach1Bo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoiceAttach1> lqw = buildQueryWrapper(bo);
        Page<IeInvoiceAttach1Vo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);


        List<IeInvoiceAttach1Vo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 获取包含中文标题的列表
     * @param bo
     * @return
     */
    @Override
    public List<IeInvoiceAttach1Vo> getListWithNameC(IeInvoiceAttach1Bo bo){
        List<IeInvoiceAttach1Vo> listWithNameC = baseMapper.getListWithNameC(bo.getInvoiceno());
        CommTools.clearStrBlank(listWithNameC);
        return listWithNameC;
    }



    /**
     * 查询符合条件的单证单据打印列表
     *
     * @param bo 查询条件
     * @return 单证单据打印列表
     */
    @Override
    public List<IeInvoiceAttach1Vo> queryList(IeInvoiceAttach1Bo bo) {
        LambdaQueryWrapper<IeInvoiceAttach1> lqw = buildQueryWrapper(bo);
        List<IeInvoiceAttach1Vo> ieInvoiceAttach1Vos = baseMapper.selectVoListWithObjname(lqw);
        CommTools.clearStrBlank(ieInvoiceAttach1Vos);
        return ieInvoiceAttach1Vos;
    }

    private LambdaQueryWrapper<IeInvoiceAttach1> buildQueryWrapper(IeInvoiceAttach1Bo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvoiceAttach1> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getAttchid() != null, IeInvoiceAttach1::getAttchid, bo.getAttchid());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IeInvoiceAttach1::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), IeInvoiceAttach1::getObjectno, bo.getObjectno());
        lqw.eq(StringUtils.isNotBlank(bo.getRefdocno()), IeInvoiceAttach1::getRefdocno, bo.getRefdocno());
        lqw.eq(bo.getDocdate() != null, IeInvoiceAttach1::getDocdate, bo.getDocdate());
        lqw.eq(bo.getUniqueid() != null, IeInvoiceAttach1::getUniqueid, bo.getUniqueid());

        return lqw;
    }

    /**
     * 新增单证单据打印
     *
     * @param bo 单证单据打印
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoiceAttach1Bo bo) {
        IeInvoiceAttach1 add = MapstructUtils.convert(bo, IeInvoiceAttach1.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setAttchid(add.getAttchid());
        }
        return flag;
    }

    /**
     * 修改单证单据打印
     *
     * @param bo 单证单据打印
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoiceAttach1Bo bo) {
        IeInvoiceAttach1 update = MapstructUtils.convert(bo, IeInvoiceAttach1.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoiceAttach1 entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单证单据打印信息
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
    public boolean insertBatch(List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos) {
        //添加单据打印信息
        List<IeInvoiceAttach1> ieInvoiceAttach1s = BeanUtil.copyToList(ieInvoiceAttach1bos, IeInvoiceAttach1.class);
        return baseMapper.saveBatchCom(ieInvoiceAttach1s);
    }

    @Override
    public void updateList(ArrayList<IeInvoiceAttach1> ieInvoiceAttach1s) {
//        List<IeInvoiceAttach1> ieInvoiceAttach1clone = BeanUtil.copyToList(ieInvoiceAttach1s, IeInvoiceAttach1.class);
        CollUtil.map(ieInvoiceAttach1s, obj->{
            obj.setUniqueid(null);
            return obj;
        },false);
        baseMapper.updateBatchById(ieInvoiceAttach1s);
    }

    @Override
    public void edit(JSONObject param, IeInvoicesBo ieInvoicesBo) {
        //插入票据打印信息
        List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos_insert = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("insertRecords"), IeInvoiceAttach1Bo.class);
        if(CollUtil.isNotEmpty(ieInvoiceAttach1bos_insert)){
            CollUtil.map(ieInvoiceAttach1bos_insert, obj -> {
                obj.setInvoiceno(ieInvoicesBo.getInvoiceNo());
                obj.setUniqueid(ieInvoicesBo.getInvsid().intValue());
                if(ObjectUtil.isEmpty(obj.getObjText())){
                    obj.setObjText("");
                }
                return obj;
            }, false);
            this.insertBatch(ieInvoiceAttach1bos_insert);
        }


        //删除票据打印信息

        List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos_del = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("removeRecords"), IeInvoiceAttach1Bo.class);
        if(CollUtil.isNotEmpty(ieInvoiceAttach1bos_del)){
            this.deleteWithValidByIds(CollUtil.getFieldValues(ieInvoiceAttach1bos_del, "attchid", Long.class),true);
        }




        //更新票据打印信息
        List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos_update = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("updateRecords"), IeInvoiceAttach1Bo.class);
        if(CollUtil.isNotEmpty(ieInvoiceAttach1bos_update)){
            ArrayList<IeInvoiceAttach1> ieInvoiceAttach1s = (ArrayList<IeInvoiceAttach1>) BeanUtil.copyToList(ieInvoiceAttach1bos_update, IeInvoiceAttach1.class);
            this.updateList(ieInvoiceAttach1s);
        }

    }

    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoiceAttach1> qw = new QueryWrapper<>();
        qw.in("invoiceno", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }

    @Override
    public IeInvoiceAttach1Vo selectVoOne(QueryWrapper<IeInvoiceAttach1> qw) {
        return baseMapper.selectVoOne(qw,false);
    }


}
