package com.ruoyi.system.service;

import com.ruoyi.system.Dto.PlaceOrderRequest;

public interface OrderService {
    /**
     * 下单
     *
     * @param placeOrderRequest 订单请求参数
     */
    void placeOrder(PlaceOrderRequest placeOrderRequest);
}
