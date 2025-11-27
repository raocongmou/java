package com.project.etp.hongye.config;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 14:04
 * @Description: TODO
 * @Version 1.0
 ***/
public class Order implements Serializable {
    private static final long serialVersionUID = 6792343158458001499L;

    public static final String DIRECTION_ASC = "asc";

    public static final String DIRECTION_DESC = "desc";

    /**
     * 需要进行排序的字段
     */
    private String property;

    /**
     * 是否正序排列，默认 true
     */
    private boolean asc = true;

    public static Order asc(String property) {
        return by(property, true);
    }

    public static Order desc(String property) {
        return by(property, false);
    }

    public static List<Order> ascs(String... properties) {
        return Arrays.stream(properties).map(Order::asc).collect(Collectors.toList());
    }

    public static List<Order> descs(String... properties) {
        return Arrays.stream(properties).map(Order::desc).collect(Collectors.toList());
    }

    public static Order by(String property, boolean asc) {
        Order order = new Order();
        order.setProperty(property);
        order.setAsc(asc);
        return order;
    }

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public boolean isAsc() {
        return asc;
    }

    public void setAsc(boolean asc) {
        this.asc = asc;
    }

    /**
     * 获取升序降序字符串, {@value DIRECTION_ASC} 或者 {@value DIRECTION_DESC}
     *
     * @return asc/desc
     */
    public String direction() {
        return isAsc() ? DIRECTION_ASC : DIRECTION_DESC;
    }

    @Override
    public String toString() {
        return "{" +
                "property='" + property + '\'' +
                ", asc=" + asc +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Order)) {
            return false;
        }
        Order order = (Order) o;
        if (asc != order.asc) {
            return false;
        }
        return Objects.equals(property, order.property);
    }

    @Override
    public int hashCode() {
        int result = property != null ? property.hashCode() : 0;
        result = 31 * result + (asc ? 1 : 0);
        return result;
    }
}
