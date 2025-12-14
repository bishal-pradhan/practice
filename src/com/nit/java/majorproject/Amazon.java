package com.nit.java.majorproject;

import java.util.Scanner;

class Details {
	String productName;
	String productId;
	String modelNo;
	double price;
	int quantity;

	Details(String productName, String productId, String modelNo, double price, int quantity) {
		this.productName = productName;
		this.productId = productId;
		this.modelNo = modelNo;
		this.price = price;
		this.quantity = quantity;

	}

	public void setproductName(String productName) {
		this.productName = productName;
	}

	public String getproductName() {
		return productName;
	}

	public void setproductId(String productId) {
		this.productId = productId;
	}

	public String getproductId() {
		return productId;
	}

	public void setmodelNo(String modelNo) {
		this.modelNo = modelNo;
	}

	public String getmodelNo() {
		return modelNo;
	}

	public void setprice(double price) {
		this.price = price;
	}

	public double getprice() {
		return price;
	}

	public void setquantity(int quantity) {
		this.quantity = quantity;
	}

	public int getquantity() {
		return quantity;
	}

	public void displayOrder() {
		System.out.println("Your Order is Placed");
	}

	public void Order() {
		System.out.println("Product Name: " + productName + "\nProduct ID: " + productId + "\nModel No: " + modelNo
				+ "\nPrice: " + price + "\nQuantity: " + quantity);
	}

}

class Mobile extends Details {
	double totalPrice;

	Mobile(String productName, String productId, String modelNo, double price, int quantity, double totalPrice) {
		super(productName, productId, modelNo, price, quantity);
		this.totalPrice = totalPrice;
	}

	@Override
	public void Order() {
		System.out.println("Product Name: " + productName + "\nProduct ID: " + productId + "\nModel No: " + modelNo
				+ "\nPrice: " + price + "\nQuantity: " + quantity + "\nTotal Price: " + totalPrice);
	}

}

class Fashion extends Details {
	double totalPrice;

	Fashion(String productName, String productId, String modelNo, double price, int quantity, double totalPrice) {
		super(productName, productId, modelNo, price, quantity);
		this.totalPrice = totalPrice;
	}

	@Override
	public void Order() {
		System.out.println("Product Name: " + productName + "\nProduct ID: " + productId + "\nModel No: " + modelNo
				+ "\nPrice: " + price + "\nQuantity: " + quantity + "\nTotal Price: " + totalPrice);
	}

}

class SchoolBag extends Details {
	double totalPrice;

	SchoolBag(String productName, String productId, String modelNo, double price, int quantity, double totalPrice) {
		super(productName, productId, modelNo, price, quantity);
		this.totalPrice = totalPrice;
	}

	@Override
	public void Order() {
		System.out.println("Product Name: " + productName + "\nProduct ID: " + productId + "\nModel No: " + modelNo
				+ "\nPrice: " + price + "\nQuantity: " + quantity + "\nTotal Price: " + totalPrice);
	}

}

class Electronic extends Details {
	double totalPrice;

	Electronic(String productName, String productId, String modelNo, double price, int quantity, double totalPrice) {
		super(productName, productId, modelNo, price, quantity);
		this.totalPrice = totalPrice;
	}

	@Override
	public void Order() {
		System.out.println("Product Name: " + productName + "\nProduct ID: " + productId + "\nModel No: " + modelNo
				+ "\nPrice: " + price + "\nQuantity: " + quantity + "\nTotal Price: " + totalPrice);
	}

}

public class Amazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final String password = "bishal";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a password to book a order");
		String userpass = sc.nextLine();

		if (userpass.equals(password)) {
			System.out.println("Login is Successful.Now you can Order Now....");
			System.out.println("U whant to Continue Shopping write (true or false)");
			boolean dis = Boolean.parseBoolean(sc.nextLine());
			

			while (dis==true) {

				System.out.println("Enter a product Name between \nMobile\nFashion\nSchoolBag\nElectronic\n");

				String search = sc.nextLine();

				if (search.equalsIgnoreCase(("mobile"))) {
					System.out.println("Enter brand");
					String brandName = sc.next();
					System.out.println("brand id");
					String id = sc.next();
					System.out.println("modelNo");
					String model = sc.next();
					System.out.println("price");
					double price = Double.parseDouble(sc.next());
					System.out.println("No of Quantity");
					int no = Integer.parseInt(sc.next());
					double total = price * no;
					Mobile m = new Mobile(brandName, id, model, price, no, total);
					m.displayOrder();
					m.Order();

				} else if (search.equalsIgnoreCase(("Fashion"))) {
					System.out.println("Enter brand");
					String brandName = sc.next();
					System.out.println("brand id");
					String id = sc.next();
					System.out.println("modelNo");
					String model = sc.next();
					System.out.println("price");
					double price = Double.parseDouble(sc.next());
					System.out.println("No of Quantity");
					int no = Integer.parseInt(sc.next());
					double total = price * no;
					Fashion f = new Fashion(brandName, id, model, price, no, total);
					f.displayOrder();
					f.Order();
				} else if (search.equalsIgnoreCase(("SchoolBag"))) {
					System.out.println("Enter brand");
					String brandName = sc.next();
					System.out.println("brand id");
					String id = sc.next();
					System.out.println("modelNo");
					String model = sc.next();
					System.out.println("price");
					double price = Double.parseDouble(sc.next());
					System.out.println("No of Quantity");
					int no = Integer.parseInt(sc.next());
					double total = price * no;
					SchoolBag bag = new SchoolBag(brandName, id, model, price, no, total);
					bag.displayOrder();
					bag.Order();
				} else if (search.equalsIgnoreCase(("Electronic"))) {
					System.out.println("Enter brand");
					String brandName = sc.next();
					System.out.println("brand id");
					String id = sc.next();
					System.out.println("modelNo");
					String model = sc.next();
					System.out.println("price");
					double price = Double.parseDouble(sc.next());
					System.out.println("No of Quantity");
					int no = Integer.parseInt(sc.next());
					double total = price * no;
					Electronic e = new Electronic(brandName, id, model, price, no, total);
					e.displayOrder();
					e.Order();
				}

				else {
					System.out.println("The product is now not Avaiable Now! Coming Soon.....!");
				}
			}

		} else {
			System.out.println("You Enter worng Password! Try Again....");
		}
	}

}
