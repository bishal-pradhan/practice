package com.nit.Interface;

interface SIMCard{
	public long gettingPhoneNumber();
	public void networkProvider();
	public void  activation();
	public void deActivation();
	
	
}
class Jio implements SIMCard{
	@Override
	public long gettingPhoneNumber() {
		long phoneNo= 96521456l;
		return phoneNo;
	}
	@Override
	public void networkProvider(){
		System.out.println("jionet");
	}
	@Override
	public void  activation() {
		System.out.println("Call the povider");
	}
	@Override
	public void deActivation() {
		System.out.println("Visit near service center");
	}
	
	
}
class Airtel implements SIMCard{
	@Override
	public long gettingPhoneNumber() {
		long phoneNo=956521456l;
		return phoneNo;
	}
	@Override
	public void networkProvider(){
		System.out.println("airtelnetindia");
	}
	@Override
	public void  activation() {
		System.out.println("Call the povider");
	}
	@Override
	public void deActivation() {
		System.out.println("Visit near service center");
	}
	
	
}
class BSNL implements SIMCard{
	@Override
	public long gettingPhoneNumber() {
		long phoneNo= 956523333l;
		return phoneNo;
	}
	@Override
	public void networkProvider(){
		System.out.println("bsnlnetindia");
	}
	@Override
	public void  activation() {
		System.out.println("Call the povider");
	}
	@Override
	public void deActivation() {
		System.out.println("Visit near service center");
	}
	
}

	
	
	




