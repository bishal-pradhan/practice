//"Restaurant Availability Check Module in Swiggy"
//---
//Description:
//Restaurants are only visible to users if the restaurant is open,
//delivers to the user's location, and the user's location is within
//a 8 km radius.
//
//Task:
//Create a class Restaurant with:
//boolean isOpen
//boolean deliversToUser
//int userDistance
//
//Write a method isAvailable() that returns:
//- ""Available"" if all conditions are satisfied.
//- ""Not Available"" otherwise."


package pratice.nit.example;
import java.util.Scanner;
class Restaurants{
	boolean isOpen=false;
	boolean deliversToUser=false;
	int userDistance;
	public void isAvaiable(boolean isOpen,boolean deliversToUser,int userDistance ) {
		this.isOpen=isOpen;
		this.deliversToUser= deliversToUser;
		this.userDistance=userDistance;
		
		if(this.isOpen==true && (this.userDistance<=8 && this.userDistance>=1) && this. deliversToUser==true) {
			System.out.println("Available");
		}else {
			System.out.println(" Not Available");
			
		}
			
		
	}
}

public class LimitedDelivery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Restaurants r= new Restaurants();
		System.out.println("isopen");
		boolean isOpen=sc.nextBoolean();
		System.out.println("Deliver to user");
		boolean deliversToUser=sc.nextBoolean();
		System.out.println("User Distance");
		int userDistance=sc.nextInt();
		r.isAvaiable( isOpen, deliversToUser,userDistance );
		sc.close();
		
		

	}

}
