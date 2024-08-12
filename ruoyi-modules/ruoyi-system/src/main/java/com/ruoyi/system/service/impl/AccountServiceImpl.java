package com.ruoyi.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.core.utils.bean.BeanUtils;
import com.ruoyi.system.domain.Account;
import com.ruoyi.system.mapper.AccountMapper;
import com.ruoyi.system.mapper.AccountPoMapper;
import com.ruoyi.system.po.AccountPo;
import com.ruoyi.system.service.AccountService;
import io.seata.core.context.RootContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    private static final Logger log = LoggerFactory.getLogger(AccountServiceImpl.class);

    @Resource
    private AccountMapper accountMapper;

    @Resource
    private AccountPoMapper accountPoMapper;

    /**
     * 事务传播特性设置为 REQUIRES_NEW 开启新的事务 重要！！！！一定要使用REQUIRES_NEW
     */
    @DS("account")
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void reduceBalance(Long userId, Double price) {
        log.info("=============ACCOUNT START=================");
        log.info("当前 XID: {}", RootContext.getXID());

        Account account = accountMapper.selectById(userId);
        Double balance = account.getBalance();
        log.info("下单用户{}余额为 {},商品总价为{}", userId, balance, price);

        if (balance < price) {
            log.warn("用户 {} 余额不足，当前余额:{}", userId, balance);
            throw new RuntimeException("余额不足");
        }
        log.info("开始扣减用户 {} 余额", userId);
        double currentBalance = account.getBalance() - price;
        account.setBalance(currentBalance);
        accountMapper.updateById(account);
        log.info("扣减用户 {} 余额成功,扣减后用户账户余额为{}", userId, currentBalance);
        log.info("=============ACCOUNT END=================");
    }

    @DS("account")
    @Override
    public List<Account> list(Account account) {
        QueryWrapper<AccountPo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountPo::getId, account.getId());
        List<AccountPo> accountPos = accountPoMapper.selectList(queryWrapper);
        List<Account> list = new ArrayList<>();
        for (AccountPo accountPo : accountPos) {
            Account account1 = new Account();
            BeanUtils.copyProperties(accountPo,account1);
            list.add(account1);
        }
        return list;
    }

    @DS("account") // 每一层都需要使用多数据源注解切换所选择的数据库
    @Override
    public Account selectConfigById(Long id) {
        return accountMapper.selectByFindId(id);
    }

    @DS("account") // 每一层都需要使用多数据源注解切换所选择的数据库
    @Override
    public String update(Account account) {
        accountMapper.updateById(account);
        return "-";
    }

}