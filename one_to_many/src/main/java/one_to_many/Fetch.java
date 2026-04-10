package one_to_many;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Fetch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		
		Bank b=em.find(Bank.class, 101);
		
		System.out.println("------Bank info---");
		System.out.println(b.getBid()+","+b.getBname());
		List<Account> ls=b.getAcc();
		System.out.println("----acc info---");
		for(Account a:ls) {
			System.out.println(a.getAcc_no()+","+a.getName()+","+a.getType());
			System.out.println("******");
		}

	}

}
