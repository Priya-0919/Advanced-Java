import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class members {
	@Id
	private int mid;
	private String name;
	public members(int mid, String name) {
		this.mid = mid;
		this.name = name;
	}
	public members() {
		
	}
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}
