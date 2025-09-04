package collection;

import java.util.ArrayList;
import java.util.List;

public class ListMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> fruits = new ArrayList<String>();
		// 1, add
		fruits.add("Orange");
		fruits.add("Apple");
		fruits.add("Orange");
		fruits.add("Grapes");
		fruits.add("Pineapple");

		System.out.println(fruits);

		// 2, get
		System.out.println(fruits.get(1));

		// 3, set

		fruits.set(4, "Berry");
		System.out.println(fruits);

		// 4, indexOf it won't work in set

		System.out.println(fruits.indexOf("Orange"));
		//5, lastIndexOf
		System.out.println(fruits.lastIndexOf("Orange"));
		//6, Remove
		fruits.remove(4);
		System.out.println(fruits);
		//7, contains
		System.out.println(fruits.contains("Orange"));
		//8 IsEmpty
		System.out.println(fruits.isEmpty());
		//9 size
		System.out.println(fruits.size());

	}
}
