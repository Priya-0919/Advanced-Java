package spring1;

import java.util.Set;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
//		Person person=(Person)context.getBean("myperson");
//		person.use();
		
//		Student student=(Student)context.getBean("mystudent");
//		System.out.println(student.getSid());
//		System.out.println(student.getName());
//		System.out.println(student.getSub());
		
//		Student1 student1=(Student1)context.getBean("mystudent1");
//		Set<Course> s=student1.getCourse();
//		for(Course c:s) {
//			System.out.println(c.getCourseName());
//		
		
		Shop s=(Shop)context.getBean("myshop");
		System.out.println(s.getProduct());

	}

}
