package com.ruoyi.system.api.factory;

import com.ruoyi.common.core.domain.R;
import com.ruoyi.system.api.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class TestFactory implements FallbackFactory<TestService> {
    private static final Logger log = LoggerFactory.getLogger(RemoteFileFallbackFactory.class);

    @Override
    public TestService create(Throwable throwable) {
        log.error("远程调用失败，熔断降级:" +String.valueOf(throwable));
        return new TestService() {
            @Override
            public R test() {
                return R.fail("远程调用失败，熔断降级:" + throwable.getMessage());
            }
        };
    }
}
