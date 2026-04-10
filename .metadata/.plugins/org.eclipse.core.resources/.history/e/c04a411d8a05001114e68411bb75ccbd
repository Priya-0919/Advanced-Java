package spring1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext container=new ClassPathXmlApplicationContext("config.xml");
		Student s=(Student) container.getBean("mystudent");
		s.sayHello();
		
		Teacher t=(Teacher) container.getBean("myteacher");
		t.teach();
		
		Principle p=(Principle) container.getBean("myprinciple");
		p.meeting();

	}

}
