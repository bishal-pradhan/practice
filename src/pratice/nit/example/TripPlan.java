package pratice.nit.example;
class Trip{
	private String source;
	private String destination;
	private int days;
	
	public void setSource(String source) {
		this.source=source;
		
	}
	public void setdestination(String destination) {
		this.destination=destination;
	}
	public void setdays(int days) {
		this.days=days;
	}
	public String getSource() {
		return source;
	}
	public String getdestination() {
		return destination;
	}
	public int getdays() {
		return days;
	}
	 public void  createItinerary() {
		System.out.println("Trip from "+getSource()+" to "+getdestination());
		System.out.println("Duration: "+getdays()+" days");
		
	}
	
}

public class TripPlan {

	public static void main(String[] args) {
		Trip t=new Trip();
		t.setSource("Delhi");
		t.setdestination("simla");
		t.setdays(5);
		t.createItinerary();
	}

}
