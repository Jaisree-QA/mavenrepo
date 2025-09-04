package abstraction;

public  class AbsC extends AbsP{
	
	public void print() {
		System.out.println("Good day");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbsP obj=new AbsC();		// it will work in extends inheritance also
		
//	AbsC obj = new AbsC();
		obj.print();
		//obj.display();
		
		
	}

}
