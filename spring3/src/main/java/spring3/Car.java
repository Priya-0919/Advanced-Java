package spring3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component

public class Car {
	//@Autowired
	private Engine engine;
	private String brand;
	public Car() {
		System.out.println("no arg constructor");
	}
	public Car(String brand) {
		this.brand=brand;
		System.out.println("from constructor 2");
	}
	@Autowired
	public Car(Engine engine) {
		this.engine=engine;
		
		System.out.println("from constructor 3");
	}
	public void drive() {
		engine.run();
		System.out.print("car is running");
	}
	public Engine getEngine() {
		return engine;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	

}
