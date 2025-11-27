package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.vo.PubDatasharegrpVo;
import org.dromara.system.domain.bo.PubDatasharegrpBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.PubDatasharegrpmVo;

import java.util.Collection;
import java.util.List;

/**
 * 共享组Service接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
public interface IPubDatasharegrpService {

    /**
     * 查询共享组
     *
     * @param sharegrpid 主键
     * @return 共享组
     */
    PubDatasharegrpVo queryById(Long sharegrpid);

    /**
     * 分页查询共享组列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 共享组分页列表
     */
    TableDataInfo<PubDatasharegrpVo> queryPageList(PubDatasharegrpBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的共享组列表
     *
     * @param bo 查询条件
     * @return 共享组列表
     */
    List<PubDatasharegrpVo> queryList(PubDatasharegrpBo bo);

    /**
     * 新增共享组
     *
     * @param bo 共享组
     * @return 是否新增成功
     */
    Boolean insertByBo(PubDatasharegrpBo bo);

    /**
     * 修改共享组
     *
     * @param bo 共享组
     * @return 是否修改成功
     */
    Boolean updateByBo(PubDatasharegrpBo bo);

    /**
     * 校验并批量删除共享组信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubDatasharegrpBo> PubDatasharegrpBos);

    TableDataInfo<PubDatasharegrpVo> listForgxzu(PubDatasharegrpBo bo, PageQuery pageQuery);

    TableDataInfo<PubDatasharegrpVo> grouplistForemp(VEmp vemp, PageQuery pageQuery);

    PubDatasharegrpBo add(JSONObject param);

    PubDatasharegrpBo edit(JSONObject params);

    TableDataInfo<PubDatasharegrpmVo> getListByDeptId(PubDatasharegrpVo deptid);

    void addGrpToEmp(JSONObject params);


    void editGrpForEmp(JSONObject params);
}
