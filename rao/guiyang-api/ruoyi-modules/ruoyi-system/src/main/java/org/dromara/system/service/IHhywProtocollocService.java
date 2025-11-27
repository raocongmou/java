package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywProtocollocVo;
import org.dromara.system.domain.bo.HhywProtocollocBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 协议相关信息存储Service接口
 *
 * @author Xsx
 * @date 2025-08-14
 */
public interface IHhywProtocollocService {

    /**
     * 查询协议相关信息存储
     *
     * @param pkid 主键
     * @return 协议相关信息存储
     */
    HhywProtocollocVo queryById(Long pkid);

    /**
     * 分页查询协议相关信息存储列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 协议相关信息存储分页列表
     */
    TableDataInfo<HhywProtocollocVo> queryPageList(HhywProtocollocBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的协议相关信息存储列表
     *
     * @param bo 查询条件
     * @return 协议相关信息存储列表
     */
    List<HhywProtocollocVo> queryList(HhywProtocollocBo bo);

    /**
     * 新增协议相关信息存储
     *
     * @param bo 协议相关信息存储
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywProtocollocBo bo);

    /**
     * 修改协议相关信息存储
     *
     * @param bo 协议相关信息存储
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywProtocollocBo bo);

    /**
     * 校验并批量删除协议相关信息存储信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywProtocollocBo> HhywProtocollocBos);

    HhywProtocollocBo add(JSONObject param, boolean b);

    int edit(JSONObject param);

    boolean auditapply(spFileaudit spf, Long userId);

    boolean auditcancel(spFileaudit spf, Long userId);

    HhywProtocollocVo selectDetail(Long pkid);

    Boolean remove(Long[] pkids, Long userId);

    String getCoNameJc(Long employeeId);

    boolean checkUser(Map<String, String> map);
}
