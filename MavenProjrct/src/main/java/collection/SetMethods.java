package collection;

import java.util.*;

public class SetMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Set<String> color= new HashSet<String>();		//Generic
Set<String> fruits= new HashSet<String>();


color.add("Red");
color.add("blue");


fruits.add("Orange");
fruits.add("Apple");
fruits.add("Orange");
fruits.add("Grapes");
fruits.add("Pineapple");

System.out.println(color);
System.out.println(fruits);

//Method 2 AddAll
color.addAll(fruits);
System.out.println(color);
System.out.println(fruits);

//method 3: remove
color.remove("Red");
System.out.println(color);

//method 4: removeAll()

color.removeAll(fruits);
System.out.println(color);

// method 5: contains
color.contains("blue");
System.out.println(color.contains("blue"));
	}
//method 6: contains all
}
