package com.nit.java.methodOverriding;

import java.util.Scanner;

class Ticket{
	public void calculate() {
		System.out.println("Price");
	}
}
	class EconomyTicket extends Ticket  {
		double price;
		EconomyTicket(double price){
			this.price=price;
		}
		
		public void calculate() {
			System.out.println("Economy Ticket Price: "+price);
		}
	}
	class BusinessTicket extends Ticket {
		double charge;
		double prices;
		BusinessTicket(double prices,double charge){
			this.prices=prices;
			this.charge=charge;
			
			
		}
		@Override
		public void calculate() {
			System.out.println("Business Ticket Price: "+(prices+charge));
		}
	}

public class AirticketPrice {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
	String cho=sc.next();
		
		switch(cho) {
		case "Economy":double p=sc.nextDouble();
						Ticket t=new EconomyTicket(p);
						t.calculate();
		break;
		case "Business":double z=sc.nextDouble();
			Ticket s=new BusinessTicket(z,1500);
				
					s.calculate();
		
		break;
		default:System.out.println("Out of Box");
		return;
		}
		
	}

}

	


