package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IePoproductm;
import org.dromara.system.domain.bo.IePoproductmBo;
import org.dromara.system.domain.vo.IePoproductmVo;
import org.dromara.system.mapper.IePoproductmMapper;
import org.dromara.system.service.IIePoproductmService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内采购合同-商品清单Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-16
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IePoproductmServiceImpl extends ServiceImpl<IePoproductmMapper, IePoproductm> implements IIePoproductmService {

    private final IePoproductmMapper baseMapper;

    /**
     * 查询国内采购合同-商品清单
     *
     * @param POProductID 主键
     * @return 国内采购合同-商品清单
     */
    @Override
    public IePoproductmVo queryById(Long POProductID){
        return baseMapper.selectVoById(POProductID);
    }

    /**
     * 分页查询国内采购合同-商品清单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同-商品清单分页列表
     */
    @Override
    public TableDataInfo<IePoproductmVo> queryPageList(IePoproductmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePoproductm> lqw = buildQueryWrapper(bo);
        Page<IePoproductmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IePoproductmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内采购合同-商品清单列表
     *
     * @param bo 查询条件
     * @return 国内采购合同-商品清单列表
     */
    @Override
    public List<IePoproductmVo> queryList(IePoproductmBo bo) {
        LambdaQueryWrapper<IePoproductm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IePoproductm> buildQueryWrapper(IePoproductmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePoproductm> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPONo()), IePoproductm::getPONo, bo.getPONo());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtNo1()), IePoproductm::getPdtNo1, bo.getPdtNo1());
        lqw.like(StringUtils.isNotBlank(bo.getProdName()), IePoproductm::getProdName, bo.getProdName());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecification()), IePoproductm::getSpecification, bo.getSpecification());
        lqw.eq(StringUtils.isNotBlank(bo.getUOM()), IePoproductm::getUOM, bo.getUOM());
        lqw.eq(bo.getUnitSTDCost() != null, IePoproductm::getUnitSTDCost, bo.getUnitSTDCost());
        lqw.eq(StringUtils.isNotBlank(bo.getUOM1()), IePoproductm::getUOM1, bo.getUOM1());
        lqw.eq(bo.getQuantity() != null, IePoproductm::getQuantity, bo.getQuantity());
        lqw.eq(bo.getSubSumValue() != null, IePoproductm::getSubSumValue, bo.getSubSumValue());
        lqw.eq(bo.getVprodId() != null, IePoproductm::getVprodId, bo.getVprodId());
        lqw.eq(bo.getDTRA() != null, IePoproductm::getDTRA, bo.getDTRA());
        lqw.eq(bo.getATR() != null, IePoproductm::getATR, bo.getATR());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNo1()), IePoproductm::getRefNo1, bo.getRefNo1());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNo2()), IePoproductm::getRefNo2, bo.getRefNo2());
        lqw.eq(StringUtils.isNotBlank(bo.getContractNo()), IePoproductm::getContractNo, bo.getContractNo());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderNo()), IePoproductm::getOrderNo, bo.getOrderNo());
        lqw.eq(bo.getBgybamount() != null, IePoproductm::getBgybamount, bo.getBgybamount());
        lqw.eq(bo.getBgusdamount() != null, IePoproductm::getBgusdamount, bo.getBgusdamount());
        lqw.eq(bo.getJsrate() != null, IePoproductm::getJsrate, bo.getJsrate());
        return lqw;
    }

    /**
     * 新增国内采购合同-商品清单
     *
     * @param bo 国内采购合同-商品清单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePoproductmBo bo) {
        IePoproductm add = MapstructUtils.convert(bo, IePoproductm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPOProductID(add.getPOProductID());
        }
        return flag;
    }

    /**
     * 修改国内采购合同-商品清单
     *
     * @param bo 国内采购合同-商品清单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePoproductmBo bo) {
        IePoproductm update = MapstructUtils.convert(bo, IePoproductm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePoproductm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内采购合同-商品清单信息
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
     * @param IePoproductmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IePoproductmBo> IePoproductmBos) {
        List<IePoproductm> IePoproductms = BeanUtil.copyToList(IePoproductmBos, IePoproductm.class);
        return baseMapper.saveBatchCom(IePoproductms);
    }
}
