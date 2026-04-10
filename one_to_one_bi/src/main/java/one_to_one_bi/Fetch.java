package one_to_one_bi;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Fetch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("priya");
		EntityManager em=emf.createEntityManager();
		Person p=em.find(Person.class, 1);
		System.out.println("---person info------");
		
		System.out.println(p.getPid()+" "+p.getName()+" "+p.getAge());
		System.out.println("--aadhar info------");
		Aadhar a=p.getAadhar();
		System.out.println(a.getAadharnum()+" "+a.getName());
		
		Aadhar a1=em.find(Aadhar.class,313232);
		Person p1=a1.getPerson();
		System.out.println("---person info from aadhar------");
		
		System.out.println(p1.getPid()+" "+p1.getName()+" "+p1.getAge());
		System.out.println("--aadhar info------");
		System.out.println(a1.getAadharnum()+" "+a1.getName());
		

	}

}
