package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeVPurchaseOrderS;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.excelvo.IeInvoicesExcelVo;
import org.dromara.system.domain.vo.IePurchaseordersVo;
import org.dromara.system.domain.vo.IeVPurchaseOrderSVO;

import java.util.List;

@Mapper
public interface IeVPurchaseOrderSMapper extends BaseMapperPlus<IeVPurchaseOrderS, IeVPurchaseOrderSVO> {
    @Select({
        "<script>",
        "select ${fields} from ie_v_PurchaseOrderS",
        "left join IE_PurchaseOrderS on ie_v_PurchaseOrderS.PONo = IE_PurchaseOrderS.PONo",
        "<where>",
        "<if test=\"ew.sqlSegment != null and ew.sqlSegment != ''\">",
        "and ${ew.sqlSegment}",
        "</if>",
        "<if test=\"whereOr != null and whereOr != ''\">",
        "and ${whereOr}",
        "</if>",
        "</where>",
        "</script>",
    })
    List<IeVPurchaseOrderSVO> getExportList(@Param("fields") String fields, @Param("whereOr") String whereOr, @Param(Constants.WRAPPER) Wrapper<IeVPurchaseOrderS> queryWrapper);

}
