package com.ruoyi.file.controller;

import com.ruoyi.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fileTest")
public class TestController {
    @GetMapping("/getMsg")
    public R test() {
        int i = 1 / 0;
        return R.ok(i);
    }
}
