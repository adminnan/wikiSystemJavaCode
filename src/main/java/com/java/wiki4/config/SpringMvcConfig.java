package com.java.wiki4.config;

import com.java.wiki4.interceptor.ActionInterceptor;
import com.java.wiki4.interceptor.LoginInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SpringMvcConfig implements WebMvcConfigurer {
    @Resource
    LoginInterceptor loginInterceptor;
    @Resource
    ActionInterceptor actionInterceptor;

    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(loginInterceptor).addPathPatterns("/**").excludePathPatterns(
                "/test/**",
                "/redis/**",
                "/user/login",
                "/category/all",
                "/user/logout/{token}",
                "/ebook/list",
                "/doc/all/**",
                "/doc/vote/**",
                "/doc/find-content/**",
                "/ebook-snapshot/**",
                "/ebook/upload/avatar",
                "/file/**"
        );
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/file/**").addResourceLocations("file:D:/javaFile/wiki");
    }
}
