package com.ruoyi.system.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
@Data
@TableName("account")
public class AccountPo {
    private Long id;
    /**
     * 余额
     */
    private Double balance;

    private Date lastUpdateTime;

}
