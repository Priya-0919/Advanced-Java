package injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext container=new ClassPathXmlApplicationContext("config.xml");
		Employee employee=(Employee) container.getBean("myemp");
		System.out.println(employee.getId());
		System.out.println(employee.getName());
		System.out.println(employee.getAge());
	}

}
