package com.ruoyi.system.Dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ReduceBalanceRequest implements Serializable {
    private Long userId;

    private Integer price;
}
