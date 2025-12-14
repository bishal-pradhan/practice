package com.nareshit.inheritance;

import java.util.Scanner;

class Empolyees{
	String name;
	Empolyees(String name){
		this.name=name;
	}
}
class Manger extends Empolyees{
	String mangerName;
	String department;
	Manger(String name,String mangerName,String department){
		
		
		super(name);
		this.mangerName=mangerName;
		this.department=department;
	}
	@Override
	public String toString() {
		return "Employee Details:\nName: "+name+"\nManger Details:\nName: "+mangerName+
				"\nDepartment: "+department;
	}
}
public class EmpolyeeDetail {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String name=sc.next();
		String mangerName=sc.next();
		String department=sc.next();
		Manger m=new Manger(name,mangerName,department);
		System.out.println(m);

	}

}

