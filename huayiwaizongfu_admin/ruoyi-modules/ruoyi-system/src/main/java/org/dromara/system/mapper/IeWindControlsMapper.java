package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeVendors;
import org.dromara.system.domain.IeWindControls;
import org.dromara.system.domain.vo.IeWindControlsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 风控单Mapper接口
 *
 * @author skype
 * @date 2025-03-12
 */
@Mapper
public interface IeWindControlsMapper extends BaseMapperPlus<IeWindControls, IeWindControlsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeWindControlss
     * @return
    */
    boolean saveBatchCom(List<IeWindControls> IeWindControlss);

    int insert(IeWindControls IeWindControls);


    Page<IeWindControlsVo> queryPageList(@Param("page") Page<Object> build, @Param(Constants.WRAPPER) LambdaQueryWrapper<IeWindControls> lqw);


    IeWindControlsVo queryVoById(Long docid);

    int selectWindControlsByInvoiceNo(String invoiceNo);

    String selectWindControlsByVendorname(String vendorname);
}
