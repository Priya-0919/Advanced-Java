package many_to_many;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class TestSave {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Student s1=new Student();
		s1.setRollno(1);
		s1.setName("Aditya");
		s1.setMobile(987654321);
		
		Subject sub=new Subject();
		sub.setSid(1000);
		sub.setName("Java");
		
		Subject sub1=new Subject();
		sub1.setSid(1001);
		sub1.setName("C");
		
		Subject sub2=new Subject();
		sub2.setSid(1002);
		sub2.setName("Angular");
		
		List<Subject> ls=new ArrayList<Subject>();
		ls.add(sub);
		ls.add(sub1);
		ls.add(sub2);
		
		s1.setSub(ls);
		
		Student s2=new Student();
		s2.setRollno(2);
		s2.setName("Priya");
		s2.setMobile(574878475);
		
		List<Subject> ls1=new ArrayList<Subject>();
		ls1.add(sub);
		ls1.add(sub1);
		s2.setSub(ls1);
		
		et.begin();
		em.persist(s1);
		em.persist(s2);
		em.persist(sub);
		em.persist(sub1);
		em.persist(sub2);
		
		et.commit();

	}

}
