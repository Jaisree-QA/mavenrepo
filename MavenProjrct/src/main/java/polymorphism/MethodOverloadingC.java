package polymorphism;

public class MethodOverloadingC extends MethodOverLoadingP{

	void division(int num1,int num2) {
		int div =num1+num2;
		System.out.println(div);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverloadingC obj = new MethodOverloadingC();
obj.division(23, 123);
obj.calc();
obj.calc(23, 82);
	}

}
