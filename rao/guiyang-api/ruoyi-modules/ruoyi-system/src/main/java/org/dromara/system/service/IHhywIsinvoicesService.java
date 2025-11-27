package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywIsinvoices;
import org.dromara.system.domain.bo.HhywImpinvSettlesBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywImpinvSettlesVo;
import org.dromara.system.domain.vo.HhywIsinvoicesVo;
import org.dromara.system.domain.bo.HhywIsinvoicesBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内销售开票商品表Service接口
 *
 * @author Xsx
 * @date 2025-09-30
 */
public interface IHhywIsinvoicesService {

    /**
     * 查询国内销售开票商品表
     *
     * @param docentry 主键
     * @return 国内销售开票商品表
     */
    HhywIsinvoicesVo queryById(Long docentry);

    /**
     * 分页查询国内销售开票商品表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内销售开票商品表分页列表
     */
    TableDataInfo<HhywIsinvoicesVo> queryPageList(HhywIsinvoicesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内销售开票商品表列表
     *
     * @param bo 查询条件
     * @return 国内销售开票商品表列表
     */
    List<HhywIsinvoicesVo> queryList(HhywIsinvoicesBo bo);

    /**
     * 新增国内销售开票商品表
     *
     * @param param 国内销售开票商品表
     * @return 是否新增成功
     */
    HhywIsinvoicesVo insertByBo(JSONObject param);

    /**
     * 修改国内销售开票商品表
     *
     * @param param 国内销售开票商品表
     * @return 是否修改成功
     */
    HhywIsinvoicesVo updateByBo(JSONObject param);

    /**
     * 校验并批量删除国内销售开票商品表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean insertBatch(List<HhywIsinvoicesBo> HhywIsinvoicesBos);

    TableDataInfo<HhywIsinvoicesVo> getSettlesList(int userid, HhywIsinvoicesBo bo, PageQuery pageQuery);

    void AuditPassHandle(spFileaudit spf);

    boolean checkUser(Map<String, String> map);
}
