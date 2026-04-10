package spring3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("mytest")
public class Test {
	@Autowired
	//@Qualifier("cow")
	Animal animal;
}
