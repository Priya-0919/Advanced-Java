package automobile;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Fetch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		
		Car c = em.find(Car.class,2001);
		
		System.out.println("----car info----");
		System.out.println(c.getId()+","+c.getBrand()+","+c.getColor());
		
		Engine e=c.getEngine();
		System.out.println("----engine info----");
		System.out.println(e.getId()+","+e.getHP()+","+e.getFueltype());
	}

}
