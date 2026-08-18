/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package springaop.model.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 *
 * @author Masud Rana
 */
public class SpringAspectj {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(test1.class);
        Stusent1 student1 = context.getBean("s", Student1.class);
    }
}
