package com.nit.Abstraction;

class Wheels{
	public void display() {
	System.out.println("No of Wheel");
	}
}
class Car extends Wheels{
	@Override
	public void display() {
		System.out.println("4 Wheels");
	}
}
class Bike extends Wheels{
	@Override
	public void display() {
		System.out.println("2 Wheels");
	}
}
class Truck extends Wheels{
	@Override
	public void display() {
		System.out.println("8 Wheels");
	}
}
public class Vehicle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Wheels c= new Car();
		Wheels b= new Bike();
		Wheels t= new Truck();
		c.display();
		b.display();
		t.display();

	}

}
