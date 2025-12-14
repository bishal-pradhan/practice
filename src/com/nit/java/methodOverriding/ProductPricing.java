package com.nit.java.methodOverriding;

import java.util.Scanner;

class Product{
	double price;
	Product(double price){
		this.price=price;
	}
}
class Fridge extends Product{
	 double dis=10;
	 double discount=2000;
	Fridge(double price,double dis,double discount){
		super(price);
		
		this.dis=dis;
		this.discount=discount;
		
		
	}
	@Override
	public String toString() {
		return "Electronic PriceBefore disocunt: "+price+
				"\n Electronic Price after 10% disocunt: "+discount;
	}
	
}
class Furniture extends Product{
	double dis=0.15;
	double discount=price-price*0.15;
	Furniture(double price,double dis,double discount){
		
		super(price);
	
		this.dis=dis;
		this.discount=discount;
	}
	@Override
	public String toString() {
		return "Furniture PriceBefore disocunt: "+price+
				"\n Furniture Price after 15% disocunt: "+discount;
	}
	
}

public class ProductPricing {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		//System.out.println("h");
//		double price=sc.nextDouble();
//		Product p1= new Fridge(price,0.10,2000);
////		Product p2=new Furniture(price);
//		//p1.Fridge();
//	System.out.println(p1);
		Product p=new Fridge(1234.5, 10.0, 2000.0);
		System.out.println(p);
		Product c= new Furniture(1234.2,15.0,2500.0);
		System.out.println(c);
		

	}

}
