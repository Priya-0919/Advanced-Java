package spring3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("mybook")
@Scope("prototype")
public class Book {
	private int id;
	private String name;
	
	public Book(@Value(value="100")int id,@Value(value="HP") String name) {
		
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	//@Value("101")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	//@Value("HP")
	public void setName(String name) {
		this.name = name;
	}
	
}
