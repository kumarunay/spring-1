package com.unytech;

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
        //ClassPathXmlApplicationContext() use to configure the application using XML file,
        // from Spring container(IOC) the beans will be called it should give object(Objects)
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

//        Alien obj = (Alien) context.getBean("alien");
//        obj.code();

        //Usual Standred method
//        Alien ob = new Alien();
//        ob.code();
    }
}
