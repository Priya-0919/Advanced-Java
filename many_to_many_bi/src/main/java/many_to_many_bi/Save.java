package many_to_many_bi;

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
		
		Student s1=new Student();
		s1.setSid(101);
		s1.setName("priya");
		
		Student s2=new Student();
		s2.setSid(102);
		s2.setName("tom");
		
		Student s3=new Student();
		s3.setSid(103);
		s3.setName("aishu");
		
		Course c1=new Course();
		c1.setCid(1);
		c1.setTitle("java");
		
		Course c2=new Course();
		c2.setCid(2);
		c2.setTitle("sql");
		
		Course c3=new Course();
		c3.setCid(3);
		c3.setTitle("apti");
		
		List<Course> ls1=new ArrayList<Course>();
		ls1.add(c1);
		ls1.add(c2);
		ls1.add(c3);
		
		s1.setCourse(ls1);
		s2.setCourse(ls1);
		s3.setCourse(ls1);
		
		List<Student> ls2=new ArrayList<Student>();
		ls2.add(s1);
		ls2.add(s2);
		ls2.add(s3);
		
		c1.setStudent(ls2);
		c2.setStudent(ls2);
		c3.setStudent(ls2);
		
		et.begin();
		em.persist(s1);
		em.persist(s2);
		em.persist(s3);
		em.persist(c1);
		em.persist(c2);
		em.persist(c3);
		et.commit();
		

	}

}
