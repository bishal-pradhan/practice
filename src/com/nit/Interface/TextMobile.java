package com.nit.Interface;

public class TextMobile {
	

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Jio jio = new Jio();
		       Airtel airtel = new Airtel();
		       BSNL bsnl = new BSNL();
		       
		       Realme r = new Realme();
		       r.inserting(jio);
		       r.makingCalls(6789567567L);
		       r.sendingText(9090898989l, "Good Morning!!");
		       r.removing();

		}

	}


