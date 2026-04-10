import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class updaterec {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		members m=em.find(members.class, 1001);
		et.begin();
		m.setName("Lord Krishna");
		if(m!=null) {
			em.merge(m);
		}
		else{
			System.out.println("member not found");
		}
		et.commit();

	}

}
