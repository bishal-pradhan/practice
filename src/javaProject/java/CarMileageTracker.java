package javaProject.java;
import java.util.Scanner;
class Car{
	String model;
	double mileage;
	public void setmodel( String model) {
		this.model=model;
	}
	public void setmileage(double mileage) {
		
		if(mileage>0) {
			this.mileage=mileage;
			
		}else {
			System.out.println("Invalid mileage entered. Setting mileage to 0.");
		}
	}
	public String getmodel() {
		return model;
	}
	public double getmileage() {
		return mileage;
	}
	public void MileageTracker() {
		System.out.println("Car Details:");
		System.out.println("Model: "+getmodel());
		System.out.println("Mileage: "+getmileage()+ " KM/L");
	}
}

public class CarMileageTracker {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Car c=new Car();
		System.out.println("Model");
		String model =sc.next();
		System.out.println("mileage");
		double mileage=sc.nextDouble();
		
		c.setmodel(model);
		c.setmileage(mileage);
		c.MileageTracker();
		sc.close();
		

	}

}
