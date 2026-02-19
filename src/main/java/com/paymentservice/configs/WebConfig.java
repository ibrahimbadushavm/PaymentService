package com.paymentservice.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.CommonsRequestLoggingFilter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public CommonsRequestLoggingFilter logFilter() {
        CommonsRequestLoggingFilter filter = new CommonsRequestLoggingFilter();
        filter.setIncludeQueryString(true);
        filter.setIncludePayload(true);  // Logs body (limit size for POST)
        filter.setIncludeHeaders(true);
        filter.setMaxPayloadLength(1000);  // Avoid huge POST dumps
        filter.setAfterMessagePrefix("REQ: ");
        return filter;
    }
}