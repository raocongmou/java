package rao.congmou.mpdemo.entity;

import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;

@TableName("`order`")
public class Order {
    private int id;
    private int uid;
    private BigDecimal total;
    private String orderTime;

    private User user;

    public Order() {
    }

    public Order(int id, int uid, BigDecimal total, String orderTime, User user) {
        this.id = id;
        this.uid = uid;
        this.total = total;
        this.orderTime = orderTime;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(String orderTime) {
        this.orderTime = orderTime;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", uid=" + uid +
                ", total=" + total +
                ", orderTime='" + orderTime + '\'' +
                ", user=" + user +
                '}';
    }
}
