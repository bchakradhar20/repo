package interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class streams_pract {
	public static void main(String args[]) {
		String s="Hyderabad";
		s.chars().mapToObj(c->(char)c).distinct().forEach(System.out::print);
		System.out.println();
		
		Map<Character,Long> duplicates=s.toLowerCase()
				.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(duplicates);
		
		s.chars().mapToObj(c->(char)c).filter(e->s.indexOf(e)!=s.lastIndexOf(e)).forEach(System.out::print);
		Map <Character,Long> m=new HashMap<>();
				m=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(x->x, Collectors.counting()));
		System.out.print(m);
		
		HashMap<Character,Long> m1=new HashMap<>();
		for (char c:s.toCharArray()) {
			m1.put(c, m1.getOrDefault(c, 0L)+1);
		}
		System.out.println(m1);
		
		int[] l=  {2,4,4,4,5,67,8,9,99,7,6,5};
		
		HashSet<Integer> hs=new HashSet<Integer>();
		for (int i:l) {
			hs.add(i);
		}
		System.out.println(Arrays.stream(l).distinct().sorted().skip(hs.size()-2).findFirst());
		
		List<Integer> l1=List.of(2,3,5,7,87,9,990,65,42);
		l1.stream().distinct().sorted(Comparator.comparingInt(e->(int)e).reversed()).skip(1).limit(1).forEach(System.out::print);
		
		System.out.println(l1.stream().mapToInt(Integer::intValue).average());//average can be done only on the primitive datatypes
		System.out.println(Arrays.stream(l).average());//direct average 
		System.out.println(l1.stream().filter(e->e%2==0).toList());
		l1.stream().filter(e->e>0).map(e->e*e).toList().forEach(System.out::print);
		
		
	}

}
