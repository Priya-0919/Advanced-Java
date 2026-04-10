package one_to_one_bi;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Aadhar {
	@Id
	private int aadharnum;
	private String name;
	@OneToOne(mappedBy="aadhar")
	private Person person;
	public int getAadharnum() {
		return aadharnum;
	}
	public void setAadharnum(int aadharnum) {
		this.aadharnum = aadharnum;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	
	
	
}
