package practice;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import java.util.Set;

public class palindrome {
	public static void  main (String args[]) {
		// TODO Auto-generated method stub
		String s = "Madam";
		StringBuilder sb = new StringBuilder();
		sb.append(s.toLowerCase());
		System.out.println(sb);
		sb = sb.reverse(); 
		System.out.println("its palindrome " + sb.toString().equals(s.toLowerCase()));
		
		HashMap<Character, Integer> hm=new HashMap<>();
		for (char c:s.toCharArray()) {
			hm.put(c, hm.getOrDefault(c,0)+1);
		}
		System.out.println(hm);
		
		for (Entry<Character, Integer> c: hm.entrySet()) {
			if (c.getValue()>1) {
				System.out.println(c.getKey());	
			}
			else {
				sb.append(c);
			}
		}
		System.out.println(sb);
		
		// removing duplicates from the string using linked-Hash-Set
		
		Set<Character> lhs=new LinkedHashSet<>();
		for (char c:s.toLowerCase().toCharArray() ) {
			lhs.add(c);
		}
		String dup=lhs.toString();
		System.out.println(dup);

	}

}
