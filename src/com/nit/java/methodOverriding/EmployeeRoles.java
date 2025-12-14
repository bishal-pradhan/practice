package com.nit.java.methodOverriding;

class GetDetails{
	
}
class Manager extends GetDetails{
	@Override
	public String toString() {
		return "Role: Manager, Salary: 80000";
	}
}
class Developer extends GetDetails{
	@Override
	public String toString() {
		return "Role: Developer, Salary: 60000";
	}
}
class Tester extends GetDetails{
	@Override
	public String toString() {
		return "Role: Tester, Salary: 50000";
	}
}



public class EmployeeRoles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GetDetails get[] = {new Manager(),new Developer(),new Tester()};
		System.out.println(get[1]);

	}

}
