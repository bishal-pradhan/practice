//calcuate total cost prize and salaing prize of aproduct input by the user
//Cost Price:Input by the user
//VAT:12% of the cost Prize
//discount:5% of the cost prize
//Selling prize:cost Price+VAT-Discount
package pratice.nit.example;
import java.util.Scanner;

class Price{
	double costPrice;
	double discount;
	double vat;
	double sellingPrice;
	
      
void display(double costPrice,double discount, double vat,double sellingPrice) {
	this.costPrice=costPrice;
	this.discount=discount;
	this.vat=vat;
	this.sellingPrice=sellingPrice;
	double vatc=this.costPrice-(this.costPrice*this.vat);
	double discountc=this.costPrice-(this.costPrice*this.discount);
	System.out.println("The Vat : "+this.vat);
	System.out.println("the Discount :"+this.discount);
	System.out.println("the SellingPrice:"+(this.costPrice+vatc-discountc));
}
}

public class Calculate {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.close();
		

	}

}
