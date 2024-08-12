package com.ruoyi.system.service;

import com.ruoyi.system.domain.Account;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface AccountService {
    /**
     * 账户扣减
     *
     * @param userId 用户 ID
     * @param price  扣减金额
     */
    void reduceBalance(Long userId, Double price);

    /**
     * 用户余额列表
     *
     * @param account
     * @return
     */
    List<Account> list(Account account);


}
