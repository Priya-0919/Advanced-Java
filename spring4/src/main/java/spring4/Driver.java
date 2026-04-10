package spring4;

import java.util.List;

import org.springframework.context.ConfigurableApplicationContext;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConfigurableApplicationContext con=new AnnotationConfigApplicationContext(myConfig.class);
		Student s=con.getBean(Student.class);
		s.study();
		List<Course> ls=s.getCourse();
		for(Course c:ls) {
			System.out.println(c.getCourseName());
		}
		
	}

}
