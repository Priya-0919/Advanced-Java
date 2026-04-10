package one_to_many_bi;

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
		System.out.println("----bank info---");
		System.out.println(b.getBid()+ " "+b.getBname()+" "+b.getIfsc());
		System.out.println("--------account info---");
		List<Account> ls=b.getAcc();
		for(Account a:ls) {
			System.out.println(a.getAccno()+" "+a.getName());
			System.out.println("*********");
		}
		System.out.println("-----bank info--");
		Account a1=em.find(Account.class, 1234);
		Bank b2=a1.getBank();
		System.out.println(b2.getBid()+ " "+b2.getBname()+" "+b2.getIfsc());
		List<Account> ls1=b2.getAcc();

		System.out.println("----acc info--");
		for(Account a2:ls1)
		System.out.println(a2.getAccno()+" "+a2.getName());

	}

}
