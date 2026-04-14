package com.mytests.spring.springimportedconfigpropsinspection;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// comment-out Case0, Case1 and Case2 import to get correct runnable code
@Configuration
@Import({
        Case0.class
        , Case1.class
        , Case2.class
        ,
         Case3.class, Case4.class})
public class SomeConfig{

    @Bean
    public SomeBean someBean() {
        return new SomeBean();
    }
}