package org.dromara.system.domain.form;

import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.util.List;

public class ErpDiCheckingDecInvDto {
    private TableDataInfo<ErpDiCheckingInvDto> invList;
    private TableDataInfo<ErpDiCheckingDecDto> decList;

    public ErpDiCheckingDecInvDto() {
    }

    @Override
    public String toString() {
        return "ErpDiCheckingDecInvDto{" +
            "invList=" + invList +
            ", decList=" + decList +
            '}';
    }

    public TableDataInfo<ErpDiCheckingInvDto> getInvList() {
        return invList;
    }

    public void setInvList(TableDataInfo<ErpDiCheckingInvDto> invList) {
        this.invList = invList;
    }

    public TableDataInfo<ErpDiCheckingDecDto> getDecList() {
        return decList;
    }

    public void setDecList(TableDataInfo<ErpDiCheckingDecDto> decList) {
        this.decList = decList;
    }
}
