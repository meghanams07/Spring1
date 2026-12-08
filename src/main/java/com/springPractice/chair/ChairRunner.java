package com.springPractice.chair;

import com.springPractice.chair.chairConfiguration.ChairConfiguration;
import com.springPractice.chair.chairDto.ChairDto;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ChairRunner {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(ChairConfiguration.class);
        ChairDto chairDto = applicationContext.getBean(ChairDto.class);
        chairDto.sit();
    }
}
