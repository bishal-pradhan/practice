package pratice.nit.example;
import java.util.Scanner;



class Laptop{
	private String brand;
	private int ram;
	private String processor;
	public void setbrand(String brand) {
		this.brand=brand;
	}
	public void setram(int ram) {
		if(ram>0) {
			this.ram=ram;
		}else {
			System.out.println("Invalid RAM size entered. Setting RAM size to 0.");
		}
		
	}
	public void setprocessor(String processor) {
		this.processor=processor;
	}
	public String getbrand() {
		return brand;
	}
	public int getram() {
		return ram;
	}
	public String getprocessor() {
		return processor;
	}
	public void display() {
		System.out.println("Laptop Details:");
		System.out.println("Brand: "+getbrand());
		System.out.println("Ram Size: "+getram()+ " GB");
		System.out.println("Processor: "+getprocessor());
	}
	
}

public class LoptopSpecification {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
	Laptop l=new Laptop();
	System.out.println("Processor");
	String processor=sc.nextLine();
		System.out.println("brand");
		String brand =sc.next();
		System.out.println("Ram");
		int ram=sc.nextInt();
		
		
		
		
		l.setbrand(brand);
		l.setram(ram);
		l.setprocessor(processor);
		l.display();
		sc.close();
		
		
		
	}

}
