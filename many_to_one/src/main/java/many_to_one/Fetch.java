package many_to_one;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Fetch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		
		Review r=em.find(Review.class, 1002);
		System.out.println("----Review info---");
		System.out.println(r.getRid()+","+r.getTitle()+","+r.getDescription());
		System.out.println("-----product info---");
		Product p=r.getProduct();
		System.out.println(p.getPid()+","+p.getName()+","+p.getPrice());
	}

}
