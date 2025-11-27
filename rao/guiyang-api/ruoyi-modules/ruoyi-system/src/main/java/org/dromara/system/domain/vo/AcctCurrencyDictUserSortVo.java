package org.dromara.system.domain.vo;

import org.dromara.system.domain.AcctCurrencyDictUserSort;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 用户货币字典设置视图对象 acct_currency_dict_user_sort
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AcctCurrencyDictUserSort.class)
public class AcctCurrencyDictUserSortVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    //@JsonProperty("id")
    private Long id;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    //@JsonProperty("user_id")
    private Long userId;

    /**
     * 货币编码
     */
    @ExcelProperty(value = "货币编码")
    //@JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    //@JsonProperty("sort_order")
    private Long sortOrder;


}
