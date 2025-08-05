package com.cjc.app.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.xml.bind.annotation.XmlRootElement;

import org.hibernate.annotations.DynamicUpdate;

@XmlRootElement
@DynamicUpdate
@Entity
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pid;
	private String pname;
	private Float price;
	private String categery;
	private String color;
	private String varayent;
	public Integer getPid() {
		return pid;
	}
	public void setPid(Integer pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public Float getPrice() {
		return price;
	}
	public void setPrice(Float price) {
		this.price = price;
	}
	public String getCategery() {
		return categery;
	}
	public void setCategery(String categery) {
		this.categery = categery;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getVarayent() {
		return varayent;
	}
	public void setVarayent(String varayent) {
		this.varayent = varayent;
	}
	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + ", price=" + price + ", categery=" + categery + ", color="
				+ color + ", varayent=" + varayent + "]";
	}
	public Product(Integer pid, String pname, Float price, String categery, String color, String varayent) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.price = price;
		this.categery = categery;
		this.color = color;
		this.varayent = varayent;
	}
	public Product() {
		
	}
	
}
