package com.unytech;

public class Alien {

    public Alien(){
        System.out.println("object Created ");
    }

    public void code(){
        System.out.println("Coding");
    }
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