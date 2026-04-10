package demo;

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
		
		Address add=new Address();
		add.setAdd(101);
		add.setName("PEC");
		
//		Branch b1=new Branch();
//		b1.setBid(1001);
//		b1.setName("CSE");
//		b1.setAdd(add);
//		
//		et.begin();
//		em.persist(b1);
//		et.commit();
		
		Branch b1=em.find(Branch.class, 1001);
		if(b1!=null) {
			et.begin();
			em.remove(b1);
			et.commit();
		}
		else {
			System.out.println("rec not found");
		}

	}

}
