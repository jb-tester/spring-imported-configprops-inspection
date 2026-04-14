package com.mytests.spring.springimportedconfigpropsinspection;

import org.springframework.boot.context.properties.ConfigurationProperties;

@SuppressWarnings("LombokSetterMayBeUsed")
@ConfigurationProperties("case-three")
public class Case3{

   String prop1;
   SomeBean prop2;

  // not annotated constructor used for bean injecting:
  // no errors should be reported, constructor is used for dependency injection
   public Case3(SomeBean prop2){
       this.prop2 = prop2;
    }

    public void setProp1(String prop1) {
        this.prop1 = prop1;
    }

    public String getProp1() {
        return prop1;
    }

    public SomeBean getProp2() {
        return prop2;
    }
}