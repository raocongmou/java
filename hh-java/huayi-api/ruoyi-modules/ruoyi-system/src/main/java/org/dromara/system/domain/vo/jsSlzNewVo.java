package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 结算单中的新往来账对象
 */
@Data
public class jsSlzNewVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("tjid")
    private Integer tjid;

    @JsonProperty("employeeid")
    private Integer employeeid;

    @JsonProperty("wldate")
    private String wldate;

    @JsonProperty("wlconame")
    private String wlconame;

    @JsonProperty("wlno")
    private String wlno;

    @JsonProperty("wlname")
    private String wlname;

    @JsonProperty("srcurrencycode")
    private String srcurrencycode;

    @JsonProperty("sramount")
    private String sramount;

    @JsonProperty("srexchangerate")
    private String srexchangerate;

    @JsonProperty("sramountrmb")
    private String sramountrmb;

    @JsonProperty("zccurrencycode")
    private String zccurrencycode;

    @JsonProperty("zcamount")
    private String zcamount;

    @JsonProperty("zcexchangerate")
    private String zcexchangerate;

    @JsonProperty("zcamountrmb")
    private String zcamountrmb;

    @JsonProperty("yeamount")
    private String yeamount;

    @JsonProperty("lryeamount")
    private String lryeamount;

    @JsonProperty("note")
    private String note;

    @JsonProperty("ftnote")
    private String ftnote;

    @JsonProperty("invoiceno")
    private String invoiceno;

    @JsonProperty("xgid")
    private Integer xgid;

    @JsonProperty("jlyeamount")
    private String jlyeamount;

    @JsonProperty("yfpshamount")
    private String yfpshamount;

    @JsonProperty("wfpshamount")
    private String wfpshamount;

    @JsonProperty("yfphkamount")
    private String yfphkamount;

    @JsonProperty("wfphkamount")
    private String wfphkamount;

    @JsonProperty("iscs")
    private String iscs;

    @JsonProperty("yfpshamountyb")
    private String yfpshamountyb;

    @JsonProperty("wfpshamountyb")
    private String wfpshamountyb;

    @JsonProperty("sortdate")
    private String sortdate;

    @JsonProperty("paytype")
    private String paytype;

    @JsonProperty("countryname")
    private String countryname;



}
