package org.dromara.system.enums;

import org.dromara.common.core.utils.StringUtils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AuditStatusUtil {
    private final static Map<String, String> auditMap =
            new HashMap<>();

    private final static Set<String> canApplyAuditSet = new HashSet<>();
    private final static Set<String> canCancelAuditSet = new HashSet<>();
    private final static Set<String> canApplySapSet = new HashSet<>();

    static {
        canApplyAuditSet.add("D");
        canApplyAuditSet.add("N");
        canApplyAuditSet.add("UN");

        canCancelAuditSet.add("Y");
        canCancelAuditSet.add("Y1");
        canCancelAuditSet.add("S");
        canCancelAuditSet.add("UP");

        canApplySapSet.add("Y");
        canApplySapSet.add("Y1");
    }


    static {
        auditMap.put("D1", "审批后修改");
        auditMap.put("Y", "审批同意");
        auditMap.put("N", "审批不同意");
        auditMap.put("S", "申请审批");
        auditMap.put("SU", "申请撤销");
        auditMap.put("S1", "异常申请审批");
        auditMap.put("UN", "同意撤消");
        auditMap.put("UP", "上报");
        auditMap.put("D", "未申请审批");
        auditMap.put("Y1", "异常审批同意");
        auditMap.put("U1", "异常审批上报");
        auditMap.put("N1", "异常审批不同意");
        auditMap.put("UA", "异常同意撤消");
        auditMap.put("Y2", "同意");
    }

    public static String getAuditStatuName(String auditStatusCode) {
        return auditMap.getOrDefault(StringUtils.trimToEmpty(auditStatusCode), "未申请审批");
    }

    public static boolean canApplyAudit(String auditStatus) {
        return canApplyAuditSet.contains(StringUtils.trimToEmpty(auditStatus));
    }

    /**
     * 当前单据是否可以删除
     *
     * @param auditStatus
     * @return
     */
    public static boolean canDeleteOrder(String auditStatus) {
        return canApplyAuditSet.contains(StringUtils.trimToEmpty(auditStatus));
    }

    public static boolean canEditOrder(String auditStatus) {
        return canApplyAuditSet.contains(StringUtils.trimToEmpty(auditStatus));
    }

    public static boolean canCancelAudit(String auditStatus) {
        return canCancelAuditSet.contains(StringUtils.trimToEmpty(auditStatus));
    }

    public static boolean canApplySap(String auditStatu) {
        return canApplySapSet.contains(StringUtils.trimToEmpty(auditStatu));
    }
}
