package com.mytests.spring.springimportedconfigpropsinspection;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;

@SuppressWarnings("LombokSetterMayBeUsed")
@ConfigurationProperties("case-one")
public class Case1{

   String prop1;
   SomeBean prop2;

 // explicitly annotated constructor: error should be reported - ok
   @ConstructorBinding
   public Case1(SomeBean prop2){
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