package spring3;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnimalDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConfigurableApplicationContext con=new AnnotationConfigApplicationContext(myConfig.class);
		Test t=(Test)con.getBean("mytest");
		t.animal.eat();
	}

}
