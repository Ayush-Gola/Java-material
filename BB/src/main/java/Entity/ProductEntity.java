package Entity;

import org.springframework.stereotype.Component;

public class ProductEntity {
	private int Id;
	private int Price;
	private String Name;
	public ProductEntity() {
	}
	public ProductEntity(int id, int price, String name) {
		this.Id = id;
		this.Price = price;
		this.Name = name;
	}
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		this.Id = id;
	}
	public int getPrice() {
		return Price;
	}
	public void setPrice(int price) {
		Price = price;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
}
