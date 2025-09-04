package expentionalhandling;

public class Example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	license(5);

}
catch(ArithmeticException e) {
	System.out.println("Handled the exception");
	
}
	}
	
	public static void license(int age) throws ArithmeticException {	
		
		if(age<18) {
			throw new ArithmeticException("Invalid Age");
		}
		else {
			System.out.println(" Eligible for Driving license");

		}
	}

}
