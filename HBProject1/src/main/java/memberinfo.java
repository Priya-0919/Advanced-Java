import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class memberinfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		members m1=new members(1001,"krishna");
		members m2=new members(1002,"radha");
		
		et.begin();
		List<members> l=Arrays.asList(m1,m2);
		for(members m:l) {
			em.persist(m);
		}
		et.commit();
	}

}
