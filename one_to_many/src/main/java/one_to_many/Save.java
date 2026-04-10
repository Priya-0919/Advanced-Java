package one_to_many;

import java.util.ArrayList;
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
		
		Bank b1=new Bank();
		b1.setBid(101);
		b1.setBname("HDFC");
		
		Account a1=new Account();
		a1.setAcc_no(137487488);
		a1.setName("priya");
		a1.setType("savings");
		
		Account a2=new Account();
		a2.setAcc_no(2628626);
		a2.setName("tom");
		a2.setType("current");
		
		List<Account> ls=new ArrayList<Account>();
		ls.add(a1);
		ls.add(a2);
		b1.setAcc(ls);
		
		et.begin();
		em.persist(b1);
		em.persist(a1);
		em.persist(a2);
		et.commit();
	}

}
