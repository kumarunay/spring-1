package com.unytech;

import com.unytech.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        /** ------------------------------------------ java based Configguration---------------------------------------*/

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        Desktop dt = context.getBean(Desktop.class); so we can call the bean with method name / @Bean(name=""/{"","",""})
//        Desktop dt = context.getBean("run2",Desktop.class);
//        Desktop dt = context.getBean(Desktop.class);// by default method name is used for calling the bean
//        dt.compile();
//
//        Desktop dt1 = context.getBean(Desktop.class);
//        dt1.compile();

        Alien obj1 = context.getBean(Alien.class);// using bytype of the bean Alien.class type
        System.out.println(obj1.getAge());
        obj1.code();



/**
 * 1) JAVA Based Configuration::
 * we have to use AnnotationConfigApplicationContext()::
 *
 * ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
 *
 * and Appconfig class file
 *
 *
 * 2) Bean name::
 * @Configuration
 * public class AppConfig {
 *
 * //    @Bean(name = "desk")
 * //    @Bean(name = {"Beast","desktop1","run2"})
 *     @Bean
 *     public Desktop desktop(){
 *         return new Desktop();
 *     }
 *
 *
 * }
 *
 * 3) Scope Annotation:;
 *
 * Scope: by defaulty all are "singleton" objects will load automatically when refer to same object
 *  we need to make is prototype
 *     @Bean
 *     @Scope("prototype")
 *     public Desktop desktop(){
 *         return new Desktop();
 *     }
 *     then result new bean every time :
     *     Desktop object is created
     *     compiling from desktop
     *     Desktop object is created
     *     compiling from desktop
 *
 * 4) Auto wire::::
 *
 *         Alien obj1 = context.getBean(Alien.class);// using bytype of the bean Alien.class type
 *         System.out.println(obj1.getAge());
 *         obj1.code();
 *
 *      in the AppConfig file we have created a Alien bean method
 *
 *      @Bean
 *     public Alien alien(){
 *         Alien obj = new Alien();
 *         obj.setAge(22);
 *         obj.setCom(desktop());--> here it makes tightCoupling of computer object with desktop so we want to achive loose coupling
 *         return obj;
 *     }
 *
 *     ----> to achive loose coupling we can use constructor Args by computer
 *     @Bean
 *     public Alien alien(@Autowired Computer com){-> we can delete the @autowired as in latest versions it not required
 *         Alien obj = new Alien();
 *         obj.setAge(22);
 *         obj.setCom(com);--> loose coupling
 *         return obj;
 *     }
 * what if we have two computer instances in AppConfig file?
 *
 *
 * 5) Primary and Qualifier :::
 *
 * As we created Laptop bean and Desktop bean but passing Computer reference then we got this error
        No qualifying bean of type 'com.unytech.Computer' available: expected single matching bean but found 2: desktop,laptop *
 *
 *      1) 1st method:: @Qualifier
 *         public Alien alien(@Qualifier("desktop") Computer com){
 *         Alien obj = new Alien();
 *         obj.setAge(22);
 *         obj.setCom(com);
 *         return obj;
 *     }
 *
 *      2) @Primary::
 *
             @Bean
             @Primary
             public Laptop1 laptop(){
             return new Laptop1();
             }



 *6) Component Stereotype Annotation: @Component & @ComponentScan()
              before this We commented all in the AppConfig class
 *  we made all classes as Bean - @Component
 *  and @ComponentSacn("com.unytech") for AppConfig class it will check entire project and Scan the components to create beans

 *      # Autowired is -> injection of Object
              *      Field Injection: don't use
              *             @Autowired
 *                          private Computer com;
              *      Constructor Injection:
 *                          Where Constructor with arguments
 *
              *      Setter Injection: - preferrable to use
 *                              @Autowired
                                @Qualifier("laptop1")
                                public void setCom(Computer com) {
                                    this.com = com;
                                 }
 *
 *--7) Primary Annotation:
        on top of bean class mention the @Primary
        - note: but if you mention @Qualifier, it will prefer Qualifier over primary wheather you mention

         after this we have moved to Springboot Section
 * ---------------------------xml approch---------------------------------------------------
        //ClassPathXmlApplicationContext() use to configure the application using XML file,
        // from Spring container(IOC) the beans will be called it should give object(Objects)
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

//        Alien obj1 = (Alien) context.getBean("alien");
        Alien obj1 = context.getBean("alien",Alien.class);// using bytype of the bean Alien.class type
//        obj1.age = 21;
        System.out.println(obj1.getAge());
        obj1.code();
//
//        Alien obj2 = (Alien) context.getBean("alien");
//        System.out.println(obj2.age);
//        obj2.code();

        //Usual Standred method
//        Alien ob = new Alien();
//        ob.code();
        Computer computer = context.getBean(Computer.class);

        Desktop desktop = context.getBean("com2", Desktop.class);

 */
    }
}




/**  Note:::
 * we created laptop class with constructor but not created obeject in the App.class
 * but the bean metioned in the spring.xml file with bean tag so the constructor called
 * and printed the "laptop object created so eventhough if not call the laptop class from spring.xml config we can create the object in the container"
 *----------------------------------------------------------------------------------------------
 * Scopes:: 4-types
 * Singleton
 * Prototype
 * Request
 * Session
 *
 * Singleton/ prototype Scope::- in the bean tag we need to mention the scope
 * scope= singleton: same object in bean in IOC and object/constructor called when container is loaded
 * scope= prototype : new object/different  everytime you run getBean() but whenever you call the object by creating new then the constructor is called
 *
 *
 *
 * -----------------------------------------------
 * note 2: setter injection:
 * we injected setter by creatig private int age variable in alien class
 * then generated setters and getters but didn't set age rather than that we used property tag
 *     <bean id="alien" class="com.unytech.Alien" >
 *         <property name="age" value="22"> </property>
 *     </bean>
 *     in the above we injected the values, note here for primitive data types = values should be uses
 *  , to confirm that we're calling setter() created sout("setter called) in the setters and it is printing
 * -----------------------------------------------------------------------
 *
 * Ref Attribute :::
 *
 *  <property name="lap" ref="lap1"></property>
 *
 *  in the above property tag we used ref="lap1" for laptop as non-primitive data type
 *  and the laptop bean should be there in the xml file before using it
 *
 *    <bean id="lap1" class="com.unytech.Laptop"> <!--no need of id to call the constructor-->
 *
 *     </bean>
 *
 *     so above we used ref attribute for calling  the laptop compile() method
 *
 *-------------------------------------------------------------------------
 *
 *  constructor injection::
 *
 *
 *<!--*************************this follow the sequence but when both constructor parametrs are same type*************************************-->
 * <!--    <bean id="alien" class="com.unytech.Alien" >-->
 * <!--    <constructor-arg value="21"/>-->
 * <!--     <constructor-arg ref="lap1"/>-->
 *
 * <!--    </bean>-->
 * <!--**************************this is when don't follow the constructor args sequence***********************************************-->
 * <!--   1st type: mentioning the value with index="0/1" even it is working with one index -->
 * <!--    <bean id="alien" class="com.unytech.Alien" >-->
 *
 * <!--        <constructor-arg index="1" ref="lap1"/>-->
 * <!--        <constructor-arg index="0" value="21"/>-->
 *
 * <!--    </bean>-->
 *
 * <!--   ************************************************************************************ -->
 * <!-- ********** 2nd Type: by the name="", here if we mention the name but need to follow the sequence of the constuct args type-->
 *     <bean id="alien" class="com.unytech.Alien" >
 *
 *         <constructor-arg name="lap" ref="lap1"/>
 *         <constructor-arg name="age" value="21"/>
 *
 * <!-- but to workout the non sequence we can use @ConstructorProperties({"age","lap"}) annotation-->
 *     </bean>
 *-----------------------------------------------------------------------------------------------------
 *  creating Interface of Computer
 * we've created a Computer constructor which implemented by Laptop and Desktop
 * inorder to use the interfce we need to go for property tag
 *     <bean id="alien" class="com.unytech.Alien" autowire="byType" >
 *         <property name="age" value="22"/>
 *         <property name="com" ref="lap1"/>(we can delete this line by using the autowire as it will look for computer type
 *         but when it has two objects with computer we can go for byName in the autowire)
 *
 *     </bean>
 *
 * ------------------------------------------------------------------------------------
 * primary bean:
 *   <bean id="com2" class="com.unytech.Desktop" primary="true"> <!--no need of id to call the constructor-->
 *
 *     </bean>
 *
 * ---------------------------------------------------------------------------------
 *  Lazy init bean(lazy initialization of Bean):
 *
 *     <bean id="com2" class="com.unytech.Desktop" lazy-init="true">
 *
 *     </bean>
 *
 *     here by default all classes are singleton so they will load and object to be created in the container
 *     to make or object to be created when we call the bean then we can use "lazy-init"
 *          Desktop desktop = (Desktop) context.getBean("com2");
 *     > if a non lazy bean or eager bean dependent on lazy bean it will load the lazy bean
 *
 *        <bean id="alien" class="com.unytech.Alien" autowire="byType" >
 *         <property name="age" value="22"/>
 *         <property name="com" ref="com2"/>\
 *
 *         here alien is dependent on com2 which is desktop (lazy-init) bean
 *
 * --------------------------------------------------------------------------------------
 *  Getbean By Type::
 *
 *          before:
 *          Alien obj1 = (Alien) context.getBean("alien");
 *
 *          After:
 *          Alien obj1 = context.getBean("alien",Alien.class);// using bytype of the bean Alien.class type
 *          Desktop desktop = context.getBean("com2", Desktop.class);
 *
 *          here we can skip the type casting of classes
 *
 *   but if we want to use computer interface to call the implements there should primary in bean tag
 *    if skip primary it will throw this error:
 *           No qualifying bean of type 'com.unytech.Computer' available: expected single matching bean but found 2: com1,com2
 *--------------------------------------------------------------------------------------------------------------
 *
 * Inner Bean::
 *      <bean id="alien" class="com.unytech.Alien" autowire="byType" >
 *         <property name="age" value="22"/>
 *         <property name="com">
 *             <bean id="com1" class="com.unytech.Laptop" primary="true" >
 *
 *             </bean>
 *         </property>
 *         </bean>
 *
 *         here we're restricting the usage of bean by making inner bean
 *         As Alien is dependent on inner bean of laptop
 * -------------------------------------------------------------------------
 *
 *
 *
 *
 * */