package com.ruoyi.system.po;

import lombok.Data;

import java.util.Date;
@Data
public class AccountPo {
    private Long id;
    /**
     * 余额
     */
    private Double balance;

    private Date lastUpdateTime;
}
