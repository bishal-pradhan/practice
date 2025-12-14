package com.nit.java.miniproject;

import java.util.Scanner;
class OrderField{
	protected String customerName;
	protected String orderId;
	protected double orderAmount;
	public static final String PLATFORM_NAME="Amazon";
	OrderField(String customerName,String orderId,double orderAmount){
		this.customerName=customerName;
		this.orderId=orderId;
		this.orderAmount=orderAmount;
	}
	public void processOrder() {
		System.out.println("Your order is Processing");
	}
	public String displayOrderDetails() {
		return "Customer Name: "+customerName+"\nOrder ID: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform Name: "+PLATFORM_NAME;
	}
	
}
class StandardOrder extends OrderField{
	protected double shippingCharge=50.0;
	StandardOrder(String customerName,String orderId,double orderAmount,double shippingCharge){
		super(customerName,orderId,orderAmount);
		this.shippingCharge=shippingCharge;
		
	}
	public void processOrder() {
		System.out.println("Customer Name: "+customerName+"\nOrder ID: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform Name: "+PLATFORM_NAME); 
	System.out.println("Final Standard Order Amount (with shipping): Rs"+(orderAmount+shippingCharge));
	
	}	
}
class PrimeOrder extends OrderField{
	protected double discountRate;
	PrimeOrder(String customerName,String orderId,double orderAmount,double discountRate){
		super(customerName,orderId,orderAmount);
		this.discountRate=discountRate;
}
	public void processOrder() {
		
		System.out.println("Customer Name: "+customerName+"\nOrder ID: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform Name: "+PLATFORM_NAME); 
		System.out.println("Prime Order Final Amount = "+(orderAmount-(orderAmount*discountRate/100)));	
	}
	}
class InternationalOrder extends OrderField{
	protected double customsDuty=18.0;
	protected double internationalShipping = 250.0;
	InternationalOrder(String customerName,String orderId,double orderAmount,double customsDuty,double internationalShipping){
		super(customerName,orderId,orderAmount);
		this.customsDuty=customsDuty;
		this.internationalShipping=internationalShipping;
}
	public void processOrder() {
		System.out.println("Customer Name: "+customerName+"\nOrder ID: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform Name: "+PLATFORM_NAME); 
	System.out.println("International Order Final Amount = "+(orderAmount + (orderAmount * customsDuty / 100) + internationalShipping));	
	}
	}

public class OrderManagementSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number you want to Order type(1/2/3)");
		System.out.println("1.Standard Order\n2.Prime Order\n3.International Order");
		 int choose=sc.nextInt();
		 String Name=sc.next();
		 String Id=sc.next();
		 double Amount=sc.nextDouble();
		OrderField order=null;
		 switch(choose) {
		 case 1:order=new StandardOrder(Name,Id,Amount,50.0);
		 break;
		 case 2:order=new PrimeOrder(Name,Id,Amount,10.0);
		 break;
		 case 3:order=new InternationalOrder(Name,Id,Amount,18.0,250.0);
		 break;
		 default:System.out.println("Enter only 1-3");
		 return;
		 }
		 order.processOrder();

	}

}
