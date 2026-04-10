package spring4;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="spring3")
public class myConfig {
	@Bean
	public Student getStudent() {
		return new Student();
	}
	@Bean
	public List<Course> getCourse(){
		return Arrays.asList(new Course("Java"),new Course("Python"),new Course("C"));
	}
}
