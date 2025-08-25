package core;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapExample {

	public static void main(String[] args) {
		Map<String, Integer> data = new HashMap<String, Integer>();
		data.put("java", 123456);
		data.put("sutherland", 567890);
		data.put("java", 6758589);
		data.put("charles", 123456);
		data.put("gavin", 123456);
		System.out.println(data);
		System.out.println(data.get("java"));
		Set<Entry<String, Integer>> set = data.entrySet();
		Iterator<Entry<String, Integer>> itr = set.iterator();
		while(itr.hasNext())
			System.out.println(itr.next());

	}

}
