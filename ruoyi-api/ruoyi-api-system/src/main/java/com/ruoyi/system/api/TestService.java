package com.ruoyi.system.api;

import com.ruoyi.common.core.constant.ServiceNameConstants;
import com.ruoyi.system.api.factory.TestFactory;
import org.springframework.cloud.openfeign.FeignClient;
import com.ruoyi.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(contextId = "TestFeign", value = ServiceNameConstants.FILE_SERVICE, fallbackFactory = TestFactory.class)
public interface TestService {
    /**
     * 测试
     *
     * @return
     */
    @GetMapping("/fileTest/getMsg")
    public R test();
}
