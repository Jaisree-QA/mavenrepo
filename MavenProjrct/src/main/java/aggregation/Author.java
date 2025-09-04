package aggregation;

public class Author {
	
	String place;
	int pinCode;
	
	Author(String place, int pinCode){
		
		this.place=place;
		this.pinCode=pinCode;
		//System.out.println("Place: " +this.place +" PinCode "+ this.pinCode );
	}
	
	void display1() {
		System.out.println("Place: " +place +" PinCode "+ pinCode );

	}

}
