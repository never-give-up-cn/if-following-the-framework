package com.ruoyi.gateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

/**
 * 限流规则配置类
 */
@Configuration
public class KeyResolverConfiguration {
    @Bean
    public KeyResolver pathKeyResolver() {
        //        参数限流：key-resolver: "#{@parameterKeyResolver}"
        //        return exchange -> Mono.just(exchange.getRequest().getQueryParams().getFirst("userId"));
        //编写URI限流规则配置类
        //        return exchange -> Mono.just(exchange.getRequest().getURI().getPath());
        //        IP限流：key-resolver: "#{@ipKeyResolver}"
        return exchange -> Mono.just(exchange.getRequest().getRemoteAddress().getHostName());

    }

}
