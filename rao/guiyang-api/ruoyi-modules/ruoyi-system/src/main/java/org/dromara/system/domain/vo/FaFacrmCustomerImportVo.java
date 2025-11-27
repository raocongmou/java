package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
public class FaFacrmCustomerImportVo {

    @ExcelProperty("客户名称")
    private String name;

    @ColumnWidth(12)
    @ExcelProperty("电话")
    private String telephone;

    @ColumnWidth(12)
    @ExcelProperty("手机")
    private String mobile;

    @ExcelProperty("客户级别")
    private String levelName;

    @ExcelProperty("客户行业")
    private String industryName;

    @ExcelProperty("客户标签")
    private String tagsName;

    @ExcelProperty("客户来源")
    private String sourceName;

    @ExcelProperty("备注")
    private String remark;

    @ExcelProperty("详细地址")
    private String detailAddress;

    @ColumnWidth(12)
    @ExcelProperty("微信")
    private String weixin;

    @ColumnWidth(16)
    @ExcelProperty("QQ")
    private Long qq;

}
