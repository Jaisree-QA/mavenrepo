package encapP;

public class Encaps {
private int rollNo;
private String name;

void setData(int rollNo,String name ) {
	this.rollNo=rollNo;
	this.name=name;
}
void getData() {
	System.out.println("Name: "+name+"Roll No: "+name);
}
}
