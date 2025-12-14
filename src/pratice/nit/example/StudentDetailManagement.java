//Problem: Student Details Manager
//Problem Description
//You are tasked with creating a simple Student Details Manager.
//Create a Student class with two private fields:
//name (String)
//rollNo (int)
//Implement setter methods to assign values to name and rollNo.
//Implement getter methods to retrieve and display these values.
//
//Write a program to create a Student object, set the details, and display them.
//Requirements:
//The name and rollNo fields must be private.
//Use setters to assign values.
//Use displayDetails() to display the student's details.
//
//Input
//Enter Student Name: John Doe
//Enter Roll Number: 101
//
//Expected Output
//Student Details:
//Name: John Doe
//Roll Number: 101
package pratice.nit.example;
import java.util.Scanner;

class Student{
	private String name;
	private int rollNo;
 public	void Setter(String name,int rollNo) {
		this.name=name;
		this.rollNo=rollNo;
		}
	
	public	void display() {
		System.out.println("Name of Student : "+name);
		System.out.println("RollNo of Student : "+rollNo);
		
		
		
	}
}

public class StudentDetailManagement {
	

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		Student s=new Student();
		System.out.println("Enter a Name: ");
		String name=sc.nextLine();
		System.out.println("Enter a Roll no: ");
		int rollNo=sc.nextInt();
		sc.close();
		s.Setter(name,rollNo);
		s.display();
		
		
	}

}
