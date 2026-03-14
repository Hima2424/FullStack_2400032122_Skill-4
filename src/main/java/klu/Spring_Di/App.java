package klu.Spring_Di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	System.out.println("Hello World!");
    	
    //	ApplicationContext context = new ClassPathXmlApplicationContext("AplicationContext.xml"); // this path is used to include the xml file
       
      // 	Employee e1 = (Employee)context.getBean("emp1"); // e1 is variable not object and it is external type casting
    	
    //	System.out.println(e1);
    	
    	ApplicationContext context1 = new AnnotationConfigApplicationContext(App_config.class);
    			Employee e1 = (Employee) context1.getBean(Employee.class);
    			System.out.println(e1);
    	
    }
}
