package com.unytech;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.beans.ConstructorProperties;
@Component
public class Alien {


    private int age;


//    private Laptop lap = new Laptop();
//    private Laptop lap ; /** if you create like new Laptop(), lap.compile() method will work but this object creation we want t spring to be created
//     so inorder to do like this we need to create another property tag with laptop
//     <property name="lap" ref="lap1"></property>
//     */
//    @Autowired
//    @Qualifier("laptop1")
    private Computer com;


    public Alien(){
        System.out.println("alien object Created ");
    }

    public Alien(int age) {
        this.age = age;
    }
//
//    @ConstructorProperties({"age","lap"})
//    public Alien(int age, Laptop lap) {
//        System.out.println("constructor args called");
//        this.age = age;
//        this.lap = lap;
//    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("Setter is called");
        this.age = age;
    }

//    public Laptop getLap() {
//        return lap;
//    }
//    public void setLap(Laptop lap) {
//        this.lap = lap;
//    }


    public Computer getCom() {
        return com;
    }
    @Autowired
    @Qualifier("desktop")
    public void setCom(Computer com) {
        this.com = com;
    }

    public void code(){
        System.out.println("Coding");

        com.compile();
    }


//    static {
//        System.out.println("static block executed");
//    }
}

/** 1> ApplicationContext used to get the object of Alien class but we have exception at
 * {IllegalStateException: BeanFactory not initialized or already closed -
 * call 'refresh' before accessing beans via the ApplicationContext}
 *
 * object will taken care by spring only but spring has to create the beans of class but
 * we need to tell spring to create these classes beans to communicate with spring we have 3
 * 3 methods
 *     1) XML
 *     2) Java Based Cofiguration
 *     3) Annotations
 *
 *     1)XML , we need to create a XML file in the class path of ClassPathXmlApplicationContext
 *      it will look for resources folder
 * **/