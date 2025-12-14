package com.nit.java.majorproject;
import java.util.Scanner;

class Product {
   private String id;
   private String productname;
   private double price;

   public Product(String id, String productname, double price) {
       super();
       this.id = id;
       this.productname = productname;
       this.price = price;
   }

   public String getId() {
       return id;
   }

   public String getProductname() {
       return productname;
   }

   public double getPrice() {
       return price;
   }

   public void setId(String id) {
       this.id = id;
   }

   public void setProductname(String productname) {
       this.productname = productname;
   }

   public void setPrice(double price) {
       this.price = price;
   }

   @Override
   public String toString() {
       return "Product [id=" + id + ", productname=" + productname + ", price=" + price + "]";
   }

}

class AmazonProductManagement {
   private Product[] cart;// 0 1 2 3 4
   private int[] quantities;
   // n n n n n
   private int capacity;// total capacity of product array
   private int size;// number of product stored in array

   public AmazonProductManagement(int capacity) {// 5
       super();
       cart = new Product[capacity];
       quantities = new int[capacity];
       size = 0;
       this.capacity = capacity;
   }

   public void addProduct(Product product) {
       boolean isFound = false;
       if (size < capacity) {

           for (int i = 0; i < size; i++) {
               if (cart[i].getProductname().equals(product.getProductname())) {
                   quantities[i]++;
                   isFound = true;
                   break;
               }
           }
           if (!isFound) {
               cart[size] = product;
               quantities[size] = 1;
               size++;
           }
           System.out.println(product.getProductname() + " is added to cart..");

       } else {
           System.out.println("Cart is full....");
       }
   }

   public void displayCart() {
       double totalAmount = 0;
       for (int i = 0; i < size; i++) {
           System.out.println(cart[i] + " : Quantity: " + quantities[i]);
           totalAmount += (cart[i].getPrice() * quantities[i]);
       }
       System.out.println("\nTotal bill = " + totalAmount);
   }
   
   

}

public class TesterAmazon {
   private static void displayProducts(Product[] products) {
       System.out.println("All available products : ");
       for (Product p : products) {
           System.out.println(p);
       }
       System.out.println();
   }

   private static Product seachByName(Product[] products, String pName) {
       for (Product p : products) {
           if (p.getProductname().equalsIgnoreCase(pName)) {
               return p;
           }
       }
       return null;
   }

   public static void main(String[] args) {
       Product[] products = { new Product("ID123", "Realme IQ", 40000), new Product("ID125", "Levis Blue Faded", 3000),
               new Product("ID122", "HP Pavilion", 70000), new Product("ID101", "Apple 17 pro", 150000),
               new Product("ID104", "Google Pixel", 45000) };

       System.out.println("Welcome to Amazon!!!!");
       Scanner sc = new Scanner(System.in);
       System.out.println("How many product you want to add : ");
       int length = Integer.parseInt(sc.nextLine());// 5
       AmazonProductManagement management = new AmazonProductManagement(length);

       while (true) {
           System.out.println("1. Search and add product.");
           System.out.println("2. Add product.");
           System.out.println("3. Display cart items.");
           System.out.println("4. Exit.");
           System.out.println("Enter the choice : ");
           int choice = Integer.parseInt(sc.nextLine());

           switch (choice) {
           case 1 -> {
               System.out.println("Enter product name to search : ");
               String name = sc.nextLine();
               Product product = seachByName(products, name);
               if (product != null) {
                   management.addProduct(product);
               } else {
                   System.out.println("Product not found!!!");
               }
           }
           case 2 -> {
               displayProducts(products);
               System.out.println("Enter index of product you want to add : ");
               int index = Integer.parseInt(sc.nextLine());
               if (index >= 0 && index < products.length) {
                   Product p = products[index];
                   management.addProduct(p);
               } else {
                   System.out.println("Invalid index!!!.");
               }

           }
           case 3 -> {
               management.displayCart();

           }
           case 4 -> {
               System.out.println("Tahnk you !!!");
               return;

           }
           default -> {
               System.out.println("Invalid choice ... please choose crrect option.");
           }
           }

       }

   }

}