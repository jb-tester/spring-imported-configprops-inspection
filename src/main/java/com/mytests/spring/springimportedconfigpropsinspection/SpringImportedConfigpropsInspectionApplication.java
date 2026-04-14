package com.mytests.spring.springimportedconfigpropsinspection;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringImportedConfigpropsInspectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringImportedConfigpropsInspectionApplication.class, args);
    }
    @Bean
        public CommandLineRunner commandLineRunner(Case3 case3, Case4 case4) {
            return args -> {
                System.out.println("--------------------------------------");
                System.out.println("Case3: property binded by setter: " + case3.getProp1());
                System.out.println("Case3: property set by ctor bean injection: " + case3.getProp2());
                System.out.println("Case4: property set by (lombok) ctor bean injection: " + case4.getProp2());
                System.out.println("--------------------------------------");
            };
        }
}
