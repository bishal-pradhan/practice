package com.nit.java.methodOverriding;

class Bird{
	public void move() {
		System.out.println("Bird move");
	}
}
class Parrot extends Bird{
	@Override
	public String toString() {
		return "Parrot flies";
	}
	
}
class Eagle extends Bird{
	@Override
	public String toString() {
		return "Eagle soars";
	}
	
}
class Penguin extends Bird{
	@Override
	public String toString() {
		return "Penguin waddles";
	}
	
}
public class Details {

	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub
//		Bird b[]= {new Parrot(),new Eagle(),new Penguin()};
//		System.out.println(b[0]);
//		======================================
		Bird b1=new Parrot();
		Bird b2=new Eagle();
		Bird b3= new Penguin();
		System.out.println(b1);
		System.out.println(b2);
		System.out.println(b3);
		

	}

}
