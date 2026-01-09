package com.fcl.pankhwebservice.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.ResourceHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        // Clear all converters
        converters.clear();
        
        // 1. Add the JSON converter for your API payloads
        converters.add(new MappingJackson2HttpMessageConverter());
        
        // 2. Add the Resource converter for serving files (images/PDFs)
        converters.add(new ResourceHttpMessageConverter());
    }
}