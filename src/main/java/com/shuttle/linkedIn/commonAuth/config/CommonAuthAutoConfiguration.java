package com.shuttle.linkedIn.commonAuth.config;

import com.shuttle.linkedIn.commonAuth.auth.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonAuthAutoConfiguration {

    @Bean
    public RequestInterceptor requestInterceptor() {
        return new RequestInterceptor();
    }
}
