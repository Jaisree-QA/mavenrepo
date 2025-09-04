package interfacess;

public class MultiC implements MultiP,Multipp{
		// multiple inheritance support interfaces
	public void sing() {
		System.out.println("sing");
	}
	public  void dance() {
		System.out.println("dance");
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultiC ob=new MultiC();
		ob.sing();
		ob.dance();
	}

}
