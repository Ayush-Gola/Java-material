package day1;

import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class Product implements Comparable<Product>{
	String name;
	int price;
	public Product(String name,int price) {
		this.name=name;
		this.price=price;
	}
	public int compareTo(Product p) {
		return this.price-p.price;
	}
	public String toString() {
		return this.name +" : "+this.price;
	}
}
public class Task6 {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of operations");
		int n=sc.nextInt();
		Set<Product>products=new TreeSet<>();
		while(n>0) {
			System.out.println("Enter your command");
			String comm=sc.next();
			if(comm.equals("add")) {
				System.out.println("Enter product name");
				String name=sc.next();
				System.out.println("Enter product price");
				int price=sc.nextInt();
				products.add(new Product(name,price));
			}
			if(comm.equals("get")) {
				System.out.println("Enter the product name");
				String name=sc.next();
				int q=0;
				Iterator<Product>i=products.iterator();
				while(i.hasNext()) {
					Product p=i.next();
					if(p.name.equals(name)) {
						System.out.println(p.price);
						q=1;
						break;
					}
				}
				if(q==0) {
				System.out.println("NOT FOUND");}
			}
			if(comm.equals("remove")) {
				System.out.println("Enter product name");
				String name=sc.next();
				Iterator<Product>i=products.iterator();
				while(i.hasNext()) {
					Product p=i.next();
					if(p.name.equals(name)) {
						i.remove();
					}
				}
			}
			if(comm.equals("list")) {
				System.out.println(products);
			}
			
			
			n--;
		}
	}
}
