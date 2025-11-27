package org.dromara.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 结算单中的发票往来账
 */
@Data
public class jsFpwlzVo implements Serializable {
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

    @JsonProperty("zynote")
    private String zynote;

    @JsonProperty("jlyeamount")
    private String jlyeamount;

    @JsonProperty("flag")
    private String flag;

}
