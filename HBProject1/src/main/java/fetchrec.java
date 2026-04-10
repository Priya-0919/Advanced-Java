import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class fetchrec {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		
		Book b=em.find(Book.class,108);
		int id=b.getBid();
		String name=b.getBname();
		double price=b.getPrice();
		
		System.out.println(id+","+name+","+price);
	}
}
