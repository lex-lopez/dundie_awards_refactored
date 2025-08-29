package com.ninjaone.dundie_awards.config;

import com.ninjaone.dundie_awards.service.ActivityService;
import com.ninjaone.dundie_awards.filter.ActivityFilter;
import com.ninjaone.dundie_awards.filter.RateLimitingFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<RateLimitingFilter> rateLimitingFilter(ActivityService activityService) {
        FilterRegistrationBean<RateLimitingFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new RateLimitingFilter(activityService));
        registrationBean.addUrlPatterns("/api/v1/employees/*");
        registrationBean.setOrder(1);
        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<ActivityFilter> activityFilter(ActivityService activityService) {
        FilterRegistrationBean<ActivityFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new ActivityFilter(activityService));
        registrationBean.addUrlPatterns("/api/v1/employees/*");
        registrationBean.setOrder(2);
        return registrationBean;
    }
}
