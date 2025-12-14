package com.nareshit.inheritance;
class Parent{
	Parent(){
		System.out.println("Parent");
	}
}
class Child extends Parent{
	Child(){
		System.out.println("child");
	}
}

public class Call {
	public static void main(String[] args) {
	Parent p= new Child();
	}

}
