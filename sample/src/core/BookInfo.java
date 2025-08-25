package core;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class BookInfo {

	public static void main(String[] args) {
		Map<Integer, Book> mp = new HashMap<Integer, Book>();
		mp.put(1,new Book(01, "abc", "def", 89.00));
		mp.put(2,  new Book(02, "gyh", "tyu", 78.90));
		mp.put(3, new Book(03, "opu", "rtg", 896.00));
//		System.out.println(mp);
		
		for(Map.Entry<Integer, Book> entry : mp.entrySet()) {
			System.out.println("Id: " + entry.getValue().id);
			System.out.println("Title: " + entry.getValue().title);
			System.out.println("Author: " + entry.getValue().author);
			System.out.println("Price: " + entry.getValue().price);
			System.out.println();
		}
		
//		System.out.println(mp.get(1).id);
//		System.out.println(mp.get(1).title);
//		System.out.println(mp.get(1).author);
//		System.out.println(mp.get(1).price);
	
//		Set<Entry<Integer, Book>> st = mp.entrySet();
//		Iterator<Entry<Integer, Book>> it = st.iterator();
//		while(it.hasNext())
//			System.out.println(it.next());
	}

}
