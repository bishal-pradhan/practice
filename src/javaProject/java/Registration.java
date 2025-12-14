//Design a class Vehicle with attributes: registrationNumber, ownerName, model, and year.
//Overload constructors for:
//Registering only with registrationNumber.
//Registering with registrationNumber and ownerName.
//Full registration.
//
//Design a user defined method 'displayDetails()' to return the details of this object.
//
//Input Validation:
//registrationNumber should not be empty.
//year must be between 1990 and the current year.
//
//Test Cases and Expected Output:
//Vehicle v1 = new Vehicle("KA01AB1234");
//Vehicle v2 = new Vehicle("MH12XY7890", "John");
//Vehicle v3 = new Vehicle("DL04GH4567", "Jane", "Honda City", 2020);
//
//System.out.println(v1.displayDetails());
//System.out.println(v2.displayDetails());
//System.out.println(v3.displayDetails());
//Expected Output:
//Reg#: KA01AB1234, Owner: Unknown, Model: Unknown, Year: 0
//Reg#: MH12XY7890, Owner: John, Model: Unknown, Year: 0
//Reg#: DL04GH4567, Owner: Jane, Model: Honda City, Year: 2020


//--------------------------------------------------------------------------------------------------
package javaProject.java;

class Vehicle{
	private String ownerName;
	private String regiNum;
	private String model;
	private long year;
	
 public	Vehicle(String regiNum,String ownerName,String model,long year){
		this.ownerName=ownerName;
		this.regiNum=regiNum;
		this.model=model;
		this.year=year;
		
	}
 public	Vehicle(String regiNum,String ownerName){
		this.ownerName=ownerName;
		this.regiNum=regiNum;
		this.model="Unknown";
		this.year=0;
}
 public	Vehicle(String regiNum){
		this.ownerName="Unknown";
		this.regiNum=regiNum;
		this.model="Unknown";
		this.year=0;
}
 public void setownerName(String ownerName) {
	 this.ownerName=ownerName;
 }
 public void setregiNum(String regiNum) {
	 this.regiNum=regiNum;
 }
 public void setmodel(String model) {
	 this.model=model;
 }
 public void setyear(long year) {
	 this.year=year;
 }
 public String getownername() {
	 return ownerName;
 }
 public String getregiNum() {
	 return regiNum;
 }
 public String getmodel() {
	 return model;
 }
 public long getyear() {
	 return year;
 }
 public String display() {
	 if(regiNum.equals("")) {
		 return "Invalid Registration";
	 }else if(year<=1880 && year>2025) {
		 return "Invalid Year";
	 }
	 else {
		 return "Reg#: "+regiNum+"\n Owner: "+ownerName+"\n Model: "+model+"\n Year: "+year+"\n------------------------------------------------";
	 }
 }
}
public class Registration {
	public static void main(String[] args) {
	Vehicle v1 = new Vehicle("KA01AB1234");
	Vehicle v2 = new Vehicle("MH12XY7890", "John");
	Vehicle v3 = new Vehicle("DL04GH4567", "Jane", "Honda City", 2020);
	Vehicle v4 = new Vehicle("", "Jane", "Honda City", 2020);
	Vehicle v5 = new Vehicle("DL04GH4567", "Jane", "Honda City",0 );
	
	
	System.out.println(v1.display());
	System.out.println(v2.display());
	System.out.println(v3.display());
	System.out.println(v4.display());
	System.out.println(v5.display());
	
}
	

}
