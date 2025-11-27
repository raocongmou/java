package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.FumianqingdanBo;
import org.dromara.system.domain.vo.FumianqingdanVo;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

/**
 * 负面清单Service接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
public interface IFumianqingdanService {

    /**
     * 查询负面清单
     *
     * @param id 主键
     * @return 负面清单
     */
    FumianqingdanVo queryById(Long id);

    /**
     * 分页查询负面清单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 负面清单分页列表
     */
    TableDataInfo<FumianqingdanVo> queryPageList(FumianqingdanBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的负面清单列表
     *
     * @param bo 查询条件
     * @return 负面清单列表
     */
    List<FumianqingdanVo> queryList(FumianqingdanBo bo);

    /**
     * 新增负面清单
     *
     * @param bo 负面清单
     * @return 是否新增成功
     */
    Boolean insertByBo(FumianqingdanBo bo);

    /**
     * 修改负面清单
     *
     * @param bo 负面清单
     * @return 是否修改成功
     */
    Boolean updateByBo(FumianqingdanBo bo);

    /**
     * 校验并批量删除负面清单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<FumianqingdanBo> FumianqingdanBos);

    void importData(MultipartFile file) throws IOException;
}
