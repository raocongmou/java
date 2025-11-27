package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@ExcelIgnoreUnannotated
public class BaobiaoJiesuanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Integer takeoverman;

    private String employeename;

    /**
     * 一月数量
     */
    private Integer month1;

    /**
     * 二月数量
     */
    private Integer month2;

    /**
     * 三月数量
     */
    private Integer month3;

    /**
     * 四月数量
     */
    private Integer month4;

    /**
     * 五月数量
     */
    private Integer month5;

    /**
     * 六月数量
     */
    private Integer month6;

    /**
     * 七月数量
     */
    private Integer month7;

    /**
     * 八月数量
     */
    private Integer month8;

    /**
     * 九月数量
     */
    private Integer month9;

    /**
     * 十月数量
     */
    private Integer month10;

    /**
     * 十一月数量
     */
    private Integer month11;

    /**
     * 十二月数量
     */
    private Integer month12;

    /**
     * 年度总数
     */
    private Integer total;


}
