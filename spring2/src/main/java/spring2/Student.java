package spring2;

public class Student {
	private int id;
	
	private Laptop laptop;
	public Student(int id, Laptop laptop) {
		this.id = id;
		this.laptop = laptop;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Laptop getLaptop() {
		return laptop;
	}
	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}

}
