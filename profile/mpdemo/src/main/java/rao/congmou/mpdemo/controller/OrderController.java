package rao.congmou.mpdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.mpdemo.entity.Order;
import rao.congmou.mpdemo.mapper.OrderMapper;

import java.util.List;

@RestController
public class OrderController {

    @Autowired
    private OrderMapper orderMapper;

    @GetMapping("/order")
    public List<Order> query() {
        List<Order> list = orderMapper.selectAll();
        return list;
    }

    @GetMapping("/order/findAll")
    public List<Order> findAll() {
        return orderMapper.selectAllOrdersAndUser();
    }
}
