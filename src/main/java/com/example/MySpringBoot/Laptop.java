package com.example.MySpringBoot;

import org.springframework.stereotype.Controller;

@Controller
public class Laptop {

	int lid;
	String brand;

	public Laptop() {
		System.out.println("Laptop Created");
	}

	public int getLid() {
		return lid;
	}

	public void setLid(int lid) {
		this.lid = lid;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public void compile() {
		System.out.println("Laptop Compiling");
	}
}