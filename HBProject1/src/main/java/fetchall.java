import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import java.util.*;

public class fetchall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		//EntityTransaction et=em.getTransaction();
		
		Query q=em.createQuery("select m from members m");
		List<members> ls= q.getResultList();
		for(members ms:ls) {
			System.out.println(ms.getMid());
			System.out.println(ms.getName());
			System.out.println("-------------");
		}
	}

}
