/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package springaop.model.test;



public class AOPTest {

    public void before(){
        System.out.println("before");
    }
    
    
    public void after(){
        System.out.println("after");
    }
}




//@Component
//@Aspect
//public class AOPTest {
//    
//    @Pointcut(value = "expression(public void get*())")
//    public void getpoint(){}
//    
//    @Pointcut(value = "expression(public void put*())")
//    public void putpoint(){}
//    
//    
//    @Before(value = "getpoint()")
//    public void before(){
//        System.out.println("before");
//    }
//    
//    @After(value = "putpoint()")
//    public void after(){
//        System.out.println("after");
//    }
//}

