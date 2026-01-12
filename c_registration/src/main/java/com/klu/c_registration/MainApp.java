package com.klu.c_registration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {
    	ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        StudentCourses s1 = (StudentCourses) context.getBean("sc1");
        StudentCourses s2 = (StudentCourses) context.getBean("sc2");

        s1.print();
        s2.print();
    }
}
