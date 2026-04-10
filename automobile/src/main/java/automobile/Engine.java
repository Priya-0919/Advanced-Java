package automobile;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Engine {

		@Id
		private int id;
		private int HP;
		private String fueltype;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public int getHP() {
			return HP;
		}
		public void setHP(int hP) {
			HP = hP;
		}
		public String getFueltype() {
			return fueltype;
		}
		public void setFueltype(String fueltype) {
			this.fueltype = fueltype;
		}
		
		
	
}
