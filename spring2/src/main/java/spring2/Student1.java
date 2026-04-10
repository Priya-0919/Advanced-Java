package spring2;

import java.util.List;

public class Student1 {
	private int id;
	private String name;
	private List<String> frnds;
	
	public Student1(int id, String name, List<String> frnds) {
	
		this.id = id;
		this.name = name;
		this.frnds = frnds;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getFrnds() {
		return frnds;
	}
	public void setFrnds(List<String> frnds) {
		this.frnds = frnds;
	}
	
}
