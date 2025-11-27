package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeBanks;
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
 * 多账户视图对象 ie_Banks
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeBanks.class)
public class IeBanksVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("bandNo")
    private Long BandNo;

    /**
     * 开户行账号
     */
    @ExcelProperty(value = "开户行账号")
    @JsonProperty("accountNo")
    private String AccountNo;

    /**
     * 开户行名称
     */
    @ExcelProperty(value = "开户行名称")
    @JsonProperty("bankName")
    private String BankName;

    /**
     * 联行号
     */
    @ExcelProperty(value = "联行号")
    @JsonProperty("banknum")
    private String banknum;

    /**
     * 所属银行
     */
    @ExcelProperty(value = "所属银行")
    @JsonProperty("ownbank")
    private String ownbank;


}
