package many_to_many;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Fetch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Student s=em.find(Student.class, 1);
		System.out.println("-----student info----");
		System.out.println(s.getRollno()+","+s.getName()+","+s.getMobile());
		List<Subject> ls=s.getSub();
		System.out.println("-----subject info----");
		for(Subject sub:ls) { 
			System.out.println(sub.getSid()+","+sub.getName());
		}
	}

}
