
//"Coupon Application Eligibility Module in Swiggy
//Description:
//Coupons can be applied to a Swiggy order only if:
//The total order amount is greater than ₹200.
//The user is logged in.(Take user ID fixed by developer)
//The coupon code is valid.(Take coupon code fixed by developer)
//
//Task:
//Create a class Coupon with:
//int totalAmount
//boolean isLoggedIn
//boolean isValidCoupon
//
//Write a method applyCoupon() that returns:
//- ""Coupon Applied"" if all conditions are met.
//- ""Not Eligible"" with a specific reason otherwise."
//
//-------------------------------------------------------------------------------
//" A bank app checks loan eligibility based on credit score, salary,
//and age. The minimum requirements are:
//Credit score must be above 750.
//Monthly salary must exceed ₹50,000.
//Age should be between 21 and 60.
//
//Task:
//Create a class Customer with:
//int creditScore
//int salary
//int age
//
//Write a method isEligibleForLoan() that returns:
//- ""Eligible"" if all conditions are met.
//- ""Not Eligible"" with a specific reason (e.g., low credit score,
//   insufficient salary, or invalid age)."
//   -----------------------------------------------------------------------
//   "Create a class AdmissionChecker with:
//Variables: int marks, boolean extracurricular
//Method: boolean isEligible() (returns true if marks >= 85 and extracurricular is true)
//In the main method, take inputs and determine admission eligibility.
//Expected Output:
//""Eligible for admission""
//""Not eligible for admission"""
package pratice.nit.example;
import java.util.Scanner;

public class CouponSystemNext {
	int totalAmount;
	boolean isLoggedIn;
	boolean isValidCoupon;
	String userId;
	
	void applyCoupon(boolean isLoggedIn,boolean isValidCoupon,String userId,int totalAmount) {
		this.isLoggedIn=isLoggedIn;
		this.isValidCoupon=isValidCoupon;
		this.userId=userId;
		this.totalAmount=totalAmount;
		if(this.userId.equals("bishal123")) {
			this.isLoggedIn =true;
			System.out.println("You Logged in");
			if(this.totalAmount>200) {
				this.isValidCoupon=true;
				System.out.println("You eligiable for a Coupon");
				
			}else {
				System.out.println("Your not eligiable for a coupon Shopping more");
			}
		}else {
			System.out.println("User Id is Invalid Try Again");
		}
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a user id to enter :");
		String userId=sc.nextLine();
		System.out.println("Enter a Total Amount :");
		int totalAmount=sc.nextInt();
		
		CouponSystemNext c=new CouponSystemNext();
		c.applyCoupon(false,false,userId,totalAmount);
		

	}

}
