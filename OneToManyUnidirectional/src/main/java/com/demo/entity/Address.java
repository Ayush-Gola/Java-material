package com.demo.entity;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "addresses_otmuni")
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int address_id;
	private String street;
	private String city;
	private String state;
	private String zipCode;
 
	public Address() {
	}
	public Address(int address_id, String street, String city, String state, String zipCode) {
		this.address_id = address_id;
		this.street = street;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
	}
	public Address(String street, String city, String state, String zipCode) {
		this.street = street;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
	}
 
	public int getId() {
		return address_id;
	}
 
	public void setId(int address_id) {
		this.address_id = address_id;
	}
 
	public String getStreet() {
		return street;
	}
 
	public void setStreet(String street) {
		this.street = street;
	}
 
	public String getCity() {
		return city;
	}
 
	public void setCity(String city) {
		this.city = city;
	}
 
	public String getState() {
		return state;
	}
 
	public void setState(String state) {
		this.state = state;
	}
 
	public String getZipCode() {
		return zipCode;
	}
 
	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}
 
	@Override
	public String toString() {
		return " \n --> Address [address_id=" + address_id + ", street=" + street + ", city=" + city + ", state=" + state + ", zipCode="
				+ zipCode + "]";
	}

}