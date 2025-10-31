package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.cfg.xml");
        Coarse coarse = context.getBean("coarse",Coarse.class);
        System.out.println(coarse);
    }
}
