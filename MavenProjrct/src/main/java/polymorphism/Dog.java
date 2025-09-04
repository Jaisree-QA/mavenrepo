package polymorphism;

public class Dog extends Animal{

	void sound() {
		//super.sound();
		System.out.println("Again dog----!");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Dog d=new Dog();
d.sound();
	}

}
