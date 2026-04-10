package spring1;

import java.util.Map;

public class Shop {
	private String name;
	private Map<String, Double> product;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Map<String, Double> getProduct() {
		return product;
	}
	public void setProduct(Map<String, Double> product) {
		this.product = product;
	}
	

}
