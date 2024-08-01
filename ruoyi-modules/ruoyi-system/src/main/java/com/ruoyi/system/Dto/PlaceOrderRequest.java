package com.ruoyi.system.Dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class PlaceOrderRequest implements Serializable {
    private Long userId;

    private Long productId;

    private Integer amount;

    public PlaceOrderRequest() {
        // 默认构造函数
    }

    public PlaceOrderRequest(Long userId, Long productId, Integer amount)
    {
        this.userId = userId;
        this.productId = productId;
        this.amount = amount;
    }
}
