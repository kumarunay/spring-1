package com.unytech.config;

import com.unytech.Alien;
import com.unytech.Computer;
import com.unytech.Desktop;
import com.unytech.Laptop1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.unytech")
public class AppConfig {

//
//    @Bean
//    public Alien alien( Computer com){//@Qualifier("desktop")
//        Alien obj = new Alien();
//        obj.setAge(22);
//        obj.setCom(com);
//        return obj;
//    }
//
//
//
//
////    @Bean(name = "desk")
////    @Bean(name = {"Beast","desktop1","run2"})
//    @Bean
////    @Scope("prototype")
//    public Desktop desktop(){
//        return new Desktop();
//    }
//
//    @Bean
//    @Primary
//    public Laptop1 laptop(){
//        return new Laptop1();
//    }



}


/**
 *  Since it is java based configuration we have create the object manually and we have to mention
 *  Config file with @Configuration annotation and Object with @Bean annotation
 *
 *
 *
 * */