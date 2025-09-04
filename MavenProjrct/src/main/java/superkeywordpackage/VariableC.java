package superkeywordpackage;

public class VariableC  extends VarableP{
String color="Black";

void print() {
	System.out.println(super.color);
	System.out.println(color);
}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VariableC obj=new VariableC();
		obj.print();
}

}
