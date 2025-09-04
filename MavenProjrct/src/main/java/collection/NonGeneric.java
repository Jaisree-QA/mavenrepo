package collection;

import java.util.List;
import java.util.ArrayList;
import java.util.*;
public class NonGeneric {

	public static void main(String[] args) {
		Set fruits = new HashSet();
		fruits.add("Orange");
		fruits.add(false);
		fruits.add(20);
		fruits.add('V');
		
		System.out.println(fruits);
	}
	
	
}
