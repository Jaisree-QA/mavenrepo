package interfacess;

public class MultiC implements MultiP,Multipp{
	int x,y=5;
		// multiple inheritance support interfaces
	public void sing() {
		System.out.println("sing");
		System.out.println();
	}
	public  void dance() {
		System.out.println("dance");

	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//scenario:1
		MultiC ob=new MultiC();
		ob.sing();				
		ob.dance();
		ob.defaultMethod();
		ob.abstractMethod();
		Multipp.staticMethod();	//static method can access directly access from interface
		System.out.println(ob.age+ob.x);

		//Scenario2:
		
		Multipp holds= new MultiC();
		holds.dance();
		holds.abstractMethod();
		holds.defaultMethod();
		Multipp.staticMethod();
		System.out.println(Multipp.age);
	//	System.out.println(holds.age+holds.x);  //it won't work - holds is a interface of Multipp


	}
	@Override
	public void abstractMethod() {
		// TODO Auto-generated method stub
		System.out.println("abstroooooo");
	}

}
