package org.dromara.system.domain.condition;

import org.dromara.common.mybatis.core.page.PageQuery;

public class BaseValueCondition extends PageQuery {
    private Long userId;
    private String value;
    private String sqlStr;

    public BaseValueCondition() {
    }

    @Override
    public String toString() {
        return "BaseValueCondition{" +
            "value='" + value + '\'' +
            '}';
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getSqlStr() {
        return sqlStr;
    }

    public void setSqlStr(String sqlStr) {
        this.sqlStr = sqlStr;
    }
}
