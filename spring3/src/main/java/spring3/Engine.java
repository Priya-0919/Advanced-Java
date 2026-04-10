package spring3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Engine {
	private int hp;
	public void run() {
		System.out.println("engine is running");
		
	}

	public int getHp() {
		return hp;
	}
	@Value("1000")
	public void setHp(int hp) {
		this.hp = hp;
	}
	
	
}
