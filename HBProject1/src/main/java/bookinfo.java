import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class bookinfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Book b1=new Book();
//		b1.setBid(101);
//		b1.setBname("harry potter");
//		b1.setPrice(200);
		
		b1.setBid(102);
		b1.setBname("rm");
		b1.setPrice(500);
		
		et.begin();
		em.persist(b1);
		et.commit();
	}

}
