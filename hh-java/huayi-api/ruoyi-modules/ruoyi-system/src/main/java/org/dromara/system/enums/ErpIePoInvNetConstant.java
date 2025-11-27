package org.dromara.system.enums;

import java.util.HashSet;
import java.util.Set;

/**
 * 进项发票的常量
 */
public class ErpIePoInvNetConstant {
    private static Set<String> poErpInvType = new HashSet<String>();
    private static Set<String> poErpInvClass = new HashSet<String>();

    static {
        poErpInvType.add("成本票");
        poErpInvType.add("库存票");
        poErpInvClass.add("费用");
        poErpInvClass.add("货物");
    }

    public static Set<String> getPoErpInvType() {
        return poErpInvType;
    }

    public static Set<String> getPoErpInvClass() {
        return poErpInvClass;
    }
}
