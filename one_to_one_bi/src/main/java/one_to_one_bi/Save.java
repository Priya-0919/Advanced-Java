package one_to_one_bi;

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
		
		Person p1=new Person();
		p1.setPid(1);
		p1.setName("Priya");
		p1.setAge(21);
		
		Aadhar a1=new Aadhar();
		a1.setAadharnum(313232);
		a1.setName("Tom");
		
		p1.setAadhar(a1);
		a1.setPerson(p1);
		
		et.begin();
		em.persist(a1);
		em.persist(p1);
		et.commit();

	}

}
