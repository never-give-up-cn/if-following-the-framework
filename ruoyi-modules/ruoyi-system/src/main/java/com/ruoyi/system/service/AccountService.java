package com.ruoyi.system.service;

import com.ruoyi.system.domain.Account;

import java.util.List;

public interface AccountService {
    /**
     * 账户扣减
     * @param userId 用户 ID
     * @param price 扣减金额
     */
    void reduceBalance(Long userId, Double price);

    /**
     * 用户余额列表
     * @param account
     * @return
     */
    List<Account> list(Account account);

    /**
     * 获取详情
     * @param id
     * @return
     */
    Account selectConfigById(Long id);

    String update(Account account);
}
