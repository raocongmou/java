package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.FaFacrmCustomerBo;
import org.dromara.system.domain.bo.TransferBo;
import org.dromara.system.domain.vo.FaFacrmCustomerImportVo;
import org.dromara.system.domain.vo.FaFacrmCustomerVo;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

/**
 * 客户Service接口
 *
 * @author LionLi
 * @date 2025-08-01
 */
public interface IFaFacrmCustomerService {

    /**
     * 查询客户
     *
     * @param id 主键
     * @return 客户
     */
    FaFacrmCustomerVo queryById(Long id);

    /**
     * 分页查询客户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户分页列表
     */
    TableDataInfo<FaFacrmCustomerVo> queryPageList(FaFacrmCustomerBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的客户列表
     *
     * @param bo 查询条件
     * @return 客户列表
     */
    List<FaFacrmCustomerImportVo> queryList(FaFacrmCustomerBo bo);

    /**
     * 新增客户
     *
     * @param bo 客户
     * @return 是否新增成功
     */
    Boolean insertByBo(FaFacrmCustomerBo bo);

    /**
     * 修改客户
     *
     * @param bo 客户
     * @return 是否修改成功
     */
    void updateByBo(FaFacrmCustomerBo bo);

    /**
     * 校验并批量删除客户信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    void importData(MultipartFile file, List<Long> createUserIdList, String flag) throws IOException;

    boolean draw(List<Long> ids);

    boolean transfer(TransferBo bo);

    boolean highSeas(List<Long> ids);

    boolean conversion(List<Long> ids);

    FaFacrmCustomerVo queryByUserid(Long userid);
}
