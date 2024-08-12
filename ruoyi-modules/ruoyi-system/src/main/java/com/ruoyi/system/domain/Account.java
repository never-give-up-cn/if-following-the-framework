package com.ruoyi.system.domain;

import com.ruoyi.common.core.web.domain.BaseEntity;
import lombok.Data;

import java.util.Date;

@Data
public class Account extends BaseEntity {
    private Long id;
    /**
     * 余额
     */
    private Double balance;

    private Date lastUpdateTime;

    private Long userId;


}
