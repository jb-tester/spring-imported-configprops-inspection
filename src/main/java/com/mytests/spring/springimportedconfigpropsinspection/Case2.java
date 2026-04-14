package com.mytests.spring.springimportedconfigpropsinspection;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("case-two")
public class Case2{

   String prop1;
   SomeBean prop2;
   
  // not annotated constructor with argument that is not autowired bean: error should be reported - ok
   public Case2(String prop1){
       this.prop1 = prop1;
    }

    public String getProp1() {
        return prop1;
    }

    public void setProp1(String prop1) {
        this.prop1 = prop1;
    }

    public void setProp2(SomeBean prop2) {
        this.prop2 = prop2;
    }

    public SomeBean getProp2() {
        return prop2;
    }
}