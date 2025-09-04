package polymorphism;

public class MethodOverLoadingP {

	void calc() {
		int a=500;
		System.out.println("calculator"+a);
	}
	
	void calc(int num1, int num2) {
		int sum=num1+num2;
		System.out.println(sum);
	}
	
}
