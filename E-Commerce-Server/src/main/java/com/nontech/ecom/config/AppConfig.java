/**
 * Created By Arun Singh
 * Date:24-08-2025
 * Time:19:51
 * Project Name:Embark-X
 */

package com.nontech.ecom.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
