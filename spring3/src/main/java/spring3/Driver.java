package spring3;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConfigurableApplicationContext con=new AnnotationConfigApplicationContext(myConfig.class);
		Book b=(Book)con.getBean("mybook");
		System.out.println(b);
		
		Book b1=(Book)con.getBean("mybook");
		System.out.println(b1.getId());
		System.out.println(b1.getName());
	}

}
