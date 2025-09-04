package aggregation;

public class Book {
	
	String name;
	int id;
	Author author;
	
	Book(String name, int id, Author author){
		
		this.name=name;
		this.id=id;
		this.author=author;
		
//System.out.println("NAME: "+this.name +" ID: "+this.id+" AUTHOR: "+author.place+author.pinCode);
		
	}
	
	
	void display() {
System.out.println("NAME: "+this.name +" ID: "+this.id+" AUTHOR Reffering: "+author.place+author.pinCode);
author.display1();
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Author ob =new Author(" Trivandrum \n", 628002);
		Book ob1=new Book("Neetu",1352,ob);
		ob1.display();

	}

}
