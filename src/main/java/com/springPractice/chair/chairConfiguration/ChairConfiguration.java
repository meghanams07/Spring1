package com.springPractice.chair.chairConfiguration;

import com.springPractice.chair.chairDto.ChairDto;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.springPractice.chair")
public class ChairConfiguration {
    public ChairConfiguration(){
        System.out.println("Configuration class constructor");
    }

    @Bean
    public ChairDto getChairDto(){
        return new ChairDto();
    }
}
