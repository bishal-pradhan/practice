package com.nit.Interface;


	interface iMobilePhone {
		public void inserting(SIMCard sim);
		public void removing();
		public void makingCalls(long phoneNo);
		public void sendingText(long phoneNo,String txt);
	}
	class Realme implements iMobilePhone{
		private SIMCard sim;
		@Override
		public void inserting(SIMCard sim) {
			 if (this.sim == null) {
		           this.sim = sim;
		           sim.activation();
		           System.out.println("SIM is inserted...");
		           System.out.println("Your Phone number is : " + sim.gettingPhoneNumber());
		       } else {
		           System.out.println("Already another sim is available");
		       }
		   }
		
		@Override
		public void removing() {
			 if (this.sim != null) {
		           sim.deActivation();
		           this.sim = null;
		           System.out.println("SIM is removed..");
		           
		       } else {
		           System.out.println("SIM slot is empty..");
		       }
		}
		
		@Override
		public void makingCalls(long phoneNo) {
			 if (sim != null) {
		           sim.networkProvider();
		           System.out.println("Making a call to " + phoneNo);
		       } else {
		           System.out.println("No sim card found!!!");
		       }
		}
		@Override
		public void sendingText(long phoneNo,String txt) {
			 if (this.sim != null) {
		           sim.networkProvider();
		           System.out.println("Sending " + txt + " to " + phoneNo);
		       }else {
		           System.out.println("No sim card found!!!");
		       }
		   }

		}
		


