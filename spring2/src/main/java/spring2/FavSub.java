package spring2;

import java.util.Map;

public class FavSub {
	private int sid;
	private Map<Integer,String> favsub;
	
	public FavSub(int sid, Map<Integer, String> favsub) {
	
		this.sid = sid;
		this.favsub = favsub;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public Map<Integer, String> getFavsub() {
		return favsub;
	}
	public void setFavsub(Map<Integer, String> favsub) {
		this.favsub = favsub;
	}
	
}
