package com.mytests.spring.springimportedconfigpropsinspection;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;

@ConfigurationProperties("case-zero")
@AllArgsConstructor
public class Case0 {

    // lombok constructor with non-bean argument: error should be reported - ok
   String prop1;


}