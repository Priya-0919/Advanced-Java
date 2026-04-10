package one_to_many_bi;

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
		b1.setBname("SBI");
		b1.setIfsc(232323);
		
		Bank b2=new Bank();
		b2.setBid(102);
		b2.setBname("HDFC");
		b2.setIfsc(33414);
		
		Account a1=new Account();
		a1.setAccno(1234);
		a1.setName("priya");
		a1.setBank(b1);
		
		Account a2=new Account();
		a2.setAccno(5678);
		a2.setName("tom");
		a2.setBank(b1);
		
		Account a3=new Account();
		a3.setAccno(9012);
		a3.setName("san");
		a3.setBank(b2);
		
		Account a4=new Account();
		a4.setAccno(3456);
		a4.setName("allu");
		a4.setBank(b2);
		
		List<Account> ls1=new ArrayList<>();
		ls1.add(a1);
		ls1.add(a2);
		b1.setAcc(ls1);
		
		List<Account> ls2=new ArrayList<>();
		ls2.add(a3);
		ls2.add(a4);
		b2.setAcc(ls2);
		
		et.begin();
		em.persist(b1);
		em.persist(b2);
		em.persist(a1);
		em.persist(a2);
		em.persist(a3);
		em.persist(a4);
		et.commit();
		
	}

}
