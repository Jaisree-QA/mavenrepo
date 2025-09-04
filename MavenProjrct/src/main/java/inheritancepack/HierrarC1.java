package inheritancepack;

public class HierrarC1 extends HierrarP {
	
	void car() {
		System.out.println("Toyota");
	}
	
	public static void main(String[] args) {
		HierrarC1 obj = new HierrarC1();
	//	HierrarP obj =new HierrarC1();  //can call only parrent not child
		obj.house();
		obj.car();
		
		
	}

}

