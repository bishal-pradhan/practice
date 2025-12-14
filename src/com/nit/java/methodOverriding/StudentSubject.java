package com.nit.java.methodOverriding;

class Subject{
	String name;
	public void displaySubject() {
		System.out.println("No Subject Assigned");
	}
}
class ScienceStudent extends Subject{
	@Override
	public String toString() {
		return  "Physics, Chemistry, Biology";
	}
}
class ArtStudent extends Subject{
	@Override
	public String toString() {
		return "History, Literature, Geography";
	}
}

public class StudentSubject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Subject s1=new ScienceStudent();
		Subject s2=new ArtStudent();
	
		System.out.println(s1);
		System.out.println(s2);

	}

}
