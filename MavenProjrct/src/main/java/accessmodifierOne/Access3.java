package accessmodifierOne;

import accessmodifier.Access1;

public class Access3 extends Access1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Access1 obj =new Access1();
		obj.display1();
	//	obj.display2();
	//	obj.display3();
	//	obj.display4();
		
		Access3 ob1 =new Access3();
		ob1.display1();
		ob1.display3();
	
	}

}
