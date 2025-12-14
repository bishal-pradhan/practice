package com.nit.java.methodOverriding;

import java.util.Scanner;

class Machines{
	public void operate() {
		System.out.println("Operting");
	}
}
class Printer extends Machines{
	String print;
	
	Printer(String print){
		this.print=print;
	}
	@Override
	public void operate() {
		System.out.println("printer is printing documents:"+print);
		 
	}
	
}
class Scaner extends Machines{
	String doc;
	
	Scaner(String doc){
		this.doc=doc;
	}
	@Override
	public void operate() {
		System.out.println("Scanner is scanning documents:"+doc);
		 
	}
	
}

public class Machine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Scaner s= new Scaner("invoice.jpg");
//		Printer p= new Printer("Report.pdf");
//		s.operate();
//		p.operate();
		Scanner sc= new Scanner(System.in);
		String Print=sc.nextLine();
		
		String cho=sc.next();
		switch(cho) {
		case "Printe":Printer p=new Printer(Print);
						p.operate();
		break;
		case "scan":Scaner s= new Scaner(Print);
					s.operate();
		
		break;
		default:System.out.println("Out of Machine");
		return;
		}
		
	}

}
