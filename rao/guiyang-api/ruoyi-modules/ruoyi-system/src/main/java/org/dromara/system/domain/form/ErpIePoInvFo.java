package org.dromara.system.domain.form;

import org.dromara.system.domain.IePoInvNet;
import org.dromara.system.domain.IePoInvmNet;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ErpIePoInvFo extends IePoInvNet {

    private String rzFlagName;
    private BigDecimal wsJe;
    private BigDecimal amountHx;
    private List<IePoInvmNet> items = new ArrayList<IePoInvmNet>();

    private List<ErpIePoInvm2Vo> items2 = new ArrayList<>();

    public ErpIePoInvFo() {
    }

    public BigDecimal getWsJe() {
        return wsJe;
    }

    public void setWsJe(BigDecimal wsJe) {
        this.wsJe = wsJe;
    }

    public List<IePoInvmNet> getItems() {
        return items;
    }

    public void setItems(List<IePoInvmNet> items) {
        this.items = items;
    }

    public List<ErpIePoInvm2Vo> getItems2() {
        return items2;
    }

    public void setItems2(List<ErpIePoInvm2Vo> items2) {
        this.items2 = items2;
    }

    public BigDecimal getAmountHx() {
        return amountHx;
    }

    public void setAmountHx(BigDecimal amountHx) {
        this.amountHx = amountHx;
    }

    public String getRzFlagName() {
        return rzFlagName;
    }

    public void setRzFlagName(String rzFlagName) {
        this.rzFlagName = rzFlagName;
    }
}
