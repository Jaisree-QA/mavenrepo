package superkeywordpackage;

public class MethodC extends MethodP{
	
	void pencil() {
		System.out.println("black pen");
		super.book("Forline Book");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodC ob =new MethodC();
		ob.pencil();
		
	}

}
