package com.ruoyi.system.Dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ReduceStockRequest implements Serializable {
    private Long productId;

    private Integer amount;
}
