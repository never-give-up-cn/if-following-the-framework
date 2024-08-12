package com.ruoyi.system.controller;

import com.ruoyi.common.core.web.controller.BaseController;
import com.ruoyi.common.core.web.domain.AjaxResult;
import com.ruoyi.common.core.web.page.TableDataInfo;
import com.ruoyi.common.security.utils.SecurityUtils;
import com.ruoyi.system.domain.Account;
import com.ruoyi.system.service.AccountService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ruoyi.common.core.utils.PageUtils.startPage;

@RestController
@RequestMapping("/account")
public class UserAccountController extends BaseController {
    private static final Logger log = LoggerFactory.getLogger(UserAccountController.class);

    @Autowired
    private AccountService accountService;

    @GetMapping("/list")
    @ApiOperation("用户余额")
    public TableDataInfo list(Account account) {
        account.setUserId(SecurityUtils.getUserId());
        startPage();
        List<Account> list = accountService.list(account);
        return getDataTable(list);
    }

    @GetMapping("getinfo/{id}")
    @ApiOperation("详情")
    public AjaxResult getInfo(@PathVariable Long id)
    {
        return success(accountService.selectConfigById(id));
    }

    @PutMapping("/update")
    @ApiOperation("修改")
    public AjaxResult update(@Validated @RequestBody Account account){
        return success(accountService.update(account));
    }


}
