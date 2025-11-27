package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.DecMatchS;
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
 * 报关单匹配视图对象 dec_match_s
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DecMatchS.class)
public class DecMatchSVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("flag")
    private Long flag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("seq_no")
    private String seqNo;

    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号")
    @JsonProperty("entry_id")
    private String entryId;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("invno")
    private String invno;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("item")
    private String item;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("itemname")
    private String itemname;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("itemtype")
    private String itemtype;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("itemobj")
    private String itemobj;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("itemvalue_1")
    private String itemvalue1;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("itemvalue_2")
    private String itemvalue2;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("itemvalue_3")
    private String itemvalue3;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("matchflag")
    private Long matchflag;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("flag3")
    private Long flag3;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("sortorder")
    private Long sortorder;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("process")
    private String process;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("processid")
    private String processid;

    /**
     *  
     */
    @ExcelProperty(value = " ")
    @JsonProperty("processdate")
    private Date processdate;


}
