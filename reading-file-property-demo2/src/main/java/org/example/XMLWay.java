package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XMLWay
{
    public static void main( String[] args )
    {
//       Employee emp = new Employee();
//        System.out.println("Employee Details = " + emp);

        //xml way
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.cfg.xml");
        Employee employee = context.getBean("employee", Employee.class);
        System.out.println(employee);
    }
}
