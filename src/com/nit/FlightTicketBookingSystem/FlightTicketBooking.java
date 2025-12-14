package com.nit.FlightTicketBookingSystem;

interface Flight {
	public String bookTicket();
	public double getFare();
}
class Address{
	String source;
	String destination;
	Address(String source,String destination){
		this.source=source;
		this.destination=destination;
	}
	public void setsource(String source) {
		this.source=source;
	}
	public String getsource() {
		return "source : "+source;
	}
	public void setdestination(String destination) {
		this.destination=destination;
	}
	public String getdestination() {
		return "destination : "+destination;
	}
	public String toString() {
		return "source : "+source+"\ndestination : "+destination;
		
	}
}
class Indigo implements Flight{
	private double fare;
	private Address address;
	Indigo(double fare,Address address){
		this.fare=fare;
		this. address=address;
		
	}
	@Override
	public String bookTicket() {
		return "Flight Booked: Indigo : From:"+address.source+": to :"+address.destination;
	}
	@Override
	public double getFare() {
		return fare;
	}
	public String toString() {
		return "a string representation of the Indigo flight.";
	}
}
class AirIndia implements Flight{
	private double fare=5000.0;
	private Address address;
	AirIndia(double fare,Address address){
		this.fare=fare;
		this. address=address;
		
	}
	@Override
	public String bookTicket() {
		return "Flight Booked: Indigo : From:"+address.source+": to :"+address.destination;
	}
	@Override
	public double getFare() {
		return fare;
	}
	public String toString() {
		return "a string representation of the AirIndia flight.";
	}
}
class Customer{
	private String customerName;
	private int age;
	private Flight flight;
	boolean bookingStatus=false;
	Customer(String customerName,int age,Flight flight){
		this.customerName=customerName;
		this.age=age;
		this.flight=flight;
	}
	private boolean doPayment(double amount) {
		return amount>=flight.getFare();
	}
	public void bookTicket(double amount) {
		if(doPayment(amount)) {
			String bookingMessage=flight.bookTicket();
			bookingStatus=true;
			System.out.println(bookingMessage);
			}else {
				System.out.println("Insufficient amount paid.");
				bookingStatus= false;
			}
	}
	@Override
    public String toString() {
        String status = bookingStatus ? "Success" : "Failed";
        return "Customer [Name: " + customerName + ", Age: " + age + 
               ", Flight: " + flight.toString() + ", Booking Status: " + status + "]";
    }
	
	
	
	
	
	
}
class FlightTicketBooking{
	public static void main(String[] args) {
		Address a= new Address("New Delhi","Mumbai");
		
		double amount=5000.0;
Flight airIndiaFlight = new AirIndia(60000.0, a);
        
        // 3. Create Customer
        Customer customer2 = new Customer("Jane Doe", 25, airIndiaFlight);
        
        // 4. Perform Booking Operation
        System.out.println("Booking for Customer 2:");
        customer2.bookTicket(amount);
        
        // 5. Print Customer Details
        System.out.println(customer2.toString());
	}
}