package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"org.example"})
public class SpringConfiguration
{
    public SpringConfiguration()
    {
        System.out.println("configure the class ");
    }

//    @Bean
//    public Student student()
//    {
//       return new Student();
//
//
//    }


}
