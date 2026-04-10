package spring1;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;


public class Driver {
	public static void main(String[] args) {
		Resource resource=new ClassPathResource("config.xml");
		BeanFactory container=new XmlBeanFactory(resource);
		Student student=(Student)container.getBean("mystudent");
		student.sayHello();
	}
}
