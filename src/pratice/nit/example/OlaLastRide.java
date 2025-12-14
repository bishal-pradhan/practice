//Title: Ola Ride History — Print Last Ride Details
//Description:
//Create a class OlaHistory with ride info. Implement a method printLastRide()
//to display details of the most recent ride.
//
//Class Name: OlaHistory
//Method Type: Non-Parameterized Method
//Method Name: printLastRide()
//Input:
//Last ride: Pickup="MG Road", Drop="Indiranagar", Fare= Rs. 210
//
//Validations:
//All fields must be non-null and fare must be positive.
//
//Expected Output:
//Last Ride Details:
//Pickup: MG Road
//Drop: Indiranagar
//Fare: Rs. 210
package pratice.nit.example;
class OlaHistory{
	
	String source="MG road";
	String drop="indra Nagar";
	float fare=201.00F;
	
	
	public void printlastRide() {
		System.out.println("Last Ride Details:  ");
		System.out.println("Pick up:"+source);
		System.out.println("Drop :"+drop);
		System.out.println("Fare:"+fare);
	}
}

public class OlaLastRide {
	

	public static void main(String[] args) {
		OlaHistory o=new OlaHistory();
		o.printlastRide();
		

	}

}
