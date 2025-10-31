package org.example;

import org.example.controller.CoarseController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        obect created by developer
//        CoarseController controller = new CoarseController();
//        controller.addCoarse(null);


        ApplicationContext context = new ClassPathXmlApplicationContext("spring.cfg.xml");
        CoarseController controller = context.getBean("controller",CoarseController.class);
        controller.addCoarse(null);
    }
}
