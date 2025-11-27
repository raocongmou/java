package org.dromara.resource.service;


import org.dromara.resource.domain.bo.FileDetailBo;
import org.dromara.resource.domain.vo.FileDetailVo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 文件记录Service接口
 *
 * @author Xsx
 * @date 2025-07-07
 */
public interface IFileDetailService {

    /**
     * 查询文件记录
     *
     * @param id 主键
     * @return 文件记录
     */
    FileDetailVo queryById(String id);

    /**
     * 分页查询文件记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 文件记录分页列表
     */
    TableDataInfo<FileDetailVo> queryPageList(FileDetailBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的文件记录列表
     *
     * @param bo 查询条件
     * @return 文件记录列表
     */
    List<FileDetailVo> queryList(FileDetailBo bo);

    /**
     * 新增文件记录
     *
     * @param bo 文件记录
     * @return 是否新增成功
     */
    Boolean insertByBo(FileDetailBo bo);

    /**
     * 修改文件记录
     *
     * @param bo 文件记录
     * @return 是否修改成功
     */
    Boolean updateByBo(FileDetailBo bo);

    /**
     * 校验并批量删除文件记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<FileDetailBo> FileDetailBos);
}
