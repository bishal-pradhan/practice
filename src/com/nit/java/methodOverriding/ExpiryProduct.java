package com.nit.java.methodOverriding;

class Product{
	
		public void showDetails() {
			System.out.println("Generic Product");
		
	}
}
class Grocery  {
	String date;
	Grocery(String date){
		this.date=date;
		
	}
	@Override
	public String toString() {
		return "Grocery Product: Expiry Date: "+date;
	}
}

class Clothing {
	String size;
	Clothing(String size){
		
		this.size=size;
		
		
	}
	@Override
	public String toString() {
		return "Clothing Product:Size: "+size;
	}
}
public class ExpiryProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Grocery g= new Grocery("2025-12-31");
		Clothing c=new Clothing("M");
		System.out.println(g);
		System.out.println(c);

	}

}
