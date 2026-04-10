package spring3;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver1 {
	public static void main(String[] args) {
		ConfigurableApplicationContext context=new AnnotationConfigApplicationContext(myConfig.class);
		Car c=(Car)context.getBean("car");
		//System.out.println(c.getEngine().getHp());
		c.drive();
	}
}
