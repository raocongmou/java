package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
import org.dromara.system.domain.bo.IeJesuanPoinvoiceBo;
import org.dromara.system.domain.vo.IeJesuanPoinvoiceVo;
import org.dromara.system.domain.IeJesuanPoinvoice;
import org.dromara.system.mapper.IeJesuanPoinvoiceMapper;
import org.dromara.system.service.IIeJesuanPoinvoiceService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 结算单开票信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-24
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeJesuanPoinvoiceServiceImpl extends ServiceImpl<IeJesuanPoinvoiceMapper, IeJesuanPoinvoice> implements IIeJesuanPoinvoiceService {

    private final IeJesuanPoinvoiceMapper baseMapper;

    /**
     * 查询结算单开票信息
     *
     * @param MID 主键
     * @return 结算单开票信息
     */
    @Override
    public IeJesuanPoinvoiceVo queryById(Long MID){
        return baseMapper.selectVoById(MID);
    }

    /**
     * 分页查询结算单开票信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单开票信息分页列表
     */
    @Override
    public TableDataInfo<IeJesuanPoinvoiceVo> queryPageList(IeJesuanPoinvoiceBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeJesuanPoinvoice> lqw = buildQueryWrapper(bo);
        Page<IeJesuanPoinvoiceVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeJesuanPoinvoiceVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的结算单开票信息列表
     *
     * @param bo 查询条件
     * @return 结算单开票信息列表
     */
    @Override
    public List<IeJesuanPoinvoiceVo> queryList(IeJesuanPoinvoiceBo bo) {
        LambdaQueryWrapper<IeJesuanPoinvoice> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeJesuanPoinvoice> buildQueryWrapper(IeJesuanPoinvoiceBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeJesuanPoinvoice> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getMID() != null, IeJesuanPoinvoice::getMID, bo.getMID());
        lqw.eq(bo.getSID() != null, IeJesuanPoinvoice::getSID, bo.getSID());
        lqw.eq(StringUtils.isNotBlank(bo.getPoinvoiceno()), IeJesuanPoinvoice::getPoinvoiceno, bo.getPoinvoiceno());
        lqw.eq(bo.getInvoicedate() != null, IeJesuanPoinvoice::getInvoicedate, bo.getInvoicedate());
        lqw.eq(StringUtils.isNotBlank(bo.getConamee()), IeJesuanPoinvoice::getConamee, bo.getConamee());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtcodec()), IeJesuanPoinvoice::getPdtcodec, bo.getPdtcodec());
        lqw.eq(bo.getNoteamount() != null, IeJesuanPoinvoice::getNoteamount, bo.getNoteamount());
        lqw.eq(bo.getDtra() != null, IeJesuanPoinvoice::getDtra, bo.getDtra());
        lqw.eq(bo.getAtr() != null, IeJesuanPoinvoice::getAtr, bo.getAtr());
        lqw.eq(bo.getOtherrate() != null, IeJesuanPoinvoice::getOtherrate, bo.getOtherrate());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), IeJesuanPoinvoice::getNote, bo.getNote());
        return lqw;
    }

    /**
     * 新增结算单开票信息
     *
     * @param bo 结算单开票信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeJesuanPoinvoiceBo bo) {
        IeJesuanPoinvoice add = MapstructUtils.convert(bo, IeJesuanPoinvoice.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMID(add.getMID());
        }
        return flag;
    }

    /**
     * 修改结算单开票信息
     *
     * @param bo 结算单开票信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeJesuanPoinvoiceBo bo) {
        IeJesuanPoinvoice update = MapstructUtils.convert(bo, IeJesuanPoinvoice.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeJesuanPoinvoice entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除结算单开票信息信息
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
     * @param IeJesuanPoinvoiceBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeJesuanPoinvoiceBo> IeJesuanPoinvoiceBos) {
        List<IeJesuanPoinvoice> IeJesuanPoinvoices = BeanUtil.copyToList(IeJesuanPoinvoiceBos, IeJesuanPoinvoice.class);
        return baseMapper.insertBatch(IeJesuanPoinvoices);
//        return baseMapper.saveBatchCom(IeJesuanPoinvoices);
    }

    @Override
    public void deleteWithValidBySId(Long sid) {

        QueryWrapper<IeJesuanPoinvoice> qw = new QueryWrapper<>();
        qw.eq("SID",sid);
        baseMapper.delete(qw);
    }
}
