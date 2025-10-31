package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.cfg.xml");

        //Employee emp = new Employee(1,"nikita",23, 89000);

        Employee emp = context.getBean("employeeRef", Employee.class);
        System.out.println(emp);
    }
}
