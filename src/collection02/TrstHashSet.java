package collection02;

import java.util.HashSet;
import java.util.Iterator;

public class TrstHashSet {

	public static void main(String[] args) {
		
		HashSet<String> set = new HashSet<>();
		set.add("java");
		set.add("html");
		set.add("oracle");
		set.add("java");
		set.add("spring");
		System.out.println(set.size());
		System.out.println(set);
		
		for (Iterator iterator = set.iterator(); iterator.hasNext();) {
			String name = (String) iterator.next();
			System.out.print(name + " ");
		}
		System.out.println();
		
	} //

} //
