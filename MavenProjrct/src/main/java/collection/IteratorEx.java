package collection;

import java.util.HashSet;
import java.util.Set;
import java.util.*;


public class IteratorEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> color= new HashSet<String>();		//Generic


		color.add("Red");
		color.add("blue");
		color.add("Indigo");
		color.add("green");
		System.out.println(color);

Iterator<String> itra = color.iterator();
while(itra.hasNext()) {
	System.out.println(itra.next());
}
itra.remove();    		//remove last element
System.out.println(color);

color.remove("Red");
System.out.println(color);

	}

}
