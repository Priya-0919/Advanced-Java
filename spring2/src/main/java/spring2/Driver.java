package spring2;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context= new ClassPathXmlApplicationContext("config.xml");
//		Student s=(Student)context.getBean("mystudent");
//		System.out.println(s.getId());
//		s.getLaptop().game();
//		
		Student1 s1=(Student1)context.getBean("mystudent1");
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s1.getFrnds());
		
//		FavSub f=(FavSub)context.getBean("myfavsub");
//		System.out.println(f.getFavsub());
	}

}
