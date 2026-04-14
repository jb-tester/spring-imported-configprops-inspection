package com.mytests.spring.springimportedconfigpropsinspection;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("case-four")
@AllArgsConstructor
@Getter
public class Case4 {

    // lombok constructor with autowired bean argument:
    // no errors should be reported, constructor is used for dependency injection
   SomeBean prop2;

}