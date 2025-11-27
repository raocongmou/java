package org.dromara.system.service;

import org.dromara.system.domain.SysCusHsCode;
import org.dromara.system.domain.vo.SysCusHsCodeVo;
import org.dromara.system.domain.bo.SysCusHsCodeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 海关编码Service接口
 *
 * @author Xsx
 * @date 2025-01-10
 */
public interface ISysCusHsCodeService {

    /**
     * 查询海关编码
     *
     * @param hscode 主键
     * @return 海关编码
     */
    SysCusHsCodeVo queryById(String hscode);

    /**
     * 分页查询海关编码列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关编码分页列表
     */
    TableDataInfo<SysCusHsCodeVo> queryPageList(SysCusHsCodeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的海关编码列表
     *
     * @param bo 查询条件
     * @return 海关编码列表
     */
    List<SysCusHsCodeVo> queryList(SysCusHsCodeBo bo);

    /**
     * 新增海关编码
     *
     * @param bo 海关编码
     * @return 是否新增成功
     */
    Boolean insertByBo(SysCusHsCodeBo bo);

    /**
     * 修改海关编码
     *
     * @param bo 海关编码
     * @return 是否修改成功
     */
    Boolean updateByBo(SysCusHsCodeBo bo);

    /**
     * 校验并批量删除海关编码信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
