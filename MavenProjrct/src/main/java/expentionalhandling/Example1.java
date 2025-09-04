package expentionalhandling;

public class Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {

			int a = 10;

			int div = a / 0;

			System.out.println(div);
		} catch (ArithmeticException e) {

			System.out.println("handled with catch");
		}
		finally {
			int div=10/2;
			System.out.println(div);
		}
	}

}
