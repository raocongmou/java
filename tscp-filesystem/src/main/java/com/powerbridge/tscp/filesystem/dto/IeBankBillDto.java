package com.powerbridge.tscp.filesystem.dto;

import com.powerbridge.tscp.filesystem.entity.IeBank;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class IeBankBillDto extends IeBank implements Serializable{

    private static final long serialVersionUID = -8952423673259025779L;

    private Integer pkid; // 主键
    private Integer oid; //
    //

    @Override
    public Integer getPkid() {
        return pkid;
    }

    @Override
    public void setPkid(Integer pkid) {
        this.pkid = pkid;
    }

    public Integer getOid() {
        return oid;
    }

    public void setOid(Integer oid) {
        this.oid = oid;
    }
}


