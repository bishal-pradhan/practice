package com.nit.java.methodOverriding;

class FuelEfficiency{
	public void fuelEfficiency() {
		System.out.println("generic fuel efficiency");
	}
}
class Car extends FuelEfficiency{
	@Override
	public String toString() {
		return " Car Fuel Efficiency: 15 km/l";
	}
}
class Bike extends FuelEfficiency{
	@Override
	public String toString() {
		return "Bike Fuel Efficiency: 40 km/l";
	}
}
class Truck extends FuelEfficiency{
	@Override
	public String toString() {
		return "Truck Fuel Efficiency: 8 km/l";
	}
}



public class MainClass1 {

	public static void main(String[] args) {
		FuelEfficiency fuel[]= {new Car(),new Bike(),new Truck()};
		System.out.println(fuel[0]);
		

	}

}
