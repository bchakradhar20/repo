package interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class hello {
	public static void main(String args[]) {
//		Find out duplicate char from a string 
//	    input : Hyderabad 
//	    output : a,d
		//Scanner sc=new Scanner(System.in);
		String str="Hyderabad";
		
		
		Map<Character,Long> duplicates=str.toLowerCase()
				.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		//'h':1,'y':1,'d':2,'e':1,
		System.out.println(duplicates);
		
		duplicates.entrySet().stream().filter(e->e.getValue()>1).forEach(e->System.out.print(e.getKey()+","));
		
		//str.toCharArray().collector(collectors().filter(e->e>2).count().foreach(System.out.println(e)));
		
		//System.out.println(s.toString());
		
		str.chars().mapToObj(e->(char)e).distinct().forEach(System.out::print);
		long c= str.chars().filter(e->e=='a').count();
		System.out.println(c);
		
		Map<Character, Long> dup = str.toLowerCase()
			    .chars()
			    .mapToObj(c -> (char) c)
			    .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

		
		

		        // 1️⃣ Find Duplicate Characters in a String
		       str = "Hyderabad";
		        Map<Character, Long> charCount = str.toLowerCase()
		            .chars()
		            .mapToObj(c -> (char) c)
		            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		        System.out.println("Duplicate characters:");
		        charCount.entrySet().stream()
		            .filter(e -> e.getValue() > 1)
		            .forEach(e -> System.out.print(e.getKey() + " "));
		        System.out.println();

		        // 2️⃣ Find Maximum Number in a List
		        List<Integer> numbers = Arrays.asList(1, 2, 3, 44, 55, 10);
		        int max = numbers.stream()
		            .max(Integer::compareTo)
		            .orElseThrow();
		        System.out.println("Max number: " + max);

		        // 3️⃣ Count Strings Starting with Prefix "A"
		        List<String> names = List.of("Alice", "Bob", "Annie", "Alex", "Charlie");
		        long countA = names.stream()
		            .filter(name -> name.startsWith("A"))
		            .count();
		        System.out.println("Names starting with A: " + countA);

		        // 4️⃣ First Non-Repeated Character
		        String input = "rajeshreddy";
		        char firstUnique = input.chars()
		            .mapToObj(c -> (char) c)
		            .filter(c -> input.indexOf(c) == input.lastIndexOf(c))
		            .findFirst()
		            .orElseThrow();
		        System.out.println("First non-repeated character: " + firstUnique);

		        // 5️⃣ Sum of Numbers in a List
		        List<Integer> sumList = Arrays.asList(1, 2, 4, 4, 5, 6, 6);
		        int totalSum = sumList.stream()
		            .mapToInt(Integer::intValue)
		            .sum();
		        System.out.println("Sum of numbers: " + totalSum);

		        // 6️⃣ Find Duplicate Elements in a List
		        Set<Integer> seen = new HashSet<>();
		        System.out.println("Duplicate elements:");
		        sumList.stream()
		            .filter(n -> !seen.add(n))
		            .forEach(System.out::println);

		        // 7️⃣ Calculate Average of Numbers
		        List<Integer> avgList = List.of(1, 2, 3, 4, 5, 6);
		        double average = avgList.stream()
		            .mapToInt(Integer::intValue)
		            .average()
		            .orElse(0);
		        System.out.println("Average: " + average);

		        // 8️⃣ Find Nth Largest Element (e.g., 3rd largest)
		        int n = 3;
		        List<Integer> nthList = Arrays.asList(1, 2, 3, 4, 5, 5, 6);
		        int nthLargest = nthList.stream()
		            .sorted(Comparator.reverseOrder())
		            .distinct()
		            .skip(n - 1)
		            .findFirst()
		            .orElseThrow();
		        System.out.println(n + "rd largest number: " + nthLargest);

		        // 9️⃣ Find Longest Word in a Sentence
		        String sentence = "Java Stream API is very powerful";
		        String longestWord = Arrays.stream(sentence.split(" "))
		            .max(Comparator.comparingInt(String::length))
		            .orElse("");
		        System.out.println("Longest word: " + longestWord);

		        // 🔟 Word with Maximum Vowels
		        List<String> words = Arrays.asList("stream", "java", "programming", "awesome");
		        String mostVowels = words.stream()
		            .max(Comparator.comparingInt(word -> (int) word.chars()
		                .filter(c -> "aeiou".indexOf(c) != -1)
		                .count()))
		            .orElse("");
		        System.out.println("Word with most vowels: " + mostVowels);

		        // 1️⃣1️⃣ Filter Even Numbers
		        List<Integer> evenList = Arrays.asList(1, 2, 3, 4, 6, 6, 9);
		        System.out.println("Even numbers:");
		        evenList.stream()
		            .filter(n -> n % 2 == 0)
		            .forEach(System.out::println);

		        // 1️⃣2️⃣ Prime Number Reversal Grouping
		        List<Integer> primeNumbers = IntStream.rangeClosed(1, 50)
		            .filter(StreamOperations::isPrime)
		            .boxed()
		            .collect(Collectors.toList());

		        Map<Integer, List<String>> reversedGrouped = primeNumbers.stream()
		            .map(n -> new StringBuilder(n.toString()).reverse().toString())
		            .collect(Collectors.groupingBy(String::length));

		        System.out.println("Reversed primes grouped by length:");
		        reversedGrouped.forEach((len, list) -> System.out.println("Length " + len + ": " + list));

		        // 1️⃣3️⃣ Fancy Print of Top 10 Reversed Primes
		        reversedGrouped.entrySet().stream()
		            .flatMap(entry -> entry.getValue().stream()
		                .map(s -> s + "_len" + entry.getKey()))
		            .sorted(Comparator.comparingInt(String::length).reversed())
		            .limit(10)
		            .forEach(StreamOperations::confusingPrint);
		    }

		    // Helper method to check if a number is prime
		    private static boolean isPrime(int n) {
		        return n > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(i -> n % i == 0);
		    }

		    // Fancy print method for reversed strings
		    private static void confusingPrint(String s) {
		        System.out.println(Stream.of(s.split(""))
		            .map(c -> c + c.toUpperCase())
		            .collect(Collectors.joining("-")));
		    }
		


		
	}

}
