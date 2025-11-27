package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.bo.PubDatasharegrpBo;
import org.dromara.system.domain.vo.PubDatasharegrpmVo;
import org.dromara.system.domain.bo.PubDatasharegrpmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 共享组明细Service接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
public interface IPubDatasharegrpmService {

    /**
     * 查询共享组明细
     *
     * @param sharegrpid 主键
     * @return 共享组明细
     */
    PubDatasharegrpmVo queryById(Long sharegrpid);

    /**
     * 分页查询共享组明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 共享组明细分页列表
     */
    TableDataInfo<PubDatasharegrpmVo> queryPageList(PubDatasharegrpmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的共享组明细列表
     *
     * @param bo 查询条件
     * @return 共享组明细列表
     */
    List<PubDatasharegrpmVo> queryList(PubDatasharegrpmBo bo);

    /**
     * 新增共享组明细
     *
     * @param bo 共享组明细
     * @return 是否新增成功
     */
    Boolean insertByBo(PubDatasharegrpmBo bo);

    /**
     * 修改共享组明细
     *
     * @param bo 共享组明细
     * @return 是否修改成功
     */
    Boolean updateByBo(PubDatasharegrpmBo bo);

    /**
     * 校验并批量删除共享组明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubDatasharegrpmBo> PubDatasharegrpmBos);

    TableDataInfo<PubDatasharegrpmVo> emplistForgxzu(PubDatasharegrpBo bo, PageQuery pageQuery);


    void edit(JSONObject params, PubDatasharegrpBo pubDatasharegrpBo);


    void removeBatch(JSONObject params);

    void addBatch(JSONObject params, PubDatasharegrpBo pubDatasharegrpBo);

}
