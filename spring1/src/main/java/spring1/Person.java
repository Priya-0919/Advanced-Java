package spring1;

public class Person {
	private Mobile mobile;

	public Mobile getMobile() {
		return mobile;
	}

	public void setMobile(Mobile mobile) {
		this.mobile = mobile;
	}
	void use() {
		System.out.println("using mobile");
		mobile.ring();
	}
}