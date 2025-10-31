package org.example;
public class Main {
    public static void main(String[] args)
    {

        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        Lifecycle l1 = (Lifecycle)context.getBean("L1");
        System.out.println(l1);
    }
}