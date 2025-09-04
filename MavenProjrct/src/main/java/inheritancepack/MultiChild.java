package inheritancepack;

public class MultiChild extends MultiP {
	void kittens() {
		System.out.println("cat's child called as kitten");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultiChild obj =new MultiChild();
		obj.forest();
		obj.jungle();
		obj.kittens();
	}

}

