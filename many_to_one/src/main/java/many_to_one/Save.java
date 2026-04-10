package many_to_one;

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
		
		Product p1=new Product();
		p1.setPid(102);
		p1.setName("watch");
		p1.setPrice(12000);
		
		Review r1=new Review();
		r1.setRid(1002);
		r1.setTitle("Good");
		r1.setDescription("quality is good");
		r1.setProduct(p1);
		
		Review r2=new Review();
		r2.setRid(1003);
		r2.setTitle("worst");
		r2.setDescription("waste of money");
		r2.setProduct(p1);
		
		et.begin();
		em.persist(r1);
		em.persist(r2);		
		em.persist(p1);

		et.commit();
	}

}
