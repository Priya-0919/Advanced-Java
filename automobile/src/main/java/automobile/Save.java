package automobile;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Save {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Engine e1=new Engine();
		e1.setId(1001);
		e1.setHP(1300);
		e1.setFueltype("CNG");
		
		Engine e2=new Engine();
		e2.setId(1002);
		e2.setHP(600);
		e2.setFueltype("Deisel");
		
		Car c1=new Car();
		c1.setId(2001);
		c1.setBrand("maruti");
		c1.setColor("Red");
		c1.setEngine(e1);
		
		Car c2=new Car();
		c2.setId(2002);
		c2.setBrand("toyato");
		c2.setColor("black");
		c2.setEngine(e2);
		
		et.begin();
		List<Car> ls1=Arrays.asList(c1,c2);
		for(Car c:ls1) {
			em.persist(c);
		}
		
		List<Engine> ls2=Arrays.asList(e1,e2);
		for(Engine e:ls2) {
			em.persist(e);
		}
		
		et.commit();
		
	}

}
