package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.bo.IePoinvoicesBo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IePoinvoicem1Bo;
import org.dromara.system.domain.vo.IePoinvoicem1Vo;
import org.dromara.system.domain.IePoinvoicem1;
import org.dromara.system.mapper.IePoinvoicem1Mapper;
import org.dromara.system.service.IIePoinvoicem1Service;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 采购发票商品表Service业务层处理
 *
 * @author Xsx
 * @date 2025-04-15
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IePoinvoicem1ServiceImpl extends ServiceImpl<IePoinvoicem1Mapper, IePoinvoicem1> implements IIePoinvoicem1Service {

    private final IePoinvoicem1Mapper baseMapper;

    /**
     * 查询采购发票商品表
     *
     * @param POMId 主键
     * @return 采购发票商品表
     */
    @Override
    public IePoinvoicem1Vo queryById(Long POMId){
        return baseMapper.selectVoById(POMId);
    }

    /**
     * 分页查询采购发票商品表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 采购发票商品表分页列表
     */
    @Override
    public TableDataInfo<IePoinvoicem1Vo> queryPageList(IePoinvoicem1Bo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePoinvoicem1> lqw = buildQueryWrapper(bo);
        Page<IePoinvoicem1Vo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IePoinvoicem1Vo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的采购发票商品表列表
     *
     * @param bo 查询条件
     * @return 采购发票商品表列表
     */
    @Override
    public List<IePoinvoicem1Vo> queryList(IePoinvoicem1Bo bo) {
        LambdaQueryWrapper<IePoinvoicem1> lqw = buildQueryWrapper(bo);

        return baseMapper.selectVoListWithName(lqw);
    }

    private LambdaQueryWrapper<IePoinvoicem1> buildQueryWrapper(IePoinvoicem1Bo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePoinvoicem1> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPOMId() != null, IePoinvoicem1::getPOMId, bo.getPOMId());
        lqw.eq(StringUtils.isNotBlank(bo.getPOInvoiceNo()), IePoinvoicem1::getPOInvoiceNo, bo.getPOInvoiceNo());
        lqw.eq(StringUtils.isNotBlank(bo.getPONo()), IePoinvoicem1::getPONo, bo.getPONo());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IePoinvoicem1::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtcodec()), IePoinvoicem1::getPdtcodec, bo.getPdtcodec());
        lqw.eq(bo.getNoteamount() != null, IePoinvoicem1::getNoteamount, bo.getNoteamount());
        lqw.eq(bo.getDtra() != null, IePoinvoicem1::getDtra, bo.getDtra());
        lqw.eq(bo.getAtr() != null, IePoinvoicem1::getAtr, bo.getAtr());
        return lqw;
    }

    /**
     * 新增采购发票商品表
     *
     * @param bo 采购发票商品表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePoinvoicem1Bo bo) {
        IePoinvoicem1 add = MapstructUtils.convert(bo, IePoinvoicem1.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPOMId(add.getPOMId());
        }
        return flag;
    }

    /**
     * 修改采购发票商品表
     *
     * @param bo 采购发票商品表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePoinvoicem1Bo bo) {
        IePoinvoicem1 update = MapstructUtils.convert(bo, IePoinvoicem1.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePoinvoicem1 entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除采购发票商品表信息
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
     * @param IePoinvoicem1Bos
     * @return
    */
    @Override
    public boolean insertBatch(List<IePoinvoicem1Bo> IePoinvoicem1Bos) {
        List<IePoinvoicem1> IePoinvoicem1s = BeanUtil.copyToList(IePoinvoicem1Bos, IePoinvoicem1.class);
        return baseMapper.saveBatchCom(IePoinvoicem1s);
    }

    @Override
    public void edit(JSONObject param, IePoinvoicesBo iePoinvoicesBo) {
        //更新商品明细
        JSONArray updateRecords = param.getJSONObject("IePoinvoicem1").getJSONArray("updateRecords");
        if (CollUtil.isNotEmpty(updateRecords)) {

            List<IePoinvoicem1Bo> iePoinvoicem1_update = BeanUtil.copyToList(updateRecords, IePoinvoicem1Bo.class);
            this.updateList(BeanUtil.copyToList(iePoinvoicem1_update, IePoinvoicem1.class));
        }

        //添加明细数据
        List<IePoinvoicem1Bo> iePoinvoicem1bos = BeanUtil.copyToList(param.getJSONObject("IePoinvoicem1").getJSONArray("insertRecords"), IePoinvoicem1Bo.class);
        if (CollUtil.isNotEmpty(iePoinvoicem1bos)) {
            CollUtil.map(iePoinvoicem1bos, obj -> {
                obj.setPOInvoiceNo(iePoinvoicesBo.getPOInvoiceNo());
                return obj;
            }, false);

            this.insertBatch(iePoinvoicem1bos);
        }

        //删除商品明细
        JSONArray removeRecords = param.getJSONObject("IePoinvoicem1").getJSONArray("removeRecords");

        if (CollUtil.isNotEmpty(removeRecords)) {
            List<IePoinvoicem1Bo> iePoinvoicem1_del = BeanUtil.copyToList(removeRecords, IePoinvoicem1Bo.class);
            this.delList(iePoinvoicem1_del);
        }

    }

    @Override
    public void delList(List<IePoinvoicem1Bo> iePoinvoicem1_del) {
        String pOInvoiceNo = iePoinvoicem1_del.get(0).getPOInvoiceNo();
        QueryWrapper<IePoinvoicem1> qw = new QueryWrapper<>();
        qw.eq("POInvoiceNo", pOInvoiceNo);
        baseMapper.delete(qw);

    }

    /**
     * 更新
     * @param iePoinvoicem1s
     */
    public void updateList(List<IePoinvoicem1> iePoinvoicem1s) {
//        ArrayList<IePoinvoicem1> updateList = CollUtil.newArrayList();
        baseMapper.updateBatchById(iePoinvoicem1s);
    }


}
