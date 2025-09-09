package interfacess;

public interface Multipp {
	int age=30;

	public abstract void dance();
	
	 default void defaultMethod() {	//allows default method
		System.out.println("default method");
	}
	
	void abstractMethod();// allows abstract method
	
	 	 static void staticMethod() {	//allows static method
		 System.out.println("static method");
	 }
}
