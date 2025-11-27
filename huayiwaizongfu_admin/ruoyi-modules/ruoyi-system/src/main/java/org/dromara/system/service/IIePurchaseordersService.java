package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IePurchaseorders;
import org.dromara.system.domain.excelvo.IePurchaseordersExcelVo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IePurchaseordersVo;
import org.dromara.system.domain.bo.IePurchaseordersBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.IeVPurchaseOrderSVO;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内采购合同Service接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
public interface IIePurchaseordersService {

    /**
     * 查询国内采购合同
     *
     * @param PONo 主键
     * @return 国内采购合同
     */
    IePurchaseordersVo queryById(String PONo);

    IePurchaseordersVo queryConTractById(String PONo);

    IeVPurchaseOrderSVO queryVOById(String PONo);

    /**
     * 分页查询国内采购合同列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同分页列表
     */
    TableDataInfo<IePurchaseordersVo> queryPageList(IePurchaseordersBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内采购合同列表
     *
     * @param bo 查询条件
     * @return 国内采购合同列表
     */
    List<IePurchaseordersVo> queryList(IePurchaseordersBo bo);

    /**
     * 导出的国内采购合同列表
     *
     * @param bo 查询条件
     * @return 国内采购合同列表
     */
    List<IePurchaseordersExcelVo> exportList(IePurchaseordersBo bo);
    /**
     * 新增国内采购合同
     *
     * @param bo 国内采购合同
     * @return 是否新增成功
     */
    Boolean insertByBo(IePurchaseordersBo bo);


    /**
     * 新增国内采购合同
     *
     * @param param 国内采购合同
     * @return 是否新增成功
     */
    IePurchaseordersVo insertEntirety(JSONObject param);

    /**
     * 修改国内采购合同
     *
     * @param bo 国内采购合同
     * @return 是否修改成功
     */
    Boolean updateByBo(IePurchaseordersBo bo);

    /**
     * 修改国内采购合同-整单修改
     *
     * @param param 国内采购合同
     * @return 是否修改成功
     */
    IePurchaseordersVo updateEntirety(JSONObject param);

    /**
     * 校验并批量删除国内采购合同信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds( String[] ids, Boolean isValid);
    boolean insertBatch(List<IePurchaseordersBo> IePurchaseordersBos);


    /**
     *商品开票金额计算
     * @param iePurchaseorders  主表内容
    */
    void goodsInvoiceAmount(IePurchaseordersBo iePurchaseorders);

    /**
     * 提交审批
     *
     * @param spf     spFileaudit
     * @param userId 是否进行有效性校验
     */
    boolean auditapply(spFileaudit spf, Long userId);
    /**
     * 撤销审批
     *
     * @param spf     spFileaudit
     * @param userId 用户id
     */
    boolean auditcancel(spFileaudit spf, Long userId);

    boolean checkUser(Map<String, String> map);
}
