package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.system.domain.Account;
import com.ruoyi.system.po.AccountPo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AccountMapper extends BaseMapper<AccountPo> {
    public Account selectById(Long userId);

    public void updateById(Account account);

    /**
     * 获取余额列表
     * @param account
     * @return
     */

    List<Account> selectList(Account account);

    Account selectByFindId(Long id);
}
